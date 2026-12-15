// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o58 b;

    public /* synthetic */ r48(o58 o58Var, byte b) {
        this.a = b;
        this.b = o58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                r58 r58Var = o58Var.E0;
                if (r58Var != null) {
                    r58Var.invalidate();
                    break;
                }
                break;
            case 1:
                new ot8((e) new zv0(o58Var, (byte) 8), 14, true).show();
                break;
            case 2:
                r58 r58Var2 = o58Var.E0;
                if (r58Var2 != null) {
                    r58Var2.invalidate();
                    break;
                }
                break;
            case 3:
                o58Var.s0(false);
                break;
            default:
                boolean z = nf8.e(o58Var.g1).k;
                int i = 0;
                while (true) {
                    List list = d21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        d21 d21Var = (d21) list.get(i);
                        int l = z ? d21Var.l() : d21Var.d();
                        String m = d21Var.m();
                        tc5 tc5Var = new tc5(o58Var, d21Var, l, (byte) 23);
                        m58 m58Var = new m58(o58Var, o58Var.getContext());
                        m58Var.setIcon(l);
                        m58Var.setText(m);
                        m58Var.setSelected(false);
                        m58Var.setOnClickListener(new zb7(tc5Var, (byte) 6));
                        m58Var.setOnLongClickListener(new yt(o58Var, (byte) 6));
                        o58Var.j1.a(m58Var, x2f.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
