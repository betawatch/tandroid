// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l65 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw2 b;

    public /* synthetic */ l65(fw2 fw2Var, byte b) {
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
