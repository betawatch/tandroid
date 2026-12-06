// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class t28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q38 b;

    public /* synthetic */ t28(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                t38 t38Var = q38Var.D0;
                if (t38Var != null) {
                    t38Var.invalidate();
                    break;
                }
                break;
            case 1:
                new tr8((e) new uv0(q38Var, (byte) 8), 14, true).show();
                break;
            case 2:
                t38 t38Var2 = q38Var.D0;
                if (t38Var2 != null) {
                    t38Var2.invalidate();
                    break;
                }
                break;
            case 3:
                q38Var.s0(false);
                break;
            default:
                boolean z = pd8.e(q38Var.f1).k;
                int i = 0;
                while (true) {
                    List list = y11.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        y11 y11Var = (y11) list.get(i);
                        int l = z ? y11Var.l() : y11Var.d();
                        String m = y11Var.m();
                        ta5 ta5Var = new ta5(q38Var, y11Var, l, (byte) 21);
                        o38 o38Var = new o38(q38Var, q38Var.getContext());
                        o38Var.setIcon(l);
                        o38Var.setText(m);
                        o38Var.setSelected(false);
                        o38Var.setOnClickListener(new os7(ta5Var, (byte) 3));
                        o38Var.setOnLongClickListener(new rt(q38Var, (byte) 6));
                        q38Var.i1.a(o38Var, n0f.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
