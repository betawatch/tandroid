// default package

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cn4 implements a53 {
    public final /* synthetic */ CancellationToken a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ d86 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Runnable[] e;

    public cn4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, d86 d86Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = d86Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override // a53
    public final void M(Object obj) {
        rz4 rz4Var = (rz4) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = rz4Var instanceof yu7;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if ((rz4Var instanceof oz4) || (rz4Var instanceof sz4)) {
            taskCompletionSource.trySetException(new CancellationException());
        } else {
            taskCompletionSource.trySetException(rz4Var);
        }
    }

    @Override // a53
    public final void onResult(Object obj) {
        uz4 uz4Var = (uz4) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (cancellationToken.isCancellationRequested()) {
            return;
        }
        try {
            String string = new JSONObject(((Bundle) uz4Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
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
