// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r58 b;

    public /* synthetic */ u48(r58 r58Var, byte b) {
        this.a = b;
        this.b = r58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r58 r58Var = this.b;
        switch (b) {
            case 0:
                u58 u58Var = r58Var.E0;
                if (u58Var != null) {
                    u58Var.invalidate();
                    break;
                }
                break;
            case 1:
                new rt8((e) new zv0(r58Var, (byte) 8), 14, true).show();
                break;
            case 2:
                u58 u58Var2 = r58Var.E0;
                if (u58Var2 != null) {
                    u58Var2.invalidate();
                    break;
                }
                break;
            case 3:
                r58Var.s0(false);
                break;
            default:
                boolean z = qf8.e(r58Var.g1).k;
                int i = 0;
                while (true) {
                    List list = d21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        d21 d21Var = (d21) list.get(i);
                        int l = z ? d21Var.l() : d21Var.d();
                        String m = d21Var.m();
                        vc5 vc5Var = new vc5(r58Var, d21Var, l, (byte) 24);
                        p58 p58Var = new p58(r58Var, r58Var.getContext());
                        p58Var.setIcon(l);
                        p58Var.setText(m);
                        p58Var.setSelected(false);
                        p58Var.setOnClickListener(new dc7(vc5Var, (byte) 6));
                        p58Var.setOnLongClickListener(new yt(r58Var, (byte) 6));
                        r58Var.j1.a(p58Var, h3f.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
