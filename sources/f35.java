// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f35 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su2 b;

    public /* synthetic */ f35(su2 su2Var, byte b) {
        this.a = b;
        this.b = su2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        su2 su2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    su2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(zn.class);
                    su2Var.accept(0);
                    break;
                } catch (zn e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        su2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            su2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
