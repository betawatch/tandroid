// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public class coe {
    public static long g;
    public final nob a;
    public final int b;
    public final long c;
    public int d;
    public boolean e;
    public final u6e f = new u6e(this, (byte) 24);

    public coe(int i, long j, nob nobVar) {
        this.b = i;
        this.a = nobVar;
        this.c = j;
    }

    public void a(ArrayList arrayList) {
        TL_stories.PeerStories x = this.a.x(this.c);
        if (x == null || x.stories == null) {
            return;
        }
        int i = 0;
        while (i < x.stories.size()) {
            i = cz6.f(x.stories.get(i).id, i, 1, arrayList);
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
            an.r(this.f);
            ConnectionsManager.getInstance(this.b).cancelRequest(this.d, false);
            this.d = 0;
        }
    }

    public final void c() {
        if (this.e) {
            long currentTimeMillis = 10000 - (System.currentTimeMillis() - g);
            if (currentTimeMillis > 0) {
                u6e u6eVar = this.f;
                an.r(u6eVar);
                an.i3(u6eVar, currentTimeMillis);
                return;
            }
            if (this.d == 0) {
                hhd hhdVar = new hhd();
                hhdVar.id = new ArrayList<>();
                a(hhdVar.id);
                if (!hhdVar.id.isEmpty()) {
                    int i = this.b;
                    hhdVar.peer = wp7.w1(i).n1(this.c);
                    this.d = ConnectionsManager.getInstance(i).sendRequest(hhdVar, new z2b(this, hhdVar, (byte) 27));
                    return;
                }
            }
            this.d = 0;
            this.e = false;
        }
    }

    public boolean d(ArrayList arrayList, toc tocVar) {
        byte b = 0;
        if (tocVar != null && tocVar.views != null) {
            long j = this.c;
            nob nobVar = this.a;
            TL_stories.PeerStories x = nobVar.x(j);
            if (x != null && !x.stories.isEmpty()) {
                for (int i = 0; i < tocVar.views.size(); i++) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == ((Integer) arrayList.get(i)).intValue()) {
                            x.stories.get(i2).views = tocVar.views.get(i);
                        }
                    }
                }
                zob zobVar = nobVar.k;
                zobVar.b.a.b(new xob(zobVar, x, b));
                return true;
            }
        }
        return false;
    }
}
