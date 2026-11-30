// default package

import android.location.Location;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h25 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt2 b;

    public /* synthetic */ h25(yt2 yt2Var, byte b) {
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
                    task.getResult(ao.class);
                    yt2Var.accept(0);
                    break;
                } catch (ao e) {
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
