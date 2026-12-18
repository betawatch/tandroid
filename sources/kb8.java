// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic8 b;

    public /* synthetic */ kb8(ic8 ic8Var, byte b) {
        this.a = b;
        this.b = ic8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ic8 ic8Var = this.b;
        switch (b) {
            case 0:
                lc8 lc8Var = ic8Var.H0;
                if (lc8Var != null) {
                    lc8Var.invalidate();
                    break;
                }
                break;
            case 1:
                new m09((e) new nw0(ic8Var, (byte) 8), 14, true).show();
                break;
            case 2:
                lc8 lc8Var2 = ic8Var.H0;
                if (lc8Var2 != null) {
                    lc8Var2.invalidate();
                    break;
                }
                break;
            case 3:
                ic8Var.s0(false);
                break;
            default:
                boolean z = jm8.e(ic8Var.j1).k;
                int i = 0;
                while (true) {
                    List list = u21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        u21 u21Var = (u21) list.get(i);
                        int l = z ? u21Var.l() : u21Var.d();
                        String m = u21Var.m();
                        rh5 rh5Var = new rh5(ic8Var, u21Var, l, (byte) 24);
                        gc8 gc8Var = new gc8(ic8Var, ic8Var.getContext());
                        gc8Var.setIcon(l);
                        gc8Var.setText(m);
                        gc8Var.setSelected(false);
                        gc8Var.setOnClickListener(new k67(rh5Var, (byte) 7));
                        gc8Var.setOnLongClickListener(new au(ic8Var, (byte) 7));
                        ic8Var.m1.a(gc8Var, zdf.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
