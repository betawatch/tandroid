// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb6 b;

    public /* synthetic */ ua6(rb6 rb6Var, byte b) {
        this.a = b;
        this.b = rb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        rb6 rb6Var = this.b;
        switch (b) {
            case 0:
                xqd xqdVar = rb6Var.E0;
                if (xqdVar != null) {
                    rb6Var.E0 = null;
                    rb6Var.removeView(xqdVar);
                    break;
                }
                break;
            case 1:
                if (rb6Var.i0 != null) {
                    rb6Var.k0.postRunnable(new ua6(rb6Var, b2), 200L);
                    break;
                }
                break;
            case 2:
                vd8 vd8Var = rb6Var.P0;
                if (vd8Var != null) {
                    vd8Var.invalidate();
                    break;
                }
                break;
            case 3:
                vd8 vd8Var2 = rb6Var.P0;
                if (vd8Var2 != null) {
                    vd8Var2.invalidate();
                    break;
                }
                break;
            case 4:
                rb6Var.f0();
                break;
            default:
                boolean z = rn8.e(rb6Var.u1).k;
                int i = 0;
                while (true) {
                    List list = o31.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        o31 o31Var = (o31) list.get(i);
                        int l = z ? o31Var.l() : o31Var.d();
                        String m = o31Var.m();
                        pf5 pf5Var = new pf5(rb6Var, o31Var, l, (byte) 4);
                        pb6 pb6Var = new pb6(rb6Var, rb6Var.getContext());
                        pb6Var.setIcon(l);
                        pb6Var.setText(m);
                        pb6Var.setSelected(false);
                        pb6Var.setOnClickListener(new t75(pf5Var, (byte) 21));
                        pb6Var.setOnLongClickListener(new yu(rb6Var, (byte) 6));
                        rb6Var.x1.a(pb6Var, tzg.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
