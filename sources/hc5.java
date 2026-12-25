// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class hc5 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my2 b;

    public /* synthetic */ hc5(my2 my2Var, byte b) {
        this.a = b;
        this.b = my2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        my2 my2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    my2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(cq.class);
                    my2Var.accept(0);
                    break;
                } catch (cq e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        my2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            my2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
