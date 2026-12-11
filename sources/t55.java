// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t55 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tv2 b;

    public /* synthetic */ t55(tv2 tv2Var, byte b) {
        this.a = b;
        this.b = tv2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        tv2 tv2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    tv2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(ap.class);
                    tv2Var.accept(0);
                    break;
                } catch (ap e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        tv2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            tv2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
