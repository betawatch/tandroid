// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e5b {
    public final int a;
    public final long b;
    public boolean c;
    public boolean d;
    public f5b g;
    public boolean j;
    public boolean k;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final HashMap h = new HashMap();
    public int i = -1;

    public e5b(int i, long j) {
        this.a = i;
        this.b = j;
        i();
    }

    public final void a(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        f5b e = e(i);
        byte b = 1;
        int i2 = 0;
        long j = this.b;
        int i3 = this.a;
        if (e != null) {
            e.l.addAll(0, arrayList);
            e.n = arrayList.size() + e.n;
            yv7.f(i3).k(yv7.M3, Long.valueOf(j), e);
            o(i);
        }
        d7e d7eVar = new d7e();
        d7eVar.peer = gj7.w1(i3).n1(j);
        d7eVar.collection_id = i;
        d7eVar.flags |= 4;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dmc dmcVar = (dmc) obj;
            m(dmcVar, i, true);
            if (dmcVar.msg_id > 0) {
                i7c i7cVar = new i7c();
                i7cVar.msg_id = dmcVar.msg_id;
                d7eVar.add_stargift.add(i7cVar);
            } else if (dmcVar.saved_id != 0) {
                g7c g7cVar = new g7c();
                g7cVar.peer = gj7.w1(i3).n1(j);
                g7cVar.saved_id = dmcVar.saved_id;
                d7eVar.add_stargift.add(g7cVar);
            } else {
                tg4.l("can't convert gift to inputgift to add into the collection");
            }
        }
        ConnectionsManager.getInstance(i3).sendRequest(d7eVar, new c5b(this, b));
    }

    public final void b(d8f d8fVar, String str) {
        if (this.k) {
            return;
        }
        this.k = true;
        iqc iqcVar = new iqc();
        iqcVar.collection_id = -1;
        iqcVar.title = str;
        this.e.add(iqcVar);
        j();
        int i = this.a;
        long j = this.b;
        f5b f5bVar = new f5b(i, j, false);
        f5bVar.c = true;
        f5bVar.d = -1;
        f5bVar.n = 0;
        f5bVar.j = true;
        this.h.put(-1, f5bVar);
        c5e c5eVar = new c5e();
        c5eVar.stargift = new ArrayList<>();
        c5eVar.peer = gj7.w1(i).n1(j);
        c5eVar.title = str;
        ConnectionsManager.getInstance(i).sendRequest(c5eVar, new rv0((Object) this, (Object) iqcVar, (Object) f5bVar, (Object) d8fVar, (byte) 24));
    }

    public final iqc c(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                return null;
            }
            iqc iqcVar = (iqc) arrayList.get(i2);
            if (i == iqcVar.collection_id) {
                return iqcVar;
            }
            i2++;
        }
    }

    public final ArrayList d() {
        return h() ? this.e : this.f;
    }

    public final f5b e(int i) {
        return (f5b) this.h.get(Integer.valueOf(i));
    }

    public final int f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (i == ((iqc) arrayList.get(i2)).collection_id) {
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
        return j >= 0 ? j == 0 || j == b6f.h(i).e() : pe2.w(5, gj7.w1(i).O0(Long.valueOf(-j)));
    }

    public final void i() {
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        a6e a6eVar = new a6e();
        int i = this.a;
        a6eVar.peer = gj7.w1(i).n1(this.b);
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        byte b = 0;
        long j = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            j = sy6.s(j, ((iqc) obj).hash);
        }
        a6eVar.hash = j;
        this.i = ConnectionsManager.getInstance(i).sendRequest(a6eVar, new c5b(this, b));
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
            iqc iqcVar = (iqc) arrayList2.get(i);
            if (iqcVar.gifts_count > 0) {
                arrayList.add(iqcVar);
            }
            i++;
        }
    }

    public final void k(int i, dmc dmcVar) {
        boolean z;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(dmcVar);
        if (arrayList.isEmpty()) {
            return;
        }
        f5b e = e(i);
        boolean z3 = true;
        boolean z4 = false;
        if (e != null) {
            ArrayList arrayList2 = e.l;
            if (!arrayList2.isEmpty()) {
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    dmc dmcVar2 = (dmc) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        if (o5b.h(dmcVar2, (dmc) arrayList.get(i3))) {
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
        d7e d7eVar = new d7e();
        int i4 = this.a;
        gj7 w1 = gj7.w1(i4);
        long j = this.b;
        d7eVar.peer = w1.n1(j);
        d7eVar.collection_id = i;
        byte b = 2;
        d7eVar.flags |= 2;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            dmc dmcVar3 = (dmc) obj;
            m(dmcVar3, i, z4);
            if (dmcVar3.msg_id > 0) {
                i7c i7cVar = new i7c();
                i7cVar.msg_id = dmcVar3.msg_id;
                d7eVar.delete_stargift.add(i7cVar);
                z = z3;
                z2 = z4;
            } else if (dmcVar3.saved_id != 0) {
                g7c g7cVar = new g7c();
                g7cVar.peer = gj7.w1(i4).n1(j);
                z = z3;
                z2 = z4;
                g7cVar.saved_id = dmcVar3.saved_id;
                d7eVar.delete_stargift.add(g7cVar);
            } else {
                z = z3;
                z2 = z4;
                tg4.l("can't convert gift to inputgift to add into the collection");
            }
            z3 = z;
            z4 = z2;
        }
        d7eVar.delete_stargift.size();
        ConnectionsManager.getInstance(i4).sendRequest(d7eVar, new c5b(this, b));
        yv7 f = yv7.f(i4);
        Object[] objArr = new Object[2];
        objArr[z4 ? 1 : 0] = Long.valueOf(j);
        objArr[z3 ? 1 : 0] = e;
        f.k(yv7.M3, objArr);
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
            iqc iqcVar = (iqc) obj;
            hashMap.put(Integer.valueOf(iqcVar.collection_id), iqcVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.getClass();
            iqc iqcVar2 = (iqc) hashMap.get(num);
            if (iqcVar2 != null) {
                arrayList3.add(iqcVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
        j();
    }

    public final void m(dmc dmcVar, int i, boolean z) {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((f5b) it.next()).s(dmcVar, i, z);
        }
        f5b f5bVar = this.g;
        if (f5bVar != null) {
            f5bVar.s(dmcVar, i, z);
        }
    }

    public final void n(dmc dmcVar, boolean z) {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((f5b) it.next()).t(dmcVar, z);
        }
        f5b f5bVar = this.g;
        if (f5bVar != null) {
            f5bVar.t(dmcVar, z);
        }
    }

    public final void o(int i) {
        f5b e = e(i);
        iqc c = c(i);
        if (e != null) {
            ArrayList arrayList = e.l;
            if (c != null) {
                dmc dmcVar = arrayList.isEmpty() ? null : (dmc) arrayList.get(0);
                int i2 = c.flags;
                if (dmcVar == null) {
                    c.flags = i2 & (-2);
                    c.icon = null;
                } else {
                    c.flags = i2 | 1;
                    c.icon = dmcVar.gift.getDocument();
                }
                yv7.f(this.a).k(yv7.N3, Long.valueOf(this.b), this);
            }
        }
    }
}
