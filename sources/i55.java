// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class i55 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au2 b;

    public /* synthetic */ i55(au2 au2Var, byte b) {
        this.a = b;
        this.b = au2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        au2 au2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    au2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(pp.class);
                    au2Var.accept(0);
                    break;
                } catch (pp e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        au2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            au2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
