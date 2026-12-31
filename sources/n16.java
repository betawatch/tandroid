// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n16 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j26 b;

    public /* synthetic */ n16(j26 j26Var, byte b) {
        this.a = b;
        this.b = j26Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        j26 j26Var = this.b;
        switch (b) {
            case 0:
                jue jueVar = j26Var.E0;
                if (jueVar != null) {
                    j26Var.E0 = null;
                    j26Var.removeView(jueVar);
                    break;
                }
                break;
            case 1:
                if (j26Var.i0 != null) {
                    j26Var.k0.postRunnable(new n16(j26Var, b2), 200L);
                    break;
                }
                break;
            case 2:
                j38 j38Var = j26Var.P0;
                if (j38Var != null) {
                    j38Var.invalidate();
                    break;
                }
                break;
            case 3:
                j38 j38Var2 = j26Var.P0;
                if (j38Var2 != null) {
                    j38Var2.invalidate();
                    break;
                }
                break;
            case 4:
                j26Var.e0();
                break;
            default:
                boolean z = jc8.e(j26Var.u1).k;
                int i = 0;
                while (true) {
                    List list = b21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        b21 b21Var = (b21) list.get(i);
                        int l = z ? b21Var.l() : b21Var.d();
                        String m = b21Var.m();
                        t85 t85Var = new t85(j26Var, b21Var, l, b2);
                        h26 h26Var = new h26(j26Var, j26Var.getContext());
                        h26Var.setIcon(l);
                        h26Var.setText(m);
                        h26Var.setSelected(false);
                        h26Var.setOnClickListener(new c15(t85Var, (byte) 21));
                        h26Var.setOnLongClickListener(new lu(j26Var, (byte) 6));
                        j26Var.x1.a(h26Var, g2i.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
