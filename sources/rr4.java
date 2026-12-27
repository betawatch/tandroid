// default package

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rr4 implements a73 {
    public final /* synthetic */ CancellationToken a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ dt6 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Runnable[] e;

    public rr4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, dt6 dt6Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = dt6Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override // a73
    public final void onResult(Object obj) {
        u45 u45Var = (u45) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (cancellationToken.isCancellationRequested()) {
            return;
        }
        try {
            String string = new JSONObject(((Bundle) u45Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
            this.c.run();
            kwc kwcVar = new kwc();
            kwcVar.google_token = string;
            int i = this.d;
            vx2 vx2Var = new vx2(i, ConnectionsManager.getInstance(i).sendRequestTyped(kwcVar, new oc((byte) 0), new vi2(cancellationToken, taskCompletionSource, (byte) 14), 8), (byte) 3);
            Runnable[] runnableArr = this.e;
            runnableArr[0] = vx2Var;
            if (cancellationToken.isCancellationRequested()) {
                runnableArr[0].run();
            }
        } catch (Exception e) {
            taskCompletionSource.trySetException(e);
        }
    }

    @Override // a73
    public final void v(Object obj) {
        r45 r45Var = (r45) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = r45Var instanceof h28;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if ((r45Var instanceof o45) || (r45Var instanceof s45)) {
            taskCompletionSource.trySetException(new CancellationException());
        } else {
            taskCompletionSource.trySetException(r45Var);
        }
    }
}
