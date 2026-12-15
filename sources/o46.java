// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k56 b;

    public /* synthetic */ o46(k56 k56Var, byte b) {
        this.a = b;
        this.b = k56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k56 k56Var = this.b;
        switch (b) {
            case 0:
                nxb nxbVar = k56Var.B0;
                if (nxbVar != null) {
                    k56Var.B0 = null;
                    k56Var.removeView(nxbVar);
                    break;
                }
                break;
            case 1:
                if (k56Var.f0 != null) {
                    k56Var.h0.postRunnable(new o46(k56Var, (byte) 4), 200L);
                    break;
                }
                break;
            case 2:
                v58 v58Var = k56Var.M0;
                if (v58Var != null) {
                    v58Var.invalidate();
                    break;
                }
                break;
            case 3:
                v58 v58Var2 = k56Var.M0;
                if (v58Var2 != null) {
                    v58Var2.invalidate();
                    break;
                }
                break;
            case 4:
                k56Var.e0();
                break;
            default:
                boolean z = rf8.e(k56Var.q1).k;
                int i = 0;
                while (true) {
                    List list = d21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        d21 d21Var = (d21) list.get(i);
                        int l = z ? d21Var.l() : d21Var.d();
                        String m = d21Var.m();
                        wc5 wc5Var = new wc5(k56Var, d21Var, l, (byte) 3);
                        i56 i56Var = new i56(k56Var, k56Var.getContext());
                        i56Var.setIcon(l);
                        i56Var.setText(m);
                        i56Var.setSelected(false);
                        i56Var.setOnClickListener(new rg5(wc5Var, (byte) 18));
                        i56Var.setOnLongClickListener(new yt(k56Var, (byte) 5));
                        k56Var.t1.a(i56Var, j3f.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
