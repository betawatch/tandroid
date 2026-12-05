// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d36 b;

    public /* synthetic */ h26(d36 d36Var, byte b) {
        this.a = b;
        this.b = d36Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d36 d36Var = this.b;
        switch (b) {
            case 0:
                tub tubVar = d36Var.U0;
                if (tubVar != null) {
                    d36Var.U0 = null;
                    d36Var.removeView(tubVar);
                    break;
                }
                break;
            case 1:
                if (d36Var.y0 != null) {
                    d36Var.A0.postRunnable(new h26(d36Var, (byte) 4), 200L);
                    break;
                }
                break;
            case 2:
                m38 m38Var = d36Var.f1;
                if (m38Var != null) {
                    m38Var.invalidate();
                    break;
                }
                break;
            case 3:
                m38 m38Var2 = d36Var.f1;
                if (m38Var2 != null) {
                    m38Var2.invalidate();
                    break;
                }
                break;
            case 4:
                d36Var.m0();
                break;
            default:
                boolean z = id8.e(d36Var.J1).k;
                int i = 0;
                while (true) {
                    List list = t11.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        t11 t11Var = (t11) list.get(i);
                        int l = z ? t11Var.l() : t11Var.d();
                        String m = t11Var.m();
                        na5 na5Var = new na5(d36Var, t11Var, l, (byte) 3);
                        b36 b36Var = new b36(d36Var, d36Var.getContext());
                        b36Var.setIcon(l);
                        b36Var.setText(m);
                        b36Var.setSelected(false);
                        b36Var.setOnClickListener(new ve5(na5Var, (byte) 15));
                        b36Var.setOnLongClickListener(new mt(d36Var, (byte) 5));
                        d36Var.M1.a(b36Var, j0f.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
