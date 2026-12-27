// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r61 {
    public static volatile r61[] g = new r61[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public long b;
    public rfc c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public r61(int i) {
        this.a = i;
    }

    public static r61 a(int i) {
        r61 r61Var;
        r61 r61Var2 = g[i];
        if (r61Var2 != null) {
            return r61Var2;
        }
        synchronized (h[i]) {
            r61Var = g[i];
            if (r61Var == null) {
                r61[] r61VarArr = g;
                r61 r61Var3 = new r61(i);
                r61VarArr[i] = r61Var3;
                r61Var = r61Var3;
            }
        }
        return r61Var;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(ege egeVar) {
        boolean z;
        if (egeVar != null) {
            this.d.add(egeVar);
        }
        if (this.e) {
            return;
        }
        if (System.currentTimeMillis() - this.b > 60000 || !(z = this.f)) {
            this.e = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new sqc((byte) 3), new sg(this, (byte) 8));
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
                q28.f(this.a).k(q28.h4, new Object[0]);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ((ege) arrayList.get(i)).a(this.c);
                }
                i++;
            }
        }
    }
}
