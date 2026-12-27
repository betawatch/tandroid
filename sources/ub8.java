// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ub8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc8 b;

    public /* synthetic */ ub8(sc8 sc8Var, byte b) {
        this.a = b;
        this.b = sc8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                vc8 vc8Var = sc8Var.H0;
                if (vc8Var != null) {
                    vc8Var.invalidate();
                    break;
                }
                break;
            case 1:
                new w09((e) new hx0(sc8Var, (byte) 8), 14, true).show();
                break;
            case 2:
                vc8 vc8Var2 = sc8Var.H0;
                if (vc8Var2 != null) {
                    vc8Var2.invalidate();
                    break;
                }
                break;
            case 3:
                sc8Var.s0(false);
                break;
            default:
                boolean z = rm8.e(sc8Var.l1).k;
                int i = 0;
                while (true) {
                    List list = n31.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        n31 n31Var = (n31) list.get(i);
                        int l = z ? n31Var.l() : n31Var.d();
                        String m = n31Var.m();
                        nf5 nf5Var = new nf5(sc8Var, n31Var, l, (byte) 23);
                        qc8 qc8Var = new qc8(sc8Var, sc8Var.getContext());
                        qc8Var.setIcon(l);
                        qc8Var.setText(m);
                        qc8Var.setSelected(false);
                        qc8Var.setOnClickListener(new nw6(nf5Var, (byte) 9));
                        qc8Var.setOnLongClickListener(new yu(sc8Var, (byte) 7));
                        sc8Var.o1.a(qc8Var, hyg.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
