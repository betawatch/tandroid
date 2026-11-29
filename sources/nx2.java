// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx2 implements View.OnClickListener {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nx2(tx2 tx2Var, ArrayList arrayList, boolean z) {
        this.c = tx2Var;
        this.d = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                xx2 xx2Var = ((tx2) obj2).a;
                if (xx2Var.w != null && xx2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        xx2Var.l.A(xx2Var.W);
                    } else if (intValue == 1) {
                        xx2Var.l.t(xx2Var.W);
                    } else if (intValue == 2) {
                        xx2Var.l.t(null);
                    } else if (intValue == 3) {
                        xx2Var.l.H(xx2Var.W);
                    } else if (intValue == 4) {
                        xx2Var.l.p(xx2Var.W);
                    } else if (intValue == 5) {
                        iu6.d0(xx2Var.r).d(2, xx2Var.b0, xx2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    xx2Var.d();
                    break;
                }
                break;
            case 1:
                q71 q71Var = (q71) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    q71Var.dismiss();
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            default:
                et8 et8Var = (et8) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (z) {
                    ((zla) et8Var.b).J.p();
                }
                runnable2.run();
                break;
        }
    }

    public /* synthetic */ nx2(et8 et8Var, boolean z, Runnable runnable) {
        this.c = et8Var;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ nx2(boolean z, q71 q71Var, Runnable runnable) {
        this.b = z;
        this.c = q71Var;
        this.d = runnable;
    }
}
