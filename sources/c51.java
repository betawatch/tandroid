// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c51 {
    public static volatile c51[] g = new c51[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public long b;
    public TL_account.connectedBots c;
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public c51(int i) {
        this.a = i;
    }

    public static c51 a(int i) {
        c51 c51Var;
        c51 c51Var2 = g[i];
        if (c51Var2 != null) {
            return c51Var2;
        }
        synchronized (h[i]) {
            c51Var = g[i];
            if (c51Var == null) {
                c51[] c51VarArr = g;
                c51 c51Var3 = new c51(i);
                c51VarArr[i] = c51Var3;
                c51Var = c51Var3;
            }
        }
        return c51Var;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(mkc mkcVar) {
        boolean z;
        if (mkcVar != null) {
            this.d.add(mkcVar);
        }
        if (this.e) {
            return;
        }
        if (System.currentTimeMillis() - this.b > 60000 || !(z = this.f)) {
            this.e = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getConnectedBots(), new nf(this, (byte) 8));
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
                yt7.f(this.a).k(yt7.d4, new Object[0]);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ((mkc) arrayList.get(i)).a(this.c);
                }
                i++;
            }
        }
    }
}
