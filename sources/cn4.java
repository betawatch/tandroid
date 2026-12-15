// default package

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cn4 implements a53 {
    public final /* synthetic */ CancellationToken a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ a86 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Runnable[] e;

    public cn4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, a86 a86Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = a86Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override // a53
    public final void M(Object obj) {
        pz4 pz4Var = (pz4) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = pz4Var instanceof wu7;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if ((pz4Var instanceof mz4) || (pz4Var instanceof qz4)) {
            taskCompletionSource.trySetException(new CancellationException());
        } else {
            taskCompletionSource.trySetException(pz4Var);
        }
    }

    @Override // a53
    public final void onResult(Object obj) {
        sz4 sz4Var = (sz4) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (cancellationToken.isCancellationRequested()) {
            return;
        }
        try {
            String string = new JSONObject(((Bundle) sz4Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
            this.c.run();
            TLRPC.TL_auth_finishFirebasePnvLogin tL_auth_finishFirebasePnvLogin = new TLRPC.TL_auth_finishFirebasePnvLogin();
            tL_auth_finishFirebasePnvLogin.google_token = string;
            int i = this.d;
            qv2 qv2Var = new qv2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_finishFirebasePnvLogin, new tc((byte) 0), new xg2(cancellationToken, taskCompletionSource, (byte) 12), 8), (byte) 3);
            Runnable[] runnableArr = this.e;
            runnableArr[0] = qv2Var;
            if (cancellationToken.isCancellationRequested()) {
                runnableArr[0].run();
            }
        } catch (Exception e) {
            taskCompletionSource.trySetException(e);
        }
    }
}
