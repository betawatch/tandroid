// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m65 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw2 b;

    public /* synthetic */ m65(fw2 fw2Var, byte b) {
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
