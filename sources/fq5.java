// default package

import java.io.File;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class fq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ br5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ fq5(br5 br5Var, String str, byte b) {
        this.a = b;
        this.b = br5Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        br5 br5Var = this.b;
        switch (b) {
            case 0:
                pq5 pq5Var = (pq5) br5Var.g.get(str);
                if (pq5Var != null) {
                    wq5 wq5Var = pq5Var.t;
                    if (wq5Var != null) {
                        wq5 wq5Var2 = new wq5(br5Var, wq5Var.a, wq5Var.c);
                        pq5Var.t = wq5Var2;
                        br5Var.n.add(wq5Var2);
                    }
                    br5Var.R(false);
                    break;
                }
                break;
            case 1:
                pq5 pq5Var2 = (pq5) br5Var.g.get(str);
                if (pq5Var2 != null) {
                    oq5 oq5Var = pq5Var2.s;
                    if (oq5Var != null) {
                        oq5 oq5Var2 = new oq5(br5Var, oq5Var.a);
                        pq5Var2.s = oq5Var2;
                        br5Var.o.add(oq5Var2);
                    }
                    br5Var.Q(false);
                    break;
                }
                break;
            case 2:
                pq5 pq5Var3 = (pq5) br5Var.g.get(str);
                if (pq5Var3 != null) {
                    pq5Var3.c(null, null);
                    break;
                }
                break;
            case 3:
                br5Var.w.remove(str);
                break;
            default:
                String x = br5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(pe4.A(4), str2);
                if (!file.exists()) {
                    cr5 g = cr5.g(str);
                    pq5 pq5Var4 = new pq5(br5Var);
                    pq5Var4.m = 1;
                    pq5Var4.d = Utilities.a(str);
                    pq5Var4.f = null;
                    pq5Var4.i = g;
                    pq5Var4.g = x;
                    pq5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        pq5Var4.l = b2;
                    }
                    pq5Var4.e = str2;
                    br5Var.g.put(str2, pq5Var4);
                    pq5Var4.q = new File(pe4.A(4), ig4.o(Utilities.a(g.g), "_temp.jpg"));
                    pq5Var4.p = file;
                    oq5 oq5Var3 = new oq5(br5Var, pq5Var4);
                    pq5Var4.s = oq5Var3;
                    br5Var.o.add(oq5Var3);
                    br5Var.Q(false);
                    break;
                }
                break;
        }
    }
}
