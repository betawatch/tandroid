// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p51 {
    public static volatile p51[] g = new p51[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public long b;
    public e3d c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public p51(int i) {
        this.a = i;
    }

    public static p51 a(int i) {
        p51 p51Var;
        p51 p51Var2 = g[i];
        if (p51Var2 != null) {
            return p51Var2;
        }
        synchronized (h[i]) {
            p51Var = g[i];
            if (p51Var == null) {
                p51[] p51VarArr = g;
                p51 p51Var3 = new p51(i);
                p51VarArr[i] = p51Var3;
                p51Var = p51Var3;
            }
        }
        return p51Var;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(d8f d8fVar) {
        boolean z;
        if (d8fVar != null) {
            this.d.add(d8fVar);
        }
        if (this.e) {
            return;
        }
        if (System.currentTimeMillis() - this.b > 60000 || !(z = this.f)) {
            this.e = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new hkd((byte) 5), new fg(this, (byte) 8));
        } else if (z) {
            d();
        }
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                arrayList.clear();
                yv7.f(this.a).k(yv7.h4, new Object[0]);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ((d8f) arrayList.get(i)).a(this.c);
                }
                i++;
            }
        }
    }
}
