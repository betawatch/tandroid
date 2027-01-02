// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class tz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q08 b;

    public /* synthetic */ tz7(q08 q08Var, byte b) {
        this.a = b;
        this.b = q08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q08 q08Var = this.b;
        switch (b) {
            case 0:
                t08 t08Var = q08Var.H0;
                if (t08Var != null) {
                    t08Var.invalidate();
                    break;
                }
                break;
            case 1:
                new gn8((e) new sv0(q08Var, (byte) 8), 14, true).show();
                break;
            case 2:
                t08 t08Var2 = q08Var.H0;
                if (t08Var2 != null) {
                    t08Var2.invalidate();
                    break;
                }
                break;
            case 3:
                q08Var.s0(false);
                break;
            default:
                boolean z = r98.e(q08Var.l1).k;
                int i = 0;
                while (true) {
                    List list = w11.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        w11 w11Var = (w11) list.get(i);
                        int l = z ? w11Var.l() : w11Var.d();
                        String m = w11Var.m();
                        x65 x65Var = new x65((Object) q08Var, (Object) w11Var, l, (byte) 23);
                        o08 o08Var = new o08(q08Var, q08Var.getContext());
                        o08Var.setIcon(l);
                        o08Var.setText(m);
                        o08Var.setSelected(false);
                        o08Var.setOnClickListener(new gl6(x65Var, (byte) 9));
                        o08Var.setOnLongClickListener(new lu(q08Var, (byte) 7));
                        q08Var.o1.a(o08Var, f2i.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
