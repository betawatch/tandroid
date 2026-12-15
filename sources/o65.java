// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o65 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw2 b;

    public /* synthetic */ o65(fw2 fw2Var, byte b) {
        this.a = b;
        this.b = fw2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        fw2 fw2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    fw2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(bp.class);
                    fw2Var.accept(0);
                    break;
                } catch (bp e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        fw2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            fw2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
