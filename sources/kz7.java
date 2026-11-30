// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h08 b;

    public /* synthetic */ kz7(h08 h08Var, byte b) {
        this.a = b;
        this.b = h08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h08 h08Var = this.b;
        switch (b) {
            case 0:
                k08 k08Var = h08Var.T0;
                if (k08Var != null) {
                    k08Var.invalidate();
                    break;
                }
                break;
            case 1:
                new io8((e) new qu0(h08Var, (byte) 8), 14, true).show();
                break;
            case 2:
                k08 k08Var2 = h08Var.T0;
                if (k08Var2 != null) {
                    k08Var2.invalidate();
                    break;
                }
                break;
            case 3:
                h08Var.y0(false);
                break;
            default:
                boolean z = fa8.e(h08Var.v1).k;
                int i = 0;
                while (true) {
                    List list = v01.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        v01 v01Var = (v01) list.get(i);
                        int l = z ? v01Var.l() : v01Var.d();
                        String m = v01Var.m();
                        m85 m85Var = new m85(h08Var, v01Var, l, (byte) 20);
                        f08 f08Var = new f08(h08Var, h08Var.getContext());
                        f08Var.setIcon(l);
                        f08Var.setText(m);
                        f08Var.setSelected(false);
                        f08Var.setOnClickListener(new tt7(m85Var, (byte) 2));
                        f08Var.setOnLongClickListener(new ys(h08Var, (byte) 6));
                        h08Var.y1.a(f08Var, rwe.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
