// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dj(int i, y71 y71Var, d01 d01Var, long j) {
        this.b = i;
        this.d = y71Var;
        this.e = d01Var;
        this.c = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        switch (b) {
            case 0:
                fed fedVar = new fed();
                fedVar.random_id = Utilities.b.nextInt();
                int i = this.b;
                ConnectionsManager.getInstance(i).sendRequest(fedVar, new ai(i, (y71) frameLayout, (d01) obj, this.c));
                break;
            default:
                im1 im1Var = (im1) frameLayout;
                Activity activity = (Activity) obj;
                if (view.isEnabled()) {
                    y71 y71Var = im1Var.M0;
                    if (!y71Var.U) {
                        y71Var.setLoading(true);
                        zcd zcdVar = new zcd();
                        int i2 = this.b;
                        zcdVar.peer = wp7.w1(i2).n1(this.c);
                        ConnectionsManager.getInstance(i2).sendRequest(zcdVar, new jn(im1Var, activity, (byte) 12));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ dj(im1 im1Var, int i, long j, Activity activity) {
        this.d = im1Var;
        this.b = i;
        this.c = j;
        this.e = activity;
    }
}
