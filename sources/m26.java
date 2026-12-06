// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i36 b;

    public /* synthetic */ m26(i36 i36Var, byte b) {
        this.a = b;
        this.b = i36Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i36 i36Var = this.b;
        switch (b) {
            case 0:
                avb avbVar = i36Var.A0;
                if (avbVar != null) {
                    i36Var.A0 = null;
                    i36Var.removeView(avbVar);
                    break;
                }
                break;
            case 1:
                if (i36Var.e0 != null) {
                    i36Var.g0.postRunnable(new m26(i36Var, (byte) 4), 200L);
                    break;
                }
                break;
            case 2:
                t38 t38Var = i36Var.L0;
                if (t38Var != null) {
                    t38Var.invalidate();
                    break;
                }
                break;
            case 3:
                t38 t38Var2 = i36Var.L0;
                if (t38Var2 != null) {
                    t38Var2.invalidate();
                    break;
                }
                break;
            case 4:
                i36Var.e0();
                break;
            default:
                boolean z = pd8.e(i36Var.p1).k;
                int i = 0;
                while (true) {
                    List list = y11.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        y11 y11Var = (y11) list.get(i);
                        int l = z ? y11Var.l() : y11Var.d();
                        String m = y11Var.m();
                        ta5 ta5Var = new ta5(i36Var, y11Var, l, (byte) 3);
                        g36 g36Var = new g36(i36Var, i36Var.getContext());
                        g36Var.setIcon(l);
                        g36Var.setText(m);
                        g36Var.setSelected(false);
                        g36Var.setOnClickListener(new bf5(ta5Var, (byte) 15));
                        g36Var.setOnLongClickListener(new rt(i36Var, (byte) 5));
                        i36Var.s1.a(g36Var, n0f.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
