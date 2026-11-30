// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az7 b;

    public /* synthetic */ dy7(az7 az7Var, byte b) {
        this.a = b;
        this.b = az7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                dz7 dz7Var = az7Var.N0;
                if (dz7Var != null) {
                    dz7Var.invalidate();
                    break;
                }
                break;
            case 1:
                new an8((e) new qu0(az7Var, (byte) 8), 14, true).show();
                break;
            case 2:
                dz7 dz7Var2 = az7Var.N0;
                if (dz7Var2 != null) {
                    dz7Var2.invalidate();
                    break;
                }
                break;
            case 3:
                az7Var.y0(false);
                break;
            default:
                boolean z = y88.e(az7Var.p1).k;
                int i = 0;
                while (true) {
                    List list = v01.c;
                    if (i >= list.size()) {
                        break;
                    } else {
                        v01 v01Var = (v01) list.get(i);
                        int l = z ? v01Var.l() : v01Var.d();
                        String m = v01Var.m();
                        i75 i75Var = new i75(az7Var, v01Var, l, (byte) 20);
                        yy7 yy7Var = new yy7(az7Var, az7Var.getContext());
                        yy7Var.setIcon(l);
                        yy7Var.setText(m);
                        yy7Var.setSelected(false);
                        yy7Var.setOnClickListener(new ls7(i75Var, (byte) 2));
                        yy7Var.setOnLongClickListener(new ys(az7Var, (byte) 6));
                        az7Var.s1.a(yy7Var, que.o(-1, 48));
                        i++;
                    }
                }
        }
    }
}
