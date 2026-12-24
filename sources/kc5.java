// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class kc5 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy2 b;

    public /* synthetic */ kc5(oy2 oy2Var, byte b) {
        this.a = b;
        this.b = oy2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        oy2 oy2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    oy2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(cq.class);
                    oy2Var.accept(0);
                    break;
                } catch (cq e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        oy2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            oy2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
