// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class m35 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dt2 b;

    public /* synthetic */ m35(dt2 dt2Var, byte b) {
        this.a = b;
        this.b = dt2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        dt2 dt2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    dt2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(pp.class);
                    dt2Var.accept(0);
                    break;
                } catch (pp e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        dt2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            dt2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
