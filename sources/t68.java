// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class t68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q78 b;

    public /* synthetic */ t68(q78 q78Var, byte b) {
        this.a = b;
        this.b = q78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q78 q78Var = this.b;
        switch (b) {
            case 0:
                t78 t78Var = q78Var.H0;
                if (t78Var != null) {
                    t78Var.invalidate();
                    break;
                }
                break;
            case 1:
                new dv8((e) new hw0(q78Var, (byte) 8), 14, true).show();
                break;
            case 2:
                t78 t78Var2 = q78Var.H0;
                if (t78Var2 != null) {
                    t78Var2.invalidate();
                    break;
                }
                break;
            case 3:
                q78Var.s0(false);
                break;
            default:
                boolean z = fh8.e(q78Var.l1).k;
                int i = 0;
                while (true) {
                    List list = n21.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        n21 n21Var = (n21) list.get(i);
                        int l = z ? n21Var.l() : n21Var.d();
                        String m = n21Var.m();
                        nb5 nb5Var = new nb5((Object) q78Var, (Object) n21Var, l, (byte) 23);
                        o78 o78Var = new o78(q78Var, q78Var.getContext());
                        o78Var.setIcon(l);
                        o78Var.setText(m);
                        o78Var.setSelected(false);
                        o78Var.setOnClickListener(new cr6(nb5Var, (byte) 9));
                        o78Var.setOnLongClickListener(new ku(q78Var, (byte) 7));
                        q78Var.o1.a(o78Var, euh.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
