// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c28 b;

    public /* synthetic */ f18(c28 c28Var, byte b) {
        this.a = b;
        this.b = c28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                f28 f28Var = c28Var.X0;
                if (f28Var != null) {
                    f28Var.invalidate();
                    break;
                }
                break;
            case 1:
                new dq8((e) new pv0(c28Var, (byte) 8), 14, true).show();
                break;
            case 2:
                f28 f28Var2 = c28Var.X0;
                if (f28Var2 != null) {
                    f28Var2.invalidate();
                    break;
                }
                break;
            case 3:
                c28Var.A0(false);
                break;
            default:
                boolean z = ac8.e(c28Var.z1).k;
                int i = 0;
                while (true) {
                    List list = t11.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        t11 t11Var = (t11) list.get(i);
                        int l = z ? t11Var.l() : t11Var.d();
                        String m = t11Var.m();
                        fa5 fa5Var = new fa5(c28Var, t11Var, l, (byte) 21);
                        a28 a28Var = new a28(c28Var, c28Var.getContext());
                        a28Var.setIcon(l);
                        a28Var.setText(m);
                        a28Var.setSelected(false);
                        a28Var.setOnClickListener(new ov7(fa5Var, (byte) 2));
                        a28Var.setOnLongClickListener(new mt(c28Var, (byte) 6));
                        c28Var.C1.a(a28Var, sye.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
