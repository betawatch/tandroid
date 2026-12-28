// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class c85 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov2 b;

    public /* synthetic */ c85(ov2 ov2Var, byte b) {
        this.a = b;
        this.b = ov2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        ov2 ov2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    ov2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(np.class);
                    ov2Var.accept(0);
                    break;
                } catch (np e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        ov2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            ov2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
