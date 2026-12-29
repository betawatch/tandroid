// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q51 {
    public static volatile q51[] g = new q51[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public long b;
    public y5d c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public q51(int i) {
        this.a = i;
    }

    public static q51 a(int i) {
        q51 q51Var;
        q51 q51Var2 = g[i];
        if (q51Var2 != null) {
            return q51Var2;
        }
        synchronized (h[i]) {
            q51Var = g[i];
            if (q51Var == null) {
                q51[] q51VarArr = g;
                q51 q51Var3 = new q51(i);
                q51VarArr[i] = q51Var3;
                q51Var = q51Var3;
            }
        }
        return q51Var;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(ubf ubfVar) {
        boolean z;
        if (ubfVar != null) {
            this.d.add(ubfVar);
        }
        if (this.e) {
            return;
        }
        if (System.currentTimeMillis() - this.b > 60000 || !(z = this.f)) {
            this.e = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new cnd((byte) 5), new fg(this, (byte) 8));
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
                ex7.f(this.a).k(ex7.h4, new Object[0]);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ((ubf) arrayList.get(i)).a(this.c);
                }
                i++;
            }
        }
    }
}
