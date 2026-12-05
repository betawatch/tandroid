// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ey2(ky2 ky2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = ky2Var;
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
                oy2 oy2Var = ((ky2) obj2).a;
                if (oy2Var.w != null && oy2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        oy2Var.l.z(oy2Var.W);
                    } else if (intValue == 1) {
                        oy2Var.l.r(oy2Var.W);
                    } else if (intValue == 2) {
                        oy2Var.l.r(null);
                    } else if (intValue == 3) {
                        oy2Var.l.H(oy2Var.W);
                    } else if (intValue == 4) {
                        oy2Var.l.o(oy2Var.W);
                    } else if (intValue == 5) {
                        sw6.d0(oy2Var.r).d(2, oy2Var.b0, oy2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    oy2Var.d();
                    break;
                }
                break;
            case 1:
                p71 p71Var = (p71) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    p71Var.dismiss();
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 2:
                Runnable runnable2 = (Runnable) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (!z) {
                    runnable2 = runnable3;
                }
                runnable2.run();
                break;
            default:
                mc9 mc9Var = (mc9) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((bqa) mc9Var.b).J.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ ey2(mc9 mc9Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = mc9Var;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ ey2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
