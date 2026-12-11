// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ly2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ly2(ry2 ry2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = ry2Var;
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
                vy2 vy2Var = ((ry2) obj2).a;
                if (vy2Var.w != null && vy2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        vy2Var.l.z(vy2Var.W);
                    } else if (intValue == 1) {
                        vy2Var.l.r(vy2Var.W);
                    } else if (intValue == 2) {
                        vy2Var.l.r(null);
                    } else if (intValue == 3) {
                        vy2Var.l.G(vy2Var.W);
                    } else if (intValue == 4) {
                        vy2Var.l.o(vy2Var.W);
                    } else if (intValue == 5) {
                        rx6.d0(vy2Var.r).d(2, vy2Var.b0, vy2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    vy2Var.d();
                    break;
                }
                break;
            case 1:
                z71 z71Var = (z71) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    z71Var.dismiss();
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
                uj9 uj9Var = (uj9) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((era) uj9Var.b).J.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ ly2(uj9 uj9Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = uj9Var;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ ly2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
