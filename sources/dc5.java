// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class dc5 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy2 b;

    public /* synthetic */ dc5(fy2 fy2Var, byte b) {
        this.a = b;
        this.b = fy2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        fy2 fy2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    fy2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(aq.class);
                    fy2Var.accept(0);
                    break;
                } catch (aq e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        fy2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            fy2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
