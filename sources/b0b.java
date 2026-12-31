// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class b0b {
    public final int a;
    public final long b;
    public boolean c;
    public boolean d;
    public c0b g;
    public boolean j;
    public boolean k;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final HashMap h = new HashMap();
    public int i = -1;

    public b0b(int i, long j) {
        this.a = i;
        this.b = j;
        i();
    }

    public final void a(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        c0b e = e(i);
        byte b = 1;
        int i2 = 0;
        long j = this.b;
        int i3 = this.a;
        if (e != null) {
            e.l.addAll(0, arrayList);
            e.n = arrayList.size() + e.n;
            ws7.f(i3).k(ws7.M3, Long.valueOf(j), e);
            o(i);
        }
        bje bjeVar = new bje();
        bjeVar.peer = gg7.w1(i3).n1(j);
        bjeVar.collection_id = i;
        bjeVar.flags |= 4;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            etc etcVar = (etc) obj;
            m(etcVar, i, true);
            if (etcVar.msg_id > 0) {
                b6c b6cVar = new b6c();
                b6cVar.msg_id = etcVar.msg_id;
                bjeVar.add_stargift.add(b6cVar);
            } else if (etcVar.saved_id != 0) {
                z5c z5cVar = new z5c();
                z5cVar.peer = gg7.w1(i3).n1(j);
                z5cVar.saved_id = etcVar.saved_id;
                bjeVar.add_stargift.add(z5cVar);
            } else {
                qe4.l("can't convert gift to inputgift to add into the collection");
            }
        }
        ConnectionsManager.getInstance(i3).sendRequest(bjeVar, new zza(this, b));
    }

    public final void b(yjf yjfVar, String str) {
        if (this.k) {
            return;
        }
        this.k = true;
        kxc kxcVar = new kxc();
        kxcVar.collection_id = -1;
        kxcVar.title = str;
        this.e.add(kxcVar);
        j();
        int i = this.a;
        long j = this.b;
        c0b c0bVar = new c0b(i, j, false);
        c0bVar.c = true;
        c0bVar.d = -1;
        c0bVar.n = 0;
        c0bVar.j = true;
        this.h.put(-1, c0bVar);
        ahe aheVar = new ahe();
        aheVar.stargift = new ArrayList<>();
        aheVar.peer = gg7.w1(i).n1(j);
        aheVar.title = str;
        ConnectionsManager.getInstance(i).sendRequest(aheVar, new gv0((Object) this, (Object) kxcVar, (Object) c0bVar, (Object) yjfVar, (byte) 24));
    }

    public final kxc c(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                return null;
            }
            kxc kxcVar = (kxc) arrayList.get(i2);
            if (i == kxcVar.collection_id) {
                return kxcVar;
            }
            i2++;
        }
    }

    public final ArrayList d() {
        return h() ? this.e : this.f;
    }

    public final c0b e(int i) {
        return (c0b) this.h.get(Integer.valueOf(i));
    }

    public final int f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (i == ((kxc) arrayList.get(i2)).collection_id) {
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
        return j >= 0 ? j == 0 || j == zhf.h(i).e() : gd2.w(5, gg7.w1(i).O0(Long.valueOf(-j)));
    }

    public final void i() {
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        yhe yheVar = new yhe();
        int i = this.a;
        yheVar.peer = gg7.w1(i).n1(this.b);
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        byte b = 0;
        long j = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            j = cw6.s(j, ((kxc) obj).hash);
        }
        yheVar.hash = j;
        this.i = ConnectionsManager.getInstance(i).sendRequest(yheVar, new zza(this, b));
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
            kxc kxcVar = (kxc) arrayList2.get(i);
            if (kxcVar.gifts_count > 0) {
                arrayList.add(kxcVar);
            }
            i++;
        }
    }

    public final void k(int i, etc etcVar) {
        boolean z;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(etcVar);
        if (arrayList.isEmpty()) {
            return;
        }
        c0b e = e(i);
        boolean z3 = true;
        boolean z4 = false;
        if (e != null) {
            ArrayList arrayList2 = e.l;
            if (!arrayList2.isEmpty()) {
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    etc etcVar2 = (etc) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        if (l0b.h(etcVar2, (etc) arrayList.get(i3))) {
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
        bje bjeVar = new bje();
        int i4 = this.a;
        gg7 w1 = gg7.w1(i4);
        long j = this.b;
        bjeVar.peer = w1.n1(j);
        bjeVar.collection_id = i;
        byte b = 2;
        bjeVar.flags |= 2;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            etc etcVar3 = (etc) obj;
            m(etcVar3, i, z4);
            if (etcVar3.msg_id > 0) {
                b6c b6cVar = new b6c();
                b6cVar.msg_id = etcVar3.msg_id;
                bjeVar.delete_stargift.add(b6cVar);
                z = z3;
                z2 = z4;
            } else if (etcVar3.saved_id != 0) {
                z5c z5cVar = new z5c();
                z5cVar.peer = gg7.w1(i4).n1(j);
                z = z3;
                z2 = z4;
                z5cVar.saved_id = etcVar3.saved_id;
                bjeVar.delete_stargift.add(z5cVar);
            } else {
                z = z3;
                z2 = z4;
                qe4.l("can't convert gift to inputgift to add into the collection");
            }
            z3 = z;
            z4 = z2;
        }
        bjeVar.delete_stargift.size();
        ConnectionsManager.getInstance(i4).sendRequest(bjeVar, new zza(this, b));
        ws7 f = ws7.f(i4);
        Object[] objArr = new Object[2];
        objArr[z4 ? 1 : 0] = Long.valueOf(j);
        objArr[z3 ? 1 : 0] = e;
        f.k(ws7.M3, objArr);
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
            kxc kxcVar = (kxc) obj;
            hashMap.put(Integer.valueOf(kxcVar.collection_id), kxcVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.getClass();
            kxc kxcVar2 = (kxc) hashMap.get(num);
            if (kxcVar2 != null) {
                arrayList3.add(kxcVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
        j();
    }

    public final void m(etc etcVar, int i, boolean z) {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((c0b) it.next()).s(etcVar, i, z);
        }
        c0b c0bVar = this.g;
        if (c0bVar != null) {
            c0bVar.s(etcVar, i, z);
        }
    }

    public final void n(etc etcVar, boolean z) {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((c0b) it.next()).t(etcVar, z);
        }
        c0b c0bVar = this.g;
        if (c0bVar != null) {
            c0bVar.t(etcVar, z);
        }
    }

    public final void o(int i) {
        c0b e = e(i);
        kxc c = c(i);
        if (e != null) {
            ArrayList arrayList = e.l;
            if (c != null) {
                etc etcVar = arrayList.isEmpty() ? null : (etc) arrayList.get(0);
                int i2 = c.flags;
                if (etcVar == null) {
                    c.flags = i2 & (-2);
                    c.icon = null;
                } else {
                    c.flags = i2 | 1;
                    c.icon = roe.b(etcVar.gift);
                }
                ws7.f(this.a).k(ws7.N3, Long.valueOf(this.b), this);
            }
        }
    }
}
