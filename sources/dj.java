// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dj(int i, z71 z71Var, d01 d01Var, long j) {
        this.b = i;
        this.d = z71Var;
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
                pfd pfdVar = new pfd();
                pfdVar.random_id = Utilities.b.nextInt();
                int i = this.b;
                ConnectionsManager.getInstance(i).sendRequest(pfdVar, new ai(i, (z71) frameLayout, (d01) obj, this.c));
                break;
            default:
                jm1 jm1Var = (jm1) frameLayout;
                Activity activity = (Activity) obj;
                if (view.isEnabled()) {
                    z71 z71Var = jm1Var.M0;
                    if (!z71Var.U) {
                        z71Var.setLoading(true);
                        jed jedVar = new jed();
                        int i2 = this.b;
                        jedVar.peer = kq7.w1(i2).n1(this.c);
                        ConnectionsManager.getInstance(i2).sendRequest(jedVar, new jn(jm1Var, activity, (byte) 12));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ dj(jm1 jm1Var, int i, long j, Activity activity) {
        this.d = jm1Var;
        this.b = i;
        this.c = j;
        this.e = activity;
    }
}
