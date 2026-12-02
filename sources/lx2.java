// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lx2(rx2 rx2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = rx2Var;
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
                vx2 vx2Var = ((rx2) obj2).a;
                if (vx2Var.w != null && vx2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        vx2Var.l.z(vx2Var.W);
                    } else if (intValue == 1) {
                        vx2Var.l.r(vx2Var.W);
                    } else if (intValue == 2) {
                        vx2Var.l.r(null);
                    } else if (intValue == 3) {
                        vx2Var.l.F(vx2Var.W);
                    } else if (intValue == 4) {
                        vx2Var.l.o(vx2Var.W);
                    } else if (intValue == 5) {
                        nv6.d0(vx2Var.r).d(2, vx2Var.b0, vx2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    vx2Var.d();
                    break;
                }
                break;
            case 1:
                c71 c71Var = (c71) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    c71Var.dismiss();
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
                xm8 xm8Var = (xm8) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((foa) xm8Var.b).J.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ lx2(xm8 xm8Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = xm8Var;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ lx2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
