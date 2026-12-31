// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class c0b implements d0b {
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

    public c0b(int i, long j, boolean z) {
        this.a = i;
        this.b = j;
        if (z) {
            a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d0b
    public final void a() {
        uhe uheVar;
        if (this.i || this.j) {
            return;
        }
        boolean z = this.k == null;
        this.i = true;
        long j = this.p;
        int i = this.a;
        if (j != 0) {
            lhe lheVar = new lhe();
            lheVar.gift_id = this.p;
            lheVar.offset = z ? "" : this.k;
            lheVar.limit = z ? 15 : 30;
            uheVar = lheVar;
        } else {
            uhe uheVar2 = new uhe();
            uheVar2.gift_ids = new ArrayList<>();
            uheVar2.attributes = new ArrayList<>();
            uheVar2.sort_by_value = !this.e;
            uheVar2.exclude_unupgradable = !TLObject.hasFlag(this.g, 2);
            uheVar2.exclude_upgradable = !TLObject.hasFlag(this.g, 4);
            uheVar2.exclude_unlimited = !TLObject.hasFlag(this.g, 1);
            uheVar2.exclude_unique = !TLObject.hasFlag(this.g, 8);
            uheVar2.exclude_saved = !TLObject.hasFlag(this.g, 256);
            uheVar2.exclude_unsaved = !TLObject.hasFlag(this.g, 512);
            uheVar2.peer_color_available = this.f;
            long j2 = this.b;
            if (j2 == 0) {
                uheVar2.peer = new q4c();
            } else {
                uheVar2.peer = gg7.w1(i).n1(j2);
            }
            uheVar2.offset = z ? "" : this.k;
            uheVar2.limit = z ? Math.max(gg7.w1(i).r4.b2.f(), 15) : 30;
            uheVar = uheVar2;
            if (this.c) {
                uheVar2.flags |= 64;
                uheVar2.collection_id = this.d;
                uheVar = uheVar2;
            }
        }
        int[] iArr = new int[1];
        gg7 w1 = gg7.w1(i);
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(uheVar, new vl3(this, iArr, w1.D4 > 0 ? -1 : w1.E4, z));
        this.m = sendRequest;
        iArr[0] = sendRequest;
    }

    @Override // d0b
    public final int b(int i) {
        if (!zxa.H1(this.a, this.b)) {
            return -1;
        }
        int i2 = i + 1;
        while (true) {
            ArrayList arrayList = this.l;
            if (i2 >= arrayList.size()) {
                for (int i3 = i - 1; i3 >= 0; i3--) {
                    if (((etc) arrayList.get(i3)).can_upgrade) {
                        return i3;
                    }
                }
                return -1;
            }
            if (((etc) arrayList.get(i2)).can_upgrade) {
                return i2;
            }
            i2++;
        }
    }

    @Override // d0b
    public final int c() {
        return this.n;
    }

    @Override // d0b
    public final void d() {
        ws7.f(this.a).k(ws7.M3, Long.valueOf(this.b), this);
    }

    @Override // d0b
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

    @Override // d0b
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

    public final y5c h(etc etcVar) {
        if (etcVar == null) {
            return null;
        }
        if ((etcVar.flags & 8) != 0) {
            b6c b6cVar = new b6c();
            b6cVar.msg_id = etcVar.msg_id;
            return b6cVar;
        }
        z5c z5cVar = new z5c();
        z5cVar.peer = gg7.w1(this.a).n1(this.b);
        z5cVar.saved_id = etcVar.saved_id;
        return z5cVar;
    }

    public final ArrayList i() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.l;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            etc etcVar = (etc) arrayList2.get(i);
            if (etcVar.pinned_to_top && !etcVar.unsaved) {
                arrayList.add(etcVar);
            }
            i++;
        }
    }

    @Override // d0b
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
            etc etcVar = (etc) arrayList.get(i);
            if (etcVar != null) {
                fwc fwcVar = etcVar.gift;
                if ((fwcVar instanceof nxc) && TextUtils.equals(fwcVar.slug, str)) {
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
            if (!l0b.h((etc) arrayList.get(i), (etc) arrayList2.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void m(ArrayList arrayList, fwc fwcVar) {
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
                fwc fwcVar2 = (fwc) obj;
                int i5 = 0;
                while (true) {
                    ArrayList arrayList2 = this.l;
                    if (i5 >= arrayList2.size()) {
                        i2 = i3;
                        break;
                    }
                    fwc fwcVar3 = ((etc) arrayList2.get(i5)).gift;
                    if (fwcVar3 != null) {
                        i2 = i3;
                        if (fwcVar3.id == fwcVar2.id) {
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
                ws7.f(i).k(ws7.M3, Long.valueOf(this.b), this);
            }
        }
        if (fwcVar != null) {
            the theVar = new the();
            a6c a6cVar = new a6c();
            a6cVar.slug = fwcVar.slug;
            theVar.stargift.add(a6cVar);
            ConnectionsManager.getInstance(i).sendRequest(theVar, new oka(this, (byte) 2));
        }
    }

    public final boolean n(etc etcVar) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i >= arrayList.size()) {
                return false;
            }
            if (l0b.h((etc) arrayList.get(i), etcVar)) {
                arrayList.remove(i);
                this.n = Math.max(0, this.n - 1);
                ws7.f(this.a).k(ws7.M3, Long.valueOf(this.b), this);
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
        etc etcVar = (etc) arrayList.remove(j);
        int j2 = Utilities.j(i2, arrayList.size() - 1, 0);
        if (j2 < 0 || j2 >= arrayList.size()) {
            return;
        }
        arrayList.add(j2, etcVar);
    }

    public final void p(nxc nxcVar) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            etc etcVar = (etc) obj;
            fwc fwcVar = etcVar.gift;
            if ((fwcVar instanceof nxc) && fwcVar != nxcVar && TextUtils.equals(((nxc) fwcVar).slug, nxcVar.slug)) {
                etcVar.gift = nxcVar;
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
            zie zieVar = new zie();
            zieVar.stargift = new ArrayList<>();
            zieVar.peer = gg7.w1(i2).n1(j);
            ArrayList i3 = i();
            int size = i3.size();
            while (i < size) {
                Object obj = i3.get(i);
                i++;
                zieVar.stargift.add(h((etc) obj));
            }
            ConnectionsManager.getInstance(i2).sendRequest(zieVar, new mf1((byte) 2), 64);
            return;
        }
        bje bjeVar = new bje();
        bjeVar.peer = gg7.w1(i2).n1(j);
        bjeVar.collection_id = this.d;
        bjeVar.flags |= 8;
        ArrayList arrayList = this.l;
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            bjeVar.order.add(h((etc) obj2));
        }
        ConnectionsManager.getInstance(i2).sendRequest(bjeVar, null, 64);
    }

    public final boolean r(etc etcVar, boolean z, boolean z2) {
        boolean z3;
        ArrayList arrayList;
        if (etcVar != null) {
            ArrayList i = i();
            boolean contains = i.contains(etcVar);
            int i2 = this.a;
            if (contains) {
                if (!z) {
                    i.remove(etcVar);
                    z3 = false;
                    etcVar.pinned_to_top = z;
                    arrayList = this.l;
                    arrayList.removeAll(i);
                    if (this.e && !this.c) {
                        Collections.sort(arrayList, new mx9((byte) 15));
                    }
                    arrayList.addAll(0, i);
                    ws7.f(i2).k(ws7.M3, Long.valueOf(this.b), this);
                    q();
                    return z3;
                }
            } else if (z) {
                if (i.size() + 1 <= gg7.w1(i2).r4.b2.f()) {
                    z3 = false;
                } else {
                    if (!z2) {
                        return true;
                    }
                    while (i.size() > 0 && i.size() + 1 > gg7.w1(i2).r4.b2.f()) {
                        ((etc) of4.o(1, i)).pinned_to_top = false;
                    }
                    z3 = true;
                }
                i.add(etcVar);
                etcVar.pinned_to_top = z;
                arrayList = this.l;
                arrayList.removeAll(i);
                if (this.e) {
                    Collections.sort(arrayList, new mx9((byte) 15));
                }
                arrayList.addAll(0, i);
                ws7.f(i2).k(ws7.M3, Long.valueOf(this.b), this);
                q();
                return z3;
            }
        }
        return false;
    }

    public final void s(etc etcVar, int i, boolean z) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            etc etcVar2 = (etc) obj;
            if (l0b.h(etcVar2, etcVar)) {
                ArrayList<Integer> arrayList2 = etcVar2.collection_id;
                if (!z) {
                    arrayList2.remove(Integer.valueOf(i));
                } else if (!arrayList2.contains(Integer.valueOf(i))) {
                    etcVar2.collection_id.add(Integer.valueOf(i));
                }
            }
        }
    }

    public final void t(etc etcVar, boolean z) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            etc etcVar2 = (etc) obj;
            if (l0b.h(etcVar2, etcVar) && etcVar2.unsaved != z) {
                etcVar2.unsaved = z;
                z2 = true;
            }
        }
        if (z2) {
            ws7.f(this.a).k(ws7.M3, Long.valueOf(this.b), this);
        }
    }
}
