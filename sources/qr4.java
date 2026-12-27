// default package

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qr4 implements z63 {
    public final /* synthetic */ CancellationToken a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ bt6 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Runnable[] e;

    public qr4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, bt6 bt6Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = bt6Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override // z63
    public final void onResult(Object obj) {
        t45 t45Var = (t45) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (cancellationToken.isCancellationRequested()) {
            return;
        }
        try {
            String string = new JSONObject(((Bundle) t45Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
            this.c.run();
            cvc cvcVar = new cvc();
            cvcVar.google_token = string;
            int i = this.d;
            ux2 ux2Var = new ux2(i, ConnectionsManager.getInstance(i).sendRequestTyped(cvcVar, new oc((byte) 0), new ui2(cancellationToken, taskCompletionSource, (byte) 14), 8), (byte) 3);
            Runnable[] runnableArr = this.e;
            runnableArr[0] = ux2Var;
            if (cancellationToken.isCancellationRequested()) {
                runnableArr[0].run();
            }
        } catch (Exception e) {
            taskCompletionSource.trySetException(e);
        }
    }

    @Override // z63
    public final void v(Object obj) {
        q45 q45Var = (q45) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = q45Var instanceof t18;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if ((q45Var instanceof n45) || (q45Var instanceof r45)) {
            taskCompletionSource.trySetException(new CancellationException());
        } else {
            taskCompletionSource.trySetException(q45Var);
        }
    }
}
