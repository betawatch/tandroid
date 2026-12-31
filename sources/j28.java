// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class j28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g38 b;

    public /* synthetic */ j28(g38 g38Var, byte b) {
        this.a = b;
        this.b = g38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g38 g38Var = this.b;
        switch (b) {
            case 0:
                j38 j38Var = g38Var.H0;
                if (j38Var != null) {
                    j38Var.invalidate();
                    break;
                }
                break;
            case 1:
                new gq8((e) new wv0(g38Var, (byte) 8), 14, true).show();
                break;
            case 2:
                j38 j38Var2 = g38Var.H0;
                if (j38Var2 != null) {
                    j38Var2.invalidate();
                    break;
                }
                break;
            case 3:
                g38Var.s0(false);
                break;
            default:
                boolean z = jc8.e(g38Var.l1).k;
                int i = 0;
                while (true) {
                    List list = b21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        b21 b21Var = (b21) list.get(i);
                        int l = z ? b21Var.l() : b21Var.d();
                        String m = b21Var.m();
                        t85 t85Var = new t85((Object) g38Var, (Object) b21Var, l, (byte) 23);
                        e38 e38Var = new e38(g38Var, g38Var.getContext());
                        e38Var.setIcon(l);
                        e38Var.setText(m);
                        e38Var.setSelected(false);
                        e38Var.setOnClickListener(new ln6(t85Var, (byte) 9));
                        e38Var.setOnLongClickListener(new lu(g38Var, (byte) 7));
                        g38Var.o1.a(e38Var, g2i.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
