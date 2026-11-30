// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f06 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b16 b;

    public /* synthetic */ f06(b16 b16Var, byte b) {
        this.a = b;
        this.b = b16Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b16 b16Var = this.b;
        switch (b) {
            case 0:
                frb frbVar = b16Var.Q0;
                if (frbVar != null) {
                    b16Var.Q0 = null;
                    b16Var.removeView(frbVar);
                    break;
                }
                break;
            case 1:
                if (b16Var.u0 != null) {
                    b16Var.w0.postRunnable(new f06(b16Var, (byte) 4), 200L);
                    break;
                }
                break;
            case 2:
                k08 k08Var = b16Var.b1;
                if (k08Var != null) {
                    k08Var.invalidate();
                    break;
                }
                break;
            case 3:
                k08 k08Var2 = b16Var.b1;
                if (k08Var2 != null) {
                    k08Var2.invalidate();
                    break;
                }
                break;
            case 4:
                b16Var.k0();
                break;
            default:
                boolean z = fa8.e(b16Var.F1).k;
                int i = 0;
                while (true) {
                    List list = v01.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        v01 v01Var = (v01) list.get(i);
                        int l = z ? v01Var.l() : v01Var.d();
                        String m = v01Var.m();
                        m85 m85Var = new m85(b16Var, v01Var, l, (byte) 3);
                        z06 z06Var = new z06(b16Var, b16Var.getContext());
                        z06Var.setIcon(l);
                        z06Var.setText(m);
                        z06Var.setSelected(false);
                        z06Var.setOnClickListener(new uc5(m85Var, (byte) 15));
                        z06Var.setOnLongClickListener(new ys(b16Var, (byte) 5));
                        b16Var.I1.a(z06Var, rwe.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
