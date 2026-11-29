// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i25 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uu2 b;

    public /* synthetic */ i25(uu2 uu2Var, byte b) {
        this.a = b;
        this.b = uu2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        uu2 uu2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    uu2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(bp.class);
                    uu2Var.accept(0);
                    break;
                } catch (bp e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        uu2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            uu2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
