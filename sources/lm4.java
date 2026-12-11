// default package

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lm4 implements n43 {
    public final /* synthetic */ CancellationToken a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ jn6 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Runnable[] e;

    public lm4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, jn6 jn6Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = jn6Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override // n43
    public final void D(Object obj) {
        yy4 yy4Var = (yy4) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = yy4Var instanceof wt7;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if ((yy4Var instanceof vy4) || (yy4Var instanceof zy4)) {
            taskCompletionSource.trySetException(new CancellationException());
        } else {
            taskCompletionSource.trySetException(yy4Var);
        }
    }

    @Override // n43
    public final void onResult(Object obj) {
        bz4 bz4Var = (bz4) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (cancellationToken.isCancellationRequested()) {
            return;
        }
        try {
            String string = new JSONObject(((Bundle) bz4Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
            this.c.run();
            TLRPC.TL_auth_finishFirebasePnvLogin tL_auth_finishFirebasePnvLogin = new TLRPC.TL_auth_finishFirebasePnvLogin();
            tL_auth_finishFirebasePnvLogin.google_token = string;
            int i = this.d;
            dv2 dv2Var = new dv2(i, ConnectionsManager.getInstance(i).sendRequestTyped(tL_auth_finishFirebasePnvLogin, new sc((byte) 0), new og2(cancellationToken, taskCompletionSource, (byte) 13), 8), (byte) 3);
            Runnable[] runnableArr = this.e;
            runnableArr[0] = dv2Var;
            if (cancellationToken.isCancellationRequested()) {
                runnableArr[0].run();
            }
        } catch (Exception e) {
            taskCompletionSource.trySetException(e);
        }
    }
}
