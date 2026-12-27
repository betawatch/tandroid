// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class igb {
    public final int a;
    public final long b;
    public boolean c;
    public boolean d;
    public jgb g;
    public boolean j;
    public boolean k;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final HashMap h = new HashMap();
    public int i = -1;

    public igb(int i, long j) {
        this.a = i;
        this.b = j;
        i();
    }

    public final void a(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        jgb e = e(i);
        byte b = 1;
        int i2 = 0;
        long j = this.b;
        int i3 = this.a;
        if (e != null) {
            e.l.addAll(0, arrayList);
            e.n = arrayList.size() + e.n;
            e38.f(i3).k(e38.M3, Long.valueOf(j), e);
            o(i);
        }
        ffd ffdVar = new ffd();
        ffdVar.peer = kq7.w1(i3).n1(j);
        ffdVar.collection_id = i;
        ffdVar.flags |= 4;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
            m(savedStarGift, i, true);
            if (savedStarGift.msg_id > 0) {
                w4c w4cVar = new w4c();
                w4cVar.msg_id = savedStarGift.msg_id;
                ffdVar.add_stargift.add(w4cVar);
            } else if (savedStarGift.saved_id != 0) {
                u4c u4cVar = new u4c();
                u4cVar.peer = kq7.w1(i3).n1(j);
                u4cVar.saved_id = savedStarGift.saved_id;
                ffdVar.add_stargift.add(u4cVar);
            } else {
                mk4.l("can't convert gift to inputgift to add into the collection");
            }
        }
        ConnectionsManager.getInstance(i3).sendRequest(ffdVar, new ggb(this, b));
    }

    public final void b(qhe qheVar, String str) {
        if (this.k) {
            return;
        }
        this.k = true;
        TL_stars.TL_starGiftCollection tL_starGiftCollection = new TL_stars.TL_starGiftCollection();
        tL_starGiftCollection.collection_id = -1;
        tL_starGiftCollection.title = str;
        this.e.add(tL_starGiftCollection);
        j();
        int i = this.a;
        long j = this.b;
        jgb jgbVar = new jgb(i, j, false);
        jgbVar.c = true;
        jgbVar.d = -1;
        jgbVar.n = 0;
        jgbVar.j = true;
        this.h.put(-1, jgbVar);
        edd eddVar = new edd();
        eddVar.stargift = new ArrayList<>();
        eddVar.peer = kq7.w1(i).n1(j);
        eddVar.title = str;
        ConnectionsManager.getInstance(i).sendRequest(eddVar, new rw0((Object) this, (Object) tL_starGiftCollection, (Object) jgbVar, (Object) qheVar, (byte) 24));
    }

    public final TL_stars.TL_starGiftCollection c(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                return null;
            }
            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) arrayList.get(i2);
            if (i == tL_starGiftCollection.collection_id) {
                return tL_starGiftCollection;
            }
            i2++;
        }
    }

    public final ArrayList d() {
        return h() ? this.e : this.f;
    }

    public final jgb e(int i) {
        return (jgb) this.h.get(Integer.valueOf(i));
    }

    public final int f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (i == ((TL_stars.TL_starGiftCollection) arrayList.get(i2)).collection_id) {
                return i2;
            }
            i2++;
        }
    }

    public final void g() {
        if (this.i != -1) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.i, true);
            this.i = -1;
        }
        this.c = false;
        this.d = false;
        if (this.j) {
            i();
        }
    }

    public final boolean h() {
        long j = this.b;
        int i = this.a;
        return j >= 0 ? j == 0 || j == mfe.h(i).e() : yg2.w(5, kq7.w1(i).O0(Long.valueOf(-j)));
    }

    public final void i() {
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        ced cedVar = new ced();
        int i = this.a;
        cedVar.peer = kq7.w1(i).n1(this.b);
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        byte b = 0;
        long j = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            j = q57.s(j, ((TL_stars.TL_starGiftCollection) obj).hash);
        }
        cedVar.hash = j;
        this.i = ConnectionsManager.getInstance(i).sendRequest(cedVar, new ggb(this, b));
    }

    public final void j() {
        ArrayList arrayList = this.f;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) arrayList2.get(i);
            if (tL_starGiftCollection.gifts_count > 0) {
                arrayList.add(tL_starGiftCollection);
            }
            i++;
        }
    }

    public final void k(int i, TL_stars.SavedStarGift savedStarGift) {
        boolean z;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(savedStarGift);
        if (arrayList.isEmpty()) {
            return;
        }
        jgb e = e(i);
        boolean z3 = true;
        boolean z4 = false;
        if (e != null) {
            ArrayList arrayList2 = e.l;
            if (!arrayList2.isEmpty()) {
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        if (sgb.h(savedStarGift2, (TL_stars.SavedStarGift) arrayList.get(i3))) {
                            arrayList2.remove(i2);
                            e.n = Math.max(0, e.n - 1);
                            i2--;
                            break;
                        }
                        i3++;
                    }
                    i2++;
                }
            }
        }
        o(i);
        ffd ffdVar = new ffd();
        int i4 = this.a;
        kq7 w1 = kq7.w1(i4);
        long j = this.b;
        ffdVar.peer = w1.n1(j);
        ffdVar.collection_id = i;
        byte b = 2;
        ffdVar.flags |= 2;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            TL_stars.SavedStarGift savedStarGift3 = (TL_stars.SavedStarGift) obj;
            m(savedStarGift3, i, z4);
            if (savedStarGift3.msg_id > 0) {
                w4c w4cVar = new w4c();
                w4cVar.msg_id = savedStarGift3.msg_id;
                ffdVar.delete_stargift.add(w4cVar);
                z = z3;
                z2 = z4;
            } else if (savedStarGift3.saved_id != 0) {
                u4c u4cVar = new u4c();
                u4cVar.peer = kq7.w1(i4).n1(j);
                z = z3;
                z2 = z4;
                u4cVar.saved_id = savedStarGift3.saved_id;
                ffdVar.delete_stargift.add(u4cVar);
            } else {
                z = z3;
                z2 = z4;
                mk4.l("can't convert gift to inputgift to add into the collection");
            }
            z3 = z;
            z4 = z2;
        }
        ffdVar.delete_stargift.size();
        ConnectionsManager.getInstance(i4).sendRequest(ffdVar, new ggb(this, b));
        e38 f = e38.f(i4);
        Object[] objArr = new Object[2];
        objArr[z4 ? 1 : 0] = Long.valueOf(j);
        objArr[z3 ? 1 : 0] = e;
        f.k(e38.M3, objArr);
    }

    public final void l(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
            hashMap.put(Integer.valueOf(tL_starGiftCollection.collection_id), tL_starGiftCollection);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.getClass();
            TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) hashMap.get(num);
            if (tL_starGiftCollection2 != null) {
                arrayList3.add(tL_starGiftCollection2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
        j();
    }

    public final void m(TL_stars.SavedStarGift savedStarGift, int i, boolean z) {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((jgb) it.next()).s(savedStarGift, i, z);
        }
        jgb jgbVar = this.g;
        if (jgbVar != null) {
            jgbVar.s(savedStarGift, i, z);
        }
    }

    public final void n(TL_stars.SavedStarGift savedStarGift, boolean z) {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((jgb) it.next()).t(savedStarGift, z);
        }
        jgb jgbVar = this.g;
        if (jgbVar != null) {
            jgbVar.t(savedStarGift, z);
        }
    }

    public final void o(int i) {
        jgb e = e(i);
        TL_stars.TL_starGiftCollection c = c(i);
        if (e != null) {
            ArrayList arrayList = e.l;
            if (c != null) {
                TL_stars.SavedStarGift savedStarGift = arrayList.isEmpty() ? null : (TL_stars.SavedStarGift) arrayList.get(0);
                int i2 = c.flags;
                if (savedStarGift == null) {
                    c.flags = i2 & (-2);
                    c.icon = null;
                } else {
                    c.flags = i2 | 1;
                    c.icon = savedStarGift.gift.getDocument();
                }
                e38.f(this.a).k(e38.N3, Long.valueOf(this.b), this);
            }
        }
    }
}
