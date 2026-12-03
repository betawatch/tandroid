// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b45 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mv2 b;

    public /* synthetic */ b45(mv2 mv2Var, byte b) {
        this.a = b;
        this.b = mv2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        mv2 mv2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    mv2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(oo.class);
                    mv2Var.accept(0);
                    break;
                } catch (oo e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        mv2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            mv2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
