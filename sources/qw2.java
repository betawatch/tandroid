// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qw2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qw2(ww2 ww2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = ww2Var;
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
                ax2 ax2Var = ((ww2) obj2).a;
                if (ax2Var.w != null && ax2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        ax2Var.l.z(ax2Var.W);
                    } else if (intValue == 1) {
                        ax2Var.l.s(ax2Var.W);
                    } else if (intValue == 2) {
                        ax2Var.l.s(null);
                    } else if (intValue == 3) {
                        ax2Var.l.G(ax2Var.W);
                    } else if (intValue == 4) {
                        ax2Var.l.o(ax2Var.W);
                    } else if (intValue == 5) {
                        ot6.d0(ax2Var.r).d(2, ax2Var.b0, ax2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    ax2Var.d();
                    break;
                }
                break;
            case 1:
                r61 r61Var = (r61) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    r61Var.dismiss();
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
                us8 us8Var = (us8) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((sla) us8Var.b).J.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ qw2(us8 us8Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = us8Var;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ qw2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
