// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y48 b;

    public /* synthetic */ a48(y48 y48Var, byte b) {
        this.a = b;
        this.b = y48Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y48 y48Var = this.b;
        switch (b) {
            case 0:
                b58 b58Var = y48Var.D0;
                if (b58Var != null) {
                    b58Var.invalidate();
                    break;
                }
                break;
            case 1:
                new ys8((e) new zv0(y48Var, (byte) 8), 14, true).show();
                break;
            case 2:
                b58 b58Var2 = y48Var.D0;
                if (b58Var2 != null) {
                    b58Var2.invalidate();
                    break;
                }
                break;
            case 3:
                y48Var.s0(false);
                break;
            default:
                boolean z = ue8.e(y48Var.f1).k;
                int i = 0;
                while (true) {
                    List list = d21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        d21 d21Var = (d21) list.get(i);
                        int l = z ? d21Var.l() : d21Var.d();
                        String m = d21Var.m();
                        yb5 yb5Var = new yb5(y48Var, d21Var, l, (byte) 23);
                        w48 w48Var = new w48(y48Var, y48Var.getContext());
                        w48Var.setIcon(l);
                        w48Var.setText(m);
                        w48Var.setSelected(false);
                        w48Var.setOnClickListener(new sc7(yb5Var, (byte) 5));
                        w48Var.setOnLongClickListener(new xt(y48Var, (byte) 6));
                        y48Var.i1.a(w48Var, k1f.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
