// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_stories_getAlbums;
import org.telegram.tlgen.TLMethod_stories_reorderAlbums;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class nhb {
    public final int a;
    public final long b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public boolean i;
    public final /* synthetic */ yhb j;

    public nhb(int i, long j, yhb yhbVar) {
        this.j = yhbVar;
        this.a = i;
        this.b = j;
        this.c = j == znc.h(i).e();
        d();
    }

    public final boolean a() {
        return (this.c || this.j.h(this.b)) && this.f && this.h.size() < pk7.u1(this.a).n4.H.f();
    }

    public final shb b(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                return null;
            }
            shb shbVar = (shb) arrayList.get(i2);
            if (i == shbVar.a) {
                return shbVar;
            }
            i2++;
        }
    }

    public final int c(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.h;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (i == ((shb) arrayList.get(i2)).a) {
                return i2;
            }
            i2++;
        }
    }

    public final void d() {
        if (this.e || this.f) {
            return;
        }
        byte b = 1;
        this.e = true;
        boolean z = this.d;
        long j = this.b;
        int i = this.a;
        if (z) {
            TLMethod_stories_getAlbums tLMethod_stories_getAlbums = new TLMethod_stories_getAlbums();
            tLMethod_stories_getAlbums.peer = pk7.u1(i).l1(j);
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_getAlbums, new mca(this, (byte) 10));
        } else {
            en7 a0 = en7.a0(i);
            a0.a.b(new kx6((Object) a0, j, (Object) new i09(this, b), (byte) 15));
        }
    }

    public final void e(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            shb shbVar = (shb) obj;
            hashMap.put(Integer.valueOf(shbVar.a), shbVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.intValue();
            shb shbVar2 = (shb) hashMap.get(num);
            if (shbVar2 != null) {
                arrayList3.add(shbVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
    }

    public final void f() {
        TLMethod_stories_reorderAlbums tLMethod_stories_reorderAlbums = new TLMethod_stories_reorderAlbums();
        int i = this.a;
        tLMethod_stories_reorderAlbums.peer = pk7.u1(i).l1(this.b);
        tLMethod_stories_reorderAlbums.order = new ArrayList<>();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            tLMethod_stories_reorderAlbums.order.add(Integer.valueOf(((shb) obj).a));
        }
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_stories_reorderAlbums, null);
    }

    public final void g(boolean z) {
        int i = this.a;
        en7 a0 = en7.a0(i);
        wr3 wr3Var = a0.a;
        long j = this.b;
        wr3Var.b(new mm7(a0, j, this.h, (byte) 2));
        if (z) {
            xw7.f(i).k(xw7.p3, Long.valueOf(j), this);
        }
    }
}
