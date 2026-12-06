// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class p45 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pv2 b;

    public /* synthetic */ p45(pv2 pv2Var, byte b) {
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
                    task.getResult(to.class);
                    pv2Var.accept(0);
                    break;
                } catch (to e) {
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
