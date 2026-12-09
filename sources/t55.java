// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t55 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv2 b;

    public /* synthetic */ t55(vv2 vv2Var, byte b) {
        this.a = b;
        this.b = vv2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        vv2 vv2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    vv2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(ap.class);
                    vv2Var.accept(0);
                    break;
                } catch (ap e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        vv2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            vv2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
