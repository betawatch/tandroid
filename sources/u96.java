// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ra6 b;

    public /* synthetic */ u96(ra6 ra6Var, byte b) {
        this.a = b;
        this.b = ra6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ra6 ra6Var = this.b;
        switch (b) {
            case 0:
                r5c r5cVar = ra6Var.E0;
                if (r5cVar != null) {
                    ra6Var.E0 = null;
                    ra6Var.removeView(r5cVar);
                    break;
                }
                break;
            case 1:
                if (ra6Var.i0 != null) {
                    ra6Var.k0.postRunnable(new u96(ra6Var, (byte) 4), 200L);
                    break;
                }
                break;
            case 2:
                lc8 lc8Var = ra6Var.P0;
                if (lc8Var != null) {
                    lc8Var.invalidate();
                    break;
                }
                break;
            case 3:
                lc8 lc8Var2 = ra6Var.P0;
                if (lc8Var2 != null) {
                    lc8Var2.invalidate();
                    break;
                }
                break;
            case 4:
                ra6Var.e0();
                break;
            default:
                boolean z = jm8.e(ra6Var.t1).k;
                int i = 0;
                while (true) {
                    List list = u21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        u21 u21Var = (u21) list.get(i);
                        int l = z ? u21Var.l() : u21Var.d();
                        String m = u21Var.m();
                        rh5 rh5Var = new rh5(ra6Var, u21Var, l, (byte) 3);
                        pa6 pa6Var = new pa6(ra6Var, ra6Var.getContext());
                        pa6Var.setIcon(l);
                        pa6Var.setText(m);
                        pa6Var.setSelected(false);
                        pa6Var.setOnClickListener(new ck5(rh5Var, (byte) 19));
                        pa6Var.setOnLongClickListener(new au(ra6Var, (byte) 6));
                        ra6Var.w1.a(pa6Var, zdf.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
