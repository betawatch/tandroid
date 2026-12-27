// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ec5 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gy2 b;

    public /* synthetic */ ec5(gy2 gy2Var, byte b) {
        this.a = b;
        this.b = gy2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        gy2 gy2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    gy2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(aq.class);
                    gy2Var.accept(0);
                    break;
                } catch (aq e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        gy2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            gy2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
