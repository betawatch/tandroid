// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eva implements fva {
    public final int a;
    public final long b;
    public int d;
    public Boolean h;
    public boolean i;
    public boolean j;
    public String k;
    public int n;
    public boolean o;
    public ArrayList q;
    public boolean c = false;
    public boolean e = true;
    public boolean f = false;
    public int g = 783;
    public final ArrayList l = new ArrayList();
    public int m = -1;
    public long p = 0;

    public eva(int i, long j, boolean z) {
        this.a = i;
        this.b = j;
        if (z) {
            a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fva
    public final void a() {
        cie cieVar;
        if (this.i || this.j) {
            return;
        }
        boolean z = this.k == null;
        this.i = true;
        long j = this.p;
        int i = this.a;
        if (j != 0) {
            the theVar = new the();
            theVar.gift_id = this.p;
            theVar.offset = z ? "" : this.k;
            theVar.limit = z ? 15 : 30;
            cieVar = theVar;
        } else {
            cie cieVar2 = new cie();
            cieVar2.gift_ids = new ArrayList<>();
            cieVar2.attributes = new ArrayList<>();
            cieVar2.sort_by_value = !this.e;
            cieVar2.exclude_unupgradable = !TLObject.hasFlag(this.g, 2);
            cieVar2.exclude_upgradable = !TLObject.hasFlag(this.g, 4);
            cieVar2.exclude_unlimited = !TLObject.hasFlag(this.g, 1);
            cieVar2.exclude_unique = !TLObject.hasFlag(this.g, 8);
            cieVar2.exclude_saved = !TLObject.hasFlag(this.g, 256);
            cieVar2.exclude_unsaved = !TLObject.hasFlag(this.g, 512);
            cieVar2.peer_color_available = this.f;
            long j2 = this.b;
            if (j2 == 0) {
                cieVar2.peer = new a3c();
            } else {
                cieVar2.peer = rd7.w1(i).n1(j2);
            }
            cieVar2.offset = z ? "" : this.k;
            cieVar2.limit = z ? Math.max(rd7.w1(i).r4.b2.f(), 15) : 30;
            cieVar = cieVar2;
            if (this.c) {
                cieVar2.flags |= 64;
                cieVar2.collection_id = this.d;
                cieVar = cieVar2;
            }
        }
        int[] iArr = new int[1];
        rd7 w1 = rd7.w1(i);
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(cieVar, new pk3(this, iArr, w1.D4 > 0 ? -1 : w1.E4, z));
        this.m = sendRequest;
        iArr[0] = sendRequest;
    }

    @Override // fva
    public final int b(int i) {
        if (!bta.H1(this.a, this.b)) {
            return -1;
        }
        int i2 = i + 1;
        while (true) {
            ArrayList arrayList = this.l;
            if (i2 >= arrayList.size()) {
                for (int i3 = i - 1; i3 >= 0; i3--) {
                    if (((btc) arrayList.get(i3)).can_upgrade) {
                        return i3;
                    }
                }
                return -1;
            }
            if (((btc) arrayList.get(i2)).can_upgrade) {
                return i2;
            }
            i2++;
        }
    }

    @Override // fva
    public final int c() {
        return this.n;
    }

    @Override // fva
    public final void d() {
        jq7.f(this.a).k(jq7.M3, Long.valueOf(this.b), this);
    }

    @Override // fva
    public final int e() {
        return this.l.size();
    }

    public final void f() {
        if (this.m != -1) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.m, true);
            this.m = -1;
        }
        this.i = false;
    }

    public final void g(int i, boolean z) {
        int i2 = (i & 15) != 0 ? 15 : (i & 768) != 0 ? 768 : 0;
        int i3 = this.g;
        int i4 = ((~i2) & i3) | i;
        if (i3 != i4) {
            this.g = i4;
            if (z) {
                k(true);
            }
        }
    }

    @Override // fva
    public final Object get(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.l;
        if (i < arrayList.size()) {
            return arrayList.get(i);
        }
        return null;
    }

    public final i4c h(btc btcVar) {
        if (btcVar == null) {
            return null;
        }
        if ((btcVar.flags & 8) != 0) {
            l4c l4cVar = new l4c();
            l4cVar.msg_id = btcVar.msg_id;
            return l4cVar;
        }
        j4c j4cVar = new j4c();
        j4cVar.peer = rd7.w1(this.a).n1(this.b);
        j4cVar.saved_id = btcVar.saved_id;
        return j4cVar;
    }

    public final ArrayList i() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.l;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            btc btcVar = (btc) arrayList2.get(i);
            if (btcVar.pinned_to_top && !btcVar.unsaved) {
                arrayList.add(btcVar);
            }
            i++;
        }
    }

    @Override // fva
    public final int indexOf(Object obj) {
        return this.l.indexOf(obj);
    }

    public final boolean j(String str) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i >= arrayList.size()) {
                return false;
            }
            btc btcVar = (btc) arrayList.get(i);
            if (btcVar != null) {
                cwc cwcVar = btcVar.gift;
                if ((cwcVar instanceof kxc) && TextUtils.equals(cwcVar.slug, str)) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void k(boolean z) {
        if (this.m != -1) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.m, true);
            this.m = -1;
        }
        this.i = false;
        this.l.clear();
        this.k = null;
        this.j = false;
        if (z || this.o) {
            a();
        }
    }

    public final boolean l(ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        ArrayList arrayList2 = this.l;
        int min = Math.min(size, arrayList2.size());
        for (int i = 0; i < min; i++) {
            if (!nva.h((btc) arrayList.get(i), (btc) arrayList2.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void m(ArrayList arrayList, cwc cwcVar) {
        int i;
        int i2;
        int i3 = this.a;
        if (arrayList == null || arrayList.isEmpty()) {
            i = i3;
        } else {
            int size = arrayList.size();
            boolean z = false;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                cwc cwcVar2 = (cwc) obj;
                int i5 = 0;
                while (true) {
                    ArrayList arrayList2 = this.l;
                    if (i5 >= arrayList2.size()) {
                        i2 = i3;
                        break;
                    }
                    cwc cwcVar3 = ((btc) arrayList2.get(i5)).gift;
                    if (cwcVar3 != null) {
                        i2 = i3;
                        if (cwcVar3.id == cwcVar2.id) {
                            arrayList2.remove(i5);
                            this.n = Math.max(0, this.n - 1);
                            z = true;
                            break;
                        }
                    } else {
                        i2 = i3;
                    }
                    i5++;
                    i3 = i2;
                }
                i3 = i2;
            }
            i = i3;
            if (z) {
                jq7.f(i).k(jq7.M3, Long.valueOf(this.b), this);
            }
        }
        if (cwcVar != null) {
            bie bieVar = new bie();
            k4c k4cVar = new k4c();
            k4cVar.slug = cwcVar.slug;
            bieVar.stargift.add(k4cVar);
            ConnectionsManager.getInstance(i).sendRequest(bieVar, new xfa(this, (byte) 2));
        }
    }

    public final boolean n(btc btcVar) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i >= arrayList.size()) {
                return false;
            }
            if (nva.h((btc) arrayList.get(i), btcVar)) {
                arrayList.remove(i);
                this.n = Math.max(0, this.n - 1);
                jq7.f(this.a).k(jq7.M3, Long.valueOf(this.b), this);
                return true;
            }
            i++;
        }
    }

    public final void o(int i, int i2) {
        ArrayList arrayList = this.l;
        int j = Utilities.j(i, arrayList.size() - 1, 0);
        if (j < 0 || j >= arrayList.size()) {
            return;
        }
        btc btcVar = (btc) arrayList.remove(j);
        int j2 = Utilities.j(i2, arrayList.size() - 1, 0);
        if (j2 < 0 || j2 >= arrayList.size()) {
            return;
        }
        arrayList.add(j2, btcVar);
    }

    public final void p(kxc kxcVar) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            btc btcVar = (btc) obj;
            cwc cwcVar = btcVar.gift;
            if ((cwcVar instanceof kxc) && cwcVar != kxcVar && TextUtils.equals(((kxc) cwcVar).slug, kxcVar.slug)) {
                btcVar.gift = kxcVar;
                z = true;
            }
        }
        if (z) {
            d();
        }
    }

    public final void q() {
        boolean z = this.c;
        int i = 0;
        long j = this.b;
        int i2 = this.a;
        if (!z) {
            hje hjeVar = new hje();
            hjeVar.stargift = new ArrayList<>();
            hjeVar.peer = rd7.w1(i2).n1(j);
            ArrayList i3 = i();
            int size = i3.size();
            while (i < size) {
                Object obj = i3.get(i);
                i++;
                hjeVar.stargift.add(h((btc) obj));
            }
            ConnectionsManager.getInstance(i2).sendRequest(hjeVar, new gf1((byte) 2), 64);
            return;
        }
        jje jjeVar = new jje();
        jjeVar.peer = rd7.w1(i2).n1(j);
        jjeVar.collection_id = this.d;
        jjeVar.flags |= 8;
        ArrayList arrayList = this.l;
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            jjeVar.order.add(h((btc) obj2));
        }
        ConnectionsManager.getInstance(i2).sendRequest(jjeVar, null, 64);
    }

    public final boolean r(btc btcVar, boolean z, boolean z2) {
        boolean z3;
        ArrayList arrayList;
        if (btcVar != null) {
            ArrayList i = i();
            boolean contains = i.contains(btcVar);
            int i2 = this.a;
            if (contains) {
                if (!z) {
                    i.remove(btcVar);
                    z3 = false;
                    btcVar.pinned_to_top = z;
                    arrayList = this.l;
                    arrayList.removeAll(i);
                    if (this.e && !this.c) {
                        Collections.sort(arrayList, new et9((byte) 15));
                    }
                    arrayList.addAll(0, i);
                    jq7.f(i2).k(jq7.M3, Long.valueOf(this.b), this);
                    q();
                    return z3;
                }
            } else if (z) {
                if (i.size() + 1 <= rd7.w1(i2).r4.b2.f()) {
                    z3 = false;
                } else {
                    if (!z2) {
                        return true;
                    }
                    while (i.size() > 0 && i.size() + 1 > rd7.w1(i2).r4.b2.f()) {
                        ((btc) vd4.o(1, i)).pinned_to_top = false;
                    }
                    z3 = true;
                }
                i.add(btcVar);
                btcVar.pinned_to_top = z;
                arrayList = this.l;
                arrayList.removeAll(i);
                if (this.e) {
                    Collections.sort(arrayList, new et9((byte) 15));
                }
                arrayList.addAll(0, i);
                jq7.f(i2).k(jq7.M3, Long.valueOf(this.b), this);
                q();
                return z3;
            }
        }
        return false;
    }

    public final void s(btc btcVar, int i, boolean z) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            btc btcVar2 = (btc) obj;
            if (nva.h(btcVar2, btcVar)) {
                ArrayList<Integer> arrayList2 = btcVar2.collection_id;
                if (!z) {
                    arrayList2.remove(Integer.valueOf(i));
                } else if (!arrayList2.contains(Integer.valueOf(i))) {
                    btcVar2.collection_id.add(Integer.valueOf(i));
                }
            }
        }
    }

    public final void t(btc btcVar, boolean z) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            btc btcVar2 = (btc) obj;
            if (nva.h(btcVar2, btcVar) && btcVar2.unsaved != z) {
                btcVar2.unsaved = z;
                z2 = true;
            }
        }
        if (z2) {
            jq7.f(this.a).k(jq7.M3, Long.valueOf(this.b), this);
        }
    }
}
