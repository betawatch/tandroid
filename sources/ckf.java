// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public class ckf {
    public static long g;
    public final xfb a;
    public final int b;
    public final long c;
    public int d;
    public boolean e;
    public final zff f = new zff(this, (byte) 5);

    public ckf(int i, long j, xfb xfbVar) {
        this.b = i;
        this.a = xfbVar;
        this.c = j;
    }

    public void a(ArrayList arrayList) {
        flc x = this.a.x(this.c);
        if (x == null || x.stories == null) {
            return;
        }
        int i = 0;
        while (i < x.stories.size()) {
            i = zt6.g(x.stories.get(i).id, i, 1, arrayList);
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
                zff zffVar = this.f;
                nm.r(zffVar);
                nm.i3(zffVar, currentTimeMillis);
                return;
            }
            if (this.d == 0) {
                lde ldeVar = new lde();
                ldeVar.id = new ArrayList<>();
                a(ldeVar.id);
                if (!ldeVar.id.isEmpty()) {
                    int i = this.b;
                    ldeVar.peer = mk7.w1(i).n1(this.c);
                    this.d = ConnectionsManager.getInstance(i).sendRequest(ldeVar, new sua(this, ldeVar, (byte) 28));
                    return;
                }
            }
            this.d = 0;
            this.e = false;
        }
    }

    public boolean d(ArrayList arrayList, qkd qkdVar) {
        byte b = 0;
        if (qkdVar != null && qkdVar.views != null) {
            long j = this.c;
            xfb xfbVar = this.a;
            flc x = xfbVar.x(j);
            if (x != null && !x.stories.isEmpty()) {
                for (int i = 0; i < qkdVar.views.size(); i++) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == ((Integer) arrayList.get(i)).intValue()) {
                            x.stories.get(i2).views = qkdVar.views.get(i);
                        }
                    }
                }
                igb igbVar = xfbVar.k;
                igbVar.b.a.b(new hgb(igbVar, x, b));
                return true;
            }
        }
        return false;
    }
}
