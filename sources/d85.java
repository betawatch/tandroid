// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class d85 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pv2 b;

    public /* synthetic */ d85(pv2 pv2Var, byte b) {
        this.a = b;
        this.b = pv2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        pv2 pv2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    pv2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(np.class);
                    pv2Var.accept(0);
                    break;
                } catch (np e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        pv2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            pv2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
