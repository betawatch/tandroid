// default package

import java.io.File;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class py5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ py5(lz5 lz5Var, String str, byte b) {
        this.a = b;
        this.b = lz5Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        lz5 lz5Var = this.b;
        switch (b) {
            case 0:
                zy5 zy5Var = (zy5) lz5Var.g.get(str);
                if (zy5Var != null) {
                    gz5 gz5Var = zy5Var.t;
                    if (gz5Var != null) {
                        gz5 gz5Var2 = new gz5(lz5Var, gz5Var.a, gz5Var.c);
                        zy5Var.t = gz5Var2;
                        lz5Var.n.add(gz5Var2);
                    }
                    lz5Var.R(false);
                    break;
                }
                break;
            case 1:
                zy5 zy5Var2 = (zy5) lz5Var.g.get(str);
                if (zy5Var2 != null) {
                    yy5 yy5Var = zy5Var2.s;
                    if (yy5Var != null) {
                        yy5 yy5Var2 = new yy5(lz5Var, yy5Var.a);
                        zy5Var2.s = yy5Var2;
                        lz5Var.o.add(yy5Var2);
                    }
                    lz5Var.Q(false);
                    break;
                }
                break;
            case 2:
                zy5 zy5Var3 = (zy5) lz5Var.g.get(str);
                if (zy5Var3 != null) {
                    zy5Var3.c(null, null);
                    break;
                }
                break;
            case 3:
                lz5Var.w.remove(str);
                break;
            default:
                String x = lz5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(gk4.B(4), str2);
                if (!file.exists()) {
                    mz5 g = mz5.g(str);
                    zy5 zy5Var4 = new zy5(lz5Var);
                    zy5Var4.m = 1;
                    zy5Var4.d = Utilities.a(str);
                    zy5Var4.f = null;
                    zy5Var4.i = g;
                    zy5Var4.g = x;
                    zy5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        zy5Var4.l = b2;
                    }
                    zy5Var4.e = str2;
                    lz5Var.g.put(str2, zy5Var4);
                    zy5Var4.q = new File(gk4.B(4), jl4.q(Utilities.a(g.g), "_temp.jpg"));
                    zy5Var4.p = file;
                    yy5 yy5Var3 = new yy5(lz5Var, zy5Var4);
                    zy5Var4.s = yy5Var3;
                    lz5Var.o.add(yy5Var3);
                    lz5Var.Q(false);
                    break;
                }
                break;
        }
    }
}
