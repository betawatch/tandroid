// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                new dq8((e) new ov0(c28Var, (byte) 8), 14, true).show();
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
                    List list = s11.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        s11 s11Var = (s11) list.get(i);
                        int l = z ? s11Var.l() : s11Var.d();
                        String m = s11Var.m();
                        ea5 ea5Var = new ea5(c28Var, s11Var, l, (byte) 21);
                        a28 a28Var = new a28(c28Var, c28Var.getContext());
                        a28Var.setIcon(l);
                        a28Var.setText(m);
                        a28Var.setSelected(false);
                        a28Var.setOnClickListener(new ov7(ea5Var, (byte) 2));
                        a28Var.setOnLongClickListener(new lt(c28Var, (byte) 6));
                        c28Var.C1.a(a28Var, tye.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
