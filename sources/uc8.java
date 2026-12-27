// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sd8 b;

    public /* synthetic */ uc8(sd8 sd8Var, byte b) {
        this.a = b;
        this.b = sd8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sd8 sd8Var = this.b;
        switch (b) {
            case 0:
                vd8 vd8Var = sd8Var.H0;
                if (vd8Var != null) {
                    vd8Var.invalidate();
                    break;
                }
                break;
            case 1:
                new w19((e) new hx0(sd8Var, (byte) 8), 14, true).show();
                break;
            case 2:
                vd8 vd8Var2 = sd8Var.H0;
                if (vd8Var2 != null) {
                    vd8Var2.invalidate();
                    break;
                }
                break;
            case 3:
                sd8Var.s0(false);
                break;
            default:
                boolean z = rn8.e(sd8Var.l1).k;
                int i = 0;
                while (true) {
                    List list = o31.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        o31 o31Var = (o31) list.get(i);
                        int l = z ? o31Var.l() : o31Var.d();
                        String m = o31Var.m();
                        pf5 pf5Var = new pf5(sd8Var, o31Var, l, (byte) 23);
                        qd8 qd8Var = new qd8(sd8Var, sd8Var.getContext());
                        qd8Var.setIcon(l);
                        qd8Var.setText(m);
                        qd8Var.setSelected(false);
                        qd8Var.setOnClickListener(new pw6(pf5Var, (byte) 9));
                        qd8Var.setOnLongClickListener(new yu(sd8Var, (byte) 7));
                        sd8Var.o1.a(qd8Var, tzg.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
