// default package

import android.os.Bundle;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qj4 implements l13 {
    public final /* synthetic */ CancellationToken a;
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ hh6 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Runnable[] e;

    public qj4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, hh6 hh6Var, int i, Runnable[] runnableArr) {
        this.a = cancellationToken;
        this.b = taskCompletionSource;
        this.c = hh6Var;
        this.d = i;
        this.e = runnableArr;
    }

    @Override // l13
    public final void B(Object obj) {
        hw4 hw4Var = (hw4) obj;
        if (this.a.isCancellationRequested()) {
            return;
        }
        boolean z = hw4Var instanceof mp7;
        TaskCompletionSource taskCompletionSource = this.b;
        if (z) {
            taskCompletionSource.trySetException(new Exception("EMPTY"));
        } else if ((hw4Var instanceof ew4) || (hw4Var instanceof iw4)) {
            taskCompletionSource.trySetException(new CancellationException());
        } else {
            taskCompletionSource.trySetException(hw4Var);
        }
    }

    @Override // l13
    public final void onResult(Object obj) {
        kw4 kw4Var = (kw4) obj;
        TaskCompletionSource taskCompletionSource = this.b;
        CancellationToken cancellationToken = this.a;
        if (cancellationToken.isCancellationRequested()) {
            return;
        }
        try {
            String string = new JSONObject(((Bundle) kw4Var.a.a).getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON")).getJSONObject("data").getJSONObject("vp_token").getJSONArray("firebase").getString(0);
            this.c.run();
            q0e q0eVar = new q0e();
            q0eVar.google_token = string;
            int i = this.d;
            ss2 ss2Var = new ss2(i, ConnectionsManager.getInstance(i).sendRequestTyped(q0eVar, new mc((byte) 0), new de2(cancellationToken, taskCompletionSource, (byte) 14), 8), (byte) 3);
            Runnable[] runnableArr = this.e;
            runnableArr[0] = ss2Var;
            if (cancellationToken.isCancellationRequested()) {
                runnableArr[0].run();
            }
        } catch (Exception e) {
            taskCompletionSource.trySetException(e);
        }
    }
}
