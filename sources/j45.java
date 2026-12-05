// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j45 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lv2 b;

    public /* synthetic */ j45(lv2 lv2Var, byte b) {
        this.a = b;
        this.b = lv2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        lv2 lv2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    lv2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(oo.class);
                    lv2Var.accept(0);
                    break;
                } catch (oo e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        lv2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            lv2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
