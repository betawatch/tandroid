// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y58 b;

    public /* synthetic */ a58(y58 y58Var, byte b) {
        this.a = b;
        this.b = y58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                b68 b68Var = y58Var.H0;
                if (b68Var != null) {
                    b68Var.invalidate();
                    break;
                }
                break;
            case 1:
                new lt8((e) new hw0(y58Var, (byte) 8), 14, true).show();
                break;
            case 2:
                b68 b68Var2 = y58Var.H0;
                if (b68Var2 != null) {
                    b68Var2.invalidate();
                    break;
                }
                break;
            case 3:
                y58Var.s0(false);
                break;
            default:
                boolean z = nf8.e(y58Var.l1).k;
                int i = 0;
                while (true) {
                    List list = m21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        m21 m21Var = (m21) list.get(i);
                        int l = z ? m21Var.l() : m21Var.d();
                        String m = m21Var.m();
                        lb5 lb5Var = new lb5((Object) y58Var, (Object) m21Var, l, (byte) 23);
                        w58 w58Var = new w58(y58Var, y58Var.getContext());
                        w58Var.setIcon(l);
                        w58Var.setText(m);
                        w58Var.setSelected(false);
                        w58Var.setOnClickListener(new hq6(lb5Var, (byte) 9));
                        w58Var.setOnLongClickListener(new ku(y58Var, (byte) 7));
                        y58Var.o1.a(w58Var, nqh.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
