// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d03 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d03(j03 j03Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = j03Var;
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
                n03 n03Var = ((j03) obj2).a;
                if (n03Var.w != null && n03Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        n03Var.l.E(n03Var.W);
                    } else if (intValue == 1) {
                        n03Var.l.w(n03Var.W);
                    } else if (intValue == 2) {
                        n03Var.l.w(null);
                    } else if (intValue == 3) {
                        n03Var.l.J(n03Var.W);
                    } else if (intValue == 4) {
                        n03Var.l.t(n03Var.W);
                    } else if (intValue == 5) {
                        l47.d0(n03Var.r).d(2, n03Var.b0, n03Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    n03Var.d();
                    break;
                }
                break;
            case 1:
                t81 t81Var = (t81) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    t81Var.dismiss();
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
                pf9 pf9Var = (pf9) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((m0b) pf9Var.b).h.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ d03(pf9 pf9Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = pf9Var;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ d03(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
