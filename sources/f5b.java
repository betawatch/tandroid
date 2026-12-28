// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f5b implements g5b {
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

    public f5b(int i, long j, boolean z) {
        this.a = i;
        this.b = j;
        if (z) {
            a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g5b
    public final void a() {
        w5e w5eVar;
        if (this.i || this.j) {
            return;
        }
        boolean z = this.k == null;
        this.i = true;
        long j = this.p;
        int i = this.a;
        if (j != 0) {
            n5e n5eVar = new n5e();
            n5eVar.gift_id = this.p;
            n5eVar.offset = z ? "" : this.k;
            n5eVar.limit = z ? 15 : 30;
            w5eVar = n5eVar;
        } else {
            w5e w5eVar2 = new w5e();
            w5eVar2.sort_by_value = !this.e;
            w5eVar2.exclude_unupgradable = !TLObject.hasFlag(this.g, 2);
            w5eVar2.exclude_upgradable = !TLObject.hasFlag(this.g, 4);
            w5eVar2.exclude_unlimited = !TLObject.hasFlag(this.g, 1);
            w5eVar2.exclude_unique = !TLObject.hasFlag(this.g, 8);
            w5eVar2.exclude_saved = !TLObject.hasFlag(this.g, 256);
            w5eVar2.exclude_unsaved = !TLObject.hasFlag(this.g, 512);
            w5eVar2.peer_color_available = this.f;
            long j2 = this.b;
            if (j2 == 0) {
                w5eVar2.peer = new y5c();
            } else {
                w5eVar2.peer = gj7.w1(i).n1(j2);
            }
            w5eVar2.offset = z ? "" : this.k;
            w5eVar2.limit = z ? Math.max(gj7.w1(i).r4.Z1.f(), 15) : 30;
            w5eVar = w5eVar2;
            if (this.c) {
                w5eVar2.flags |= 64;
                w5eVar2.collection_id = this.d;
                w5eVar = w5eVar2;
            }
        }
        int[] iArr = new int[1];
        gj7 w1 = gj7.w1(i);
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(w5eVar, new ln3(this, iArr, w1.D4 > 0 ? -1 : w1.E4, z));
        this.m = sendRequest;
        iArr[0] = sendRequest;
    }

    @Override // g5b
    public final int b(int i) {
        if (!c3b.G1(this.a, this.b)) {
            return -1;
        }
        int i2 = i + 1;
        while (true) {
            ArrayList arrayList = this.l;
            if (i2 >= arrayList.size()) {
                for (int i3 = i - 1; i3 >= 0; i3--) {
                    if (((dmc) arrayList.get(i3)).can_upgrade) {
                        return i3;
                    }
                }
                return -1;
            }
            if (((dmc) arrayList.get(i2)).can_upgrade) {
                return i2;
            }
            i2++;
        }
    }

    @Override // g5b
    public final int c() {
        return this.n;
    }

    @Override // g5b
    public final void d() {
        yv7.f(this.a).k(yv7.M3, Long.valueOf(this.b), this);
    }

    @Override // g5b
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

    @Override // g5b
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

    public final f7c h(dmc dmcVar) {
        if (dmcVar == null) {
            return null;
        }
        if ((dmcVar.flags & 8) != 0) {
            i7c i7cVar = new i7c();
            i7cVar.msg_id = dmcVar.msg_id;
            return i7cVar;
        }
        g7c g7cVar = new g7c();
        g7cVar.peer = gj7.w1(this.a).n1(this.b);
        g7cVar.saved_id = dmcVar.saved_id;
        return g7cVar;
    }

    public final ArrayList i() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.l;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            dmc dmcVar = (dmc) arrayList2.get(i);
            if (dmcVar.pinned_to_top && !dmcVar.unsaved) {
                arrayList.add(dmcVar);
            }
            i++;
        }
    }

    @Override // g5b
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
            dmc dmcVar = (dmc) arrayList.get(i);
            if (dmcVar != null) {
                TL_stars.StarGift starGift = dmcVar.gift;
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && TextUtils.equals(starGift.slug, str)) {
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
            if (!o5b.h((dmc) arrayList.get(i), (dmc) arrayList2.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void m(ArrayList arrayList, TL_stars.StarGift starGift) {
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
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj;
                int i5 = 0;
                while (true) {
                    ArrayList arrayList2 = this.l;
                    if (i5 >= arrayList2.size()) {
                        i2 = i3;
                        break;
                    }
                    TL_stars.StarGift starGift3 = ((dmc) arrayList2.get(i5)).gift;
                    if (starGift3 != null) {
                        i2 = i3;
                        if (starGift3.id == starGift2.id) {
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
                yv7.f(i).k(yv7.M3, Long.valueOf(this.b), this);
            }
        }
        if (starGift != null) {
            v5e v5eVar = new v5e();
            h7c h7cVar = new h7c();
            h7cVar.slug = starGift.slug;
            v5eVar.stargift.add(h7cVar);
            ConnectionsManager.getInstance(i).sendRequest(v5eVar, new kpa(this, (byte) 2));
        }
    }

    public final boolean n(dmc dmcVar) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i >= arrayList.size()) {
                return false;
            }
            if (o5b.h((dmc) arrayList.get(i), dmcVar)) {
                arrayList.remove(i);
                this.n = Math.max(0, this.n - 1);
                yv7.f(this.a).k(yv7.M3, Long.valueOf(this.b), this);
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
        dmc dmcVar = (dmc) arrayList.remove(j);
        int j2 = Utilities.j(i2, arrayList.size() - 1, 0);
        if (j2 < 0 || j2 >= arrayList.size()) {
            return;
        }
        arrayList.add(j2, dmcVar);
    }

    public final void p(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dmc dmcVar = (dmc) obj;
            TL_stars.StarGift starGift = dmcVar.gift;
            if ((starGift instanceof TL_stars.TL_starGiftUnique) && starGift != tL_starGiftUnique && TextUtils.equals(((TL_stars.TL_starGiftUnique) starGift).slug, tL_starGiftUnique.slug)) {
                dmcVar.gift = tL_starGiftUnique;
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
            b7e b7eVar = new b7e();
            b7eVar.stargift = new ArrayList<>();
            b7eVar.peer = gj7.w1(i2).n1(j);
            ArrayList i3 = i();
            int size = i3.size();
            while (i < size) {
                Object obj = i3.get(i);
                i++;
                b7eVar.stargift.add(h((dmc) obj));
            }
            ConnectionsManager.getInstance(i2).sendRequest(b7eVar, new ag1((byte) 2), 64);
            return;
        }
        d7e d7eVar = new d7e();
        d7eVar.peer = gj7.w1(i2).n1(j);
        d7eVar.collection_id = this.d;
        d7eVar.flags |= 8;
        ArrayList arrayList = this.l;
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            d7eVar.order.add(h((dmc) obj2));
        }
        ConnectionsManager.getInstance(i2).sendRequest(d7eVar, null, 64);
    }

    public final boolean r(dmc dmcVar, boolean z, boolean z2) {
        boolean z3;
        ArrayList arrayList;
        if (dmcVar != null) {
            ArrayList i = i();
            boolean contains = i.contains(dmcVar);
            int i2 = this.a;
            if (contains) {
                if (!z) {
                    i.remove(dmcVar);
                    z3 = false;
                    dmcVar.pinned_to_top = z;
                    arrayList = this.l;
                    arrayList.removeAll(i);
                    if (this.e && !this.c) {
                        Collections.sort(arrayList, new v5a((byte) 12));
                    }
                    arrayList.addAll(0, i);
                    yv7.f(i2).k(yv7.M3, Long.valueOf(this.b), this);
                    q();
                    return z3;
                }
            } else if (z) {
                if (i.size() + 1 <= gj7.w1(i2).r4.Z1.f()) {
                    z3 = false;
                } else {
                    if (!z2) {
                        return true;
                    }
                    while (i.size() > 0 && i.size() + 1 > gj7.w1(i2).r4.Z1.f()) {
                        ((dmc) rh4.n(1, i)).pinned_to_top = false;
                    }
                    z3 = true;
                }
                i.add(dmcVar);
                dmcVar.pinned_to_top = z;
                arrayList = this.l;
                arrayList.removeAll(i);
                if (this.e) {
                    Collections.sort(arrayList, new v5a((byte) 12));
                }
                arrayList.addAll(0, i);
                yv7.f(i2).k(yv7.M3, Long.valueOf(this.b), this);
                q();
                return z3;
            }
        }
        return false;
    }

    public final void s(dmc dmcVar, int i, boolean z) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dmc dmcVar2 = (dmc) obj;
            if (o5b.h(dmcVar2, dmcVar)) {
                ArrayList<Integer> arrayList2 = dmcVar2.collection_id;
                if (!z) {
                    arrayList2.remove(Integer.valueOf(i));
                } else if (!arrayList2.contains(Integer.valueOf(i))) {
                    dmcVar2.collection_id.add(Integer.valueOf(i));
                }
            }
        }
    }

    public final void t(dmc dmcVar, boolean z) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dmc dmcVar2 = (dmc) obj;
            if (o5b.h(dmcVar2, dmcVar) && dmcVar2.unsaved != z) {
                dmcVar2.unsaved = z;
                z2 = true;
            }
        }
        if (z2) {
            yv7.f(this.a).k(yv7.M3, Long.valueOf(this.b), this);
        }
    }
}
