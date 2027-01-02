// default package

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dva {
    public final int a;
    public final long b;
    public boolean c;
    public boolean d;
    public eva g;
    public boolean j;
    public boolean k;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final HashMap h = new HashMap();
    public int i = -1;

    public dva(int i, long j) {
        this.a = i;
        this.b = j;
        i();
    }

    public final void a(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        eva e = e(i);
        byte b = 1;
        int i2 = 0;
        long j = this.b;
        int i3 = this.a;
        if (e != null) {
            e.l.addAll(0, arrayList);
            e.n = arrayList.size() + e.n;
            jq7.f(i3).k(jq7.M3, Long.valueOf(j), e);
            o(i);
        }
        jje jjeVar = new jje();
        jjeVar.peer = rd7.w1(i3).n1(j);
        jjeVar.collection_id = i;
        jjeVar.flags |= 4;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            btc btcVar = (btc) obj;
            m(btcVar, i, true);
            if (btcVar.msg_id > 0) {
                l4c l4cVar = new l4c();
                l4cVar.msg_id = btcVar.msg_id;
                jjeVar.add_stargift.add(l4cVar);
            } else if (btcVar.saved_id != 0) {
                j4c j4cVar = new j4c();
                j4cVar.peer = rd7.w1(i3).n1(j);
                j4cVar.saved_id = btcVar.saved_id;
                jjeVar.add_stargift.add(j4cVar);
            } else {
                xc4.l("can't convert gift to inputgift to add into the collection");
            }
        }
        ConnectionsManager.getInstance(i3).sendRequest(jjeVar, new bva(this, b));
    }

    public final void b(xjf xjfVar, String str) {
        if (this.k) {
            return;
        }
        this.k = true;
        hxc hxcVar = new hxc();
        hxcVar.collection_id = -1;
        hxcVar.title = str;
        this.e.add(hxcVar);
        j();
        int i = this.a;
        long j = this.b;
        eva evaVar = new eva(i, j, false);
        evaVar.c = true;
        evaVar.d = -1;
        evaVar.n = 0;
        evaVar.j = true;
        this.h.put(-1, evaVar);
        ihe iheVar = new ihe();
        iheVar.stargift = new ArrayList<>();
        iheVar.peer = rd7.w1(i).n1(j);
        iheVar.title = str;
        ConnectionsManager.getInstance(i).sendRequest(iheVar, new cv0((Object) this, (Object) hxcVar, (Object) evaVar, (Object) xjfVar, (byte) 23));
    }

    public final hxc c(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                return null;
            }
            hxc hxcVar = (hxc) arrayList.get(i2);
            if (i == hxcVar.collection_id) {
                return hxcVar;
            }
            i2++;
        }
    }

    public final ArrayList d() {
        return h() ? this.e : this.f;
    }

    public final eva e(int i) {
        return (eva) this.h.get(Integer.valueOf(i));
    }

    public final int f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            if (i == ((hxc) arrayList.get(i2)).collection_id) {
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
        return j >= 0 ? j == 0 || j == yhf.h(i).e() : lc2.w(5, rd7.w1(i).O0(Long.valueOf(-j)));
    }

    public final void i() {
        if (this.c || this.d) {
            return;
        }
        this.c = true;
        gie gieVar = new gie();
        int i = this.a;
        gieVar.peer = rd7.w1(i).n1(this.b);
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        byte b = 0;
        long j = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            j = ut6.s(j, ((hxc) obj).hash);
        }
        gieVar.hash = j;
        this.i = ConnectionsManager.getInstance(i).sendRequest(gieVar, new bva(this, b));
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
            hxc hxcVar = (hxc) arrayList2.get(i);
            if (hxcVar.gifts_count > 0) {
                arrayList.add(hxcVar);
            }
            i++;
        }
    }

    public final void k(int i, btc btcVar) {
        boolean z;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(btcVar);
        if (arrayList.isEmpty()) {
            return;
        }
        eva e = e(i);
        boolean z3 = true;
        boolean z4 = false;
        if (e != null) {
            ArrayList arrayList2 = e.l;
            if (!arrayList2.isEmpty()) {
                int i2 = 0;
                while (i2 < arrayList2.size()) {
                    btc btcVar2 = (btc) arrayList2.get(i2);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        if (nva.h(btcVar2, (btc) arrayList.get(i3))) {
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
        jje jjeVar = new jje();
        int i4 = this.a;
        rd7 w1 = rd7.w1(i4);
        long j = this.b;
        jjeVar.peer = w1.n1(j);
        jjeVar.collection_id = i;
        byte b = 2;
        jjeVar.flags |= 2;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            btc btcVar3 = (btc) obj;
            m(btcVar3, i, z4);
            if (btcVar3.msg_id > 0) {
                l4c l4cVar = new l4c();
                l4cVar.msg_id = btcVar3.msg_id;
                jjeVar.delete_stargift.add(l4cVar);
                z = z3;
                z2 = z4;
            } else if (btcVar3.saved_id != 0) {
                j4c j4cVar = new j4c();
                j4cVar.peer = rd7.w1(i4).n1(j);
                z = z3;
                z2 = z4;
                j4cVar.saved_id = btcVar3.saved_id;
                jjeVar.delete_stargift.add(j4cVar);
            } else {
                z = z3;
                z2 = z4;
                xc4.l("can't convert gift to inputgift to add into the collection");
            }
            z3 = z;
            z4 = z2;
        }
        jjeVar.delete_stargift.size();
        ConnectionsManager.getInstance(i4).sendRequest(jjeVar, new bva(this, b));
        jq7 f = jq7.f(i4);
        Object[] objArr = new Object[2];
        objArr[z4 ? 1 : 0] = Long.valueOf(j);
        objArr[z3 ? 1 : 0] = e;
        f.k(jq7.M3, objArr);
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
            hxc hxcVar = (hxc) obj;
            hashMap.put(Integer.valueOf(hxcVar.collection_id), hxcVar);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Integer num = (Integer) obj2;
            num.getClass();
            hxc hxcVar2 = (hxc) hashMap.get(num);
            if (hxcVar2 != null) {
                arrayList3.add(hxcVar2);
            }
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
        j();
    }

    public final void m(btc btcVar, int i, boolean z) {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((eva) it.next()).s(btcVar, i, z);
        }
        eva evaVar = this.g;
        if (evaVar != null) {
            evaVar.s(btcVar, i, z);
        }
    }

    public final void n(btc btcVar, boolean z) {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((eva) it.next()).t(btcVar, z);
        }
        eva evaVar = this.g;
        if (evaVar != null) {
            evaVar.t(btcVar, z);
        }
    }

    public final void o(int i) {
        eva e = e(i);
        hxc c = c(i);
        if (e != null) {
            ArrayList arrayList = e.l;
            if (c != null) {
                btc btcVar = arrayList.isEmpty() ? null : (btc) arrayList.get(0);
                if (btcVar == null) {
                    c.icon = null;
                } else {
                    c.icon = vci.b(btcVar.gift);
                }
                jq7.f(this.a).k(jq7.N3, Long.valueOf(this.b), this);
            }
        }
    }
}
