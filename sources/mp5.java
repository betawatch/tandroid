// default package

import java.io.File;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class mp5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ mp5(iq5 iq5Var, String str, byte b) {
        this.a = b;
        this.b = iq5Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        iq5 iq5Var = this.b;
        switch (b) {
            case 0:
                wp5 wp5Var = (wp5) iq5Var.g.get(str);
                if (wp5Var != null) {
                    dq5 dq5Var = wp5Var.t;
                    if (dq5Var != null) {
                        dq5 dq5Var2 = new dq5(iq5Var, dq5Var.a, dq5Var.c);
                        wp5Var.t = dq5Var2;
                        iq5Var.n.add(dq5Var2);
                    }
                    iq5Var.Q(false);
                    break;
                }
                break;
            case 1:
                wp5 wp5Var2 = (wp5) iq5Var.g.get(str);
                if (wp5Var2 != null) {
                    vp5 vp5Var = wp5Var2.s;
                    if (vp5Var != null) {
                        vp5 vp5Var2 = new vp5(iq5Var, vp5Var.a);
                        wp5Var2.s = vp5Var2;
                        iq5Var.o.add(vp5Var2);
                    }
                    iq5Var.P(false);
                    break;
                }
                break;
            case 2:
                wp5 wp5Var3 = (wp5) iq5Var.g.get(str);
                if (wp5Var3 != null) {
                    wp5Var3.c(null, null);
                    break;
                }
                break;
            case 3:
                iq5Var.w.remove(str);
                break;
            default:
                String x = iq5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(vd4.A(4), str2);
                if (!file.exists()) {
                    jq5 g = jq5.g(str);
                    wp5 wp5Var4 = new wp5(iq5Var);
                    wp5Var4.m = 1;
                    wp5Var4.d = Utilities.a(str);
                    wp5Var4.f = null;
                    wp5Var4.i = g;
                    wp5Var4.g = x;
                    wp5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        wp5Var4.l = b2;
                    }
                    wp5Var4.e = str2;
                    iq5Var.g.put(str2, wp5Var4);
                    wp5Var4.q = new File(vd4.A(4), of4.p(Utilities.a(g.g), "_temp.jpg"));
                    wp5Var4.p = file;
                    vp5 vp5Var3 = new vp5(iq5Var, wp5Var4);
                    wp5Var4.s = vp5Var3;
                    iq5Var.o.add(vp5Var3);
                    iq5Var.P(false);
                    break;
                }
                break;
        }
    }
}
