// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cb5 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lx2 b;

    public /* synthetic */ cb5(lx2 lx2Var, byte b) {
        this.a = b;
        this.b = lx2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        lx2 lx2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    lx2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(cp.class);
                    lx2Var.accept(0);
                    break;
                } catch (cp e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        lx2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            lx2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
