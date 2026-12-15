// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h51 {
    public static volatile h51[] g = new h51[4];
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

    public h51(int i) {
        this.a = i;
    }

    public static h51 a(int i) {
        h51 h51Var;
        h51 h51Var2 = g[i];
        if (h51Var2 != null) {
            return h51Var2;
        }
        synchronized (h[i]) {
            h51Var = g[i];
            if (h51Var == null) {
                h51[] h51VarArr = g;
                h51 h51Var3 = new h51(i);
                h51VarArr[i] = h51Var3;
                h51Var = h51Var3;
            }
        }
        return h51Var;
    }

    public final void b() {
        this.f = false;
        c(null);
    }

    public final void c(cnc cncVar) {
        boolean z;
        if (cncVar != null) {
            this.d.add(cncVar);
        }
        if (this.e) {
            return;
        }
        if (System.currentTimeMillis() - this.b > 60000 || !(z = this.f)) {
            this.e = true;
            ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getConnectedBots(), new tf(this, (byte) 8));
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
                uv7.f(this.a).k(uv7.d4, new Object[0]);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ((cnc) arrayList.get(i)).a(this.c);
                }
                i++;
            }
        }
    }
}
