// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public class fgf {
    public static long g;
    public final deb a;
    public final int b;
    public final long c;
    public int d;
    public boolean e;
    public final dwe f = new dwe(this, (byte) 27);

    public fgf(int i, long j, deb debVar) {
        this.b = i;
        this.a = debVar;
        this.c = j;
    }

    public void a(ArrayList arrayList) {
        nic x = this.a.x(this.c);
        if (x == null || x.stories == null) {
            return;
        }
        int i = 0;
        while (i < x.stories.size()) {
            i = ss6.g(x.stories.get(i).id, i, 1, arrayList);
        }
    }

    public final void b(boolean z) {
        if (this.e == z) {
            return;
        }
        if (z) {
            this.e = true;
            c();
        } else {
            this.e = false;
            nm.r(this.f);
            ConnectionsManager.getInstance(this.b).cancelRequest(this.d, false);
            this.d = 0;
        }
    }

    public final void c() {
        if (this.e) {
            long currentTimeMillis = 10000 - (System.currentTimeMillis() - g);
            if (currentTimeMillis > 0) {
                dwe dweVar = this.f;
                nm.r(dweVar);
                nm.i3(dweVar, currentTimeMillis);
                return;
            }
            if (this.d == 0) {
                oae oaeVar = new oae();
                oaeVar.id = new ArrayList<>();
                a(oaeVar.id);
                if (!oaeVar.id.isEmpty()) {
                    int i = this.b;
                    oaeVar.peer = gj7.w1(i).n1(this.c);
                    this.d = ConnectionsManager.getInstance(i).sendRequest(oaeVar, new ata(this, oaeVar, (byte) 27));
                    return;
                }
            }
            this.d = 0;
            this.e = false;
        }
    }

    public boolean d(ArrayList arrayList, whd whdVar) {
        byte b = 0;
        if (whdVar != null && whdVar.views != null) {
            long j = this.c;
            deb debVar = this.a;
            nic x = debVar.x(j);
            if (x != null && !x.stories.isEmpty()) {
                for (int i = 0; i < whdVar.views.size(); i++) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == ((Integer) arrayList.get(i)).intValue()) {
                            x.stories.get(i2).views = whdVar.views.get(i);
                        }
                    }
                }
                peb pebVar = debVar.k;
                pebVar.b.a.b(new neb(pebVar, x, b));
                return true;
            }
        }
        return false;
    }
}
