// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n15 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt2 b;

    public /* synthetic */ n15(yt2 yt2Var, byte b) {
        this.a = b;
        this.b = yt2Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        yt2 yt2Var = this.b;
        switch (b) {
            case 0:
                if (task.getException() == null) {
                    yt2Var.accept((Location) task.getResult());
                    break;
                }
                break;
            default:
                try {
                    task.getResult(zn.class);
                    yt2Var.accept(0);
                    break;
                } catch (zn e) {
                    int statusCode = e.getStatusCode();
                    if (statusCode == 6) {
                        yt2Var.accept(1);
                        return;
                    } else {
                        if (statusCode == 8502) {
                            yt2Var.accept(2);
                            return;
                        }
                        return;
                    }
                }
        }
    }
}
