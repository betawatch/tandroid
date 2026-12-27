// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb6 b;

    public /* synthetic */ sa6(pb6 pb6Var, byte b) {
        this.a = b;
        this.b = pb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        pb6 pb6Var = this.b;
        switch (b) {
            case 0:
                opd opdVar = pb6Var.E0;
                if (opdVar != null) {
                    pb6Var.E0 = null;
                    pb6Var.removeView(opdVar);
                    break;
                }
                break;
            case 1:
                if (pb6Var.i0 != null) {
                    pb6Var.k0.postRunnable(new sa6(pb6Var, b2), 200L);
                    break;
                }
                break;
            case 2:
                vc8 vc8Var = pb6Var.P0;
                if (vc8Var != null) {
                    vc8Var.invalidate();
                    break;
                }
                break;
            case 3:
                vc8 vc8Var2 = pb6Var.P0;
                if (vc8Var2 != null) {
                    vc8Var2.invalidate();
                    break;
                }
                break;
            case 4:
                pb6Var.f0();
                break;
            default:
                boolean z = rm8.e(pb6Var.u1).k;
                int i = 0;
                while (true) {
                    List list = n31.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        n31 n31Var = (n31) list.get(i);
                        int l = z ? n31Var.l() : n31Var.d();
                        String m = n31Var.m();
                        nf5 nf5Var = new nf5(pb6Var, n31Var, l, (byte) 4);
                        nb6 nb6Var = new nb6(pb6Var, pb6Var.getContext());
                        nb6Var.setIcon(l);
                        nb6Var.setText(m);
                        nb6Var.setSelected(false);
                        nb6Var.setOnClickListener(new s75(nf5Var, (byte) 21));
                        nb6Var.setOnLongClickListener(new yu(pb6Var, (byte) 6));
                        pb6Var.x1.a(nb6Var, hyg.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
