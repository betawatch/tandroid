// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yz5 b;

    public /* synthetic */ cz5(yz5 yz5Var, byte b) {
        this.a = b;
        this.b = yz5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yz5 yz5Var = this.b;
        switch (b) {
            case 0:
                xpb xpbVar = yz5Var.K0;
                if (xpbVar != null) {
                    yz5Var.K0 = null;
                    yz5Var.removeView(xpbVar);
                    break;
                }
                break;
            case 1:
                if (yz5Var.o0 != null) {
                    yz5Var.q0.postRunnable(new cz5(yz5Var, (byte) 4), 200L);
                    break;
                }
                break;
            case 2:
                dz7 dz7Var = yz5Var.V0;
                if (dz7Var != null) {
                    dz7Var.invalidate();
                    break;
                }
                break;
            case 3:
                dz7 dz7Var2 = yz5Var.V0;
                if (dz7Var2 != null) {
                    dz7Var2.invalidate();
                    break;
                }
                break;
            case 4:
                yz5Var.k0();
                break;
            default:
                boolean z = y88.e(yz5Var.z1).k;
                int i = 0;
                while (true) {
                    List list = v01.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        v01 v01Var = (v01) list.get(i);
                        int l = z ? v01Var.l() : v01Var.d();
                        String m = v01Var.m();
                        i75 i75Var = new i75(yz5Var, v01Var, l, (byte) 3);
                        wz5 wz5Var = new wz5(yz5Var, yz5Var.getContext());
                        wz5Var.setIcon(l);
                        wz5Var.setText(m);
                        wz5Var.setSelected(false);
                        wz5Var.setOnClickListener(new qb5(i75Var, (byte) 15));
                        wz5Var.setOnLongClickListener(new ys(yz5Var, (byte) 5));
                        yz5Var.C1.a(wz5Var, que.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
