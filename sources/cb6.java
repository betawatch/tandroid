// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zb6 b;

    public /* synthetic */ cb6(zb6 zb6Var, byte b) {
        this.a = b;
        this.b = zb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        zb6 zb6Var = this.b;
        switch (b) {
            case 0:
                t7c t7cVar = zb6Var.E0;
                if (t7cVar != null) {
                    zb6Var.E0 = null;
                    zb6Var.removeView(t7cVar);
                    break;
                }
                break;
            case 1:
                if (zb6Var.i0 != null) {
                    zb6Var.k0.postRunnable(new cb6(zb6Var, b2), 200L);
                    break;
                }
                break;
            case 2:
                ae8 ae8Var = zb6Var.P0;
                if (ae8Var != null) {
                    ae8Var.invalidate();
                    break;
                }
                break;
            case 3:
                ae8 ae8Var2 = zb6Var.P0;
                if (ae8Var2 != null) {
                    ae8Var2.invalidate();
                    break;
                }
                break;
            case 4:
                zb6Var.e0();
                break;
            default:
                boolean z = vn8.e(zb6Var.u1).k;
                int i = 0;
                while (true) {
                    List list = u31.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        u31 u31Var = (u31) list.get(i);
                        int l = z ? u31Var.l() : u31Var.d();
                        String m = u31Var.m();
                        xf5 xf5Var = new xf5(zb6Var, u31Var, l, (byte) 4);
                        xb6 xb6Var = new xb6(zb6Var, zb6Var.getContext());
                        xb6Var.setIcon(l);
                        xb6Var.setText(m);
                        xb6Var.setSelected(false);
                        xb6Var.setOnClickListener(new e95(xf5Var, (byte) 20));
                        xb6Var.setOnLongClickListener(new av(zb6Var, (byte) 6));
                        zb6Var.x1.a(xb6Var, mgf.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
