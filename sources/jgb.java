// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class jgb implements kgb {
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

    public jgb(int i, long j, boolean z) {
        this.a = i;
        this.b = j;
        if (z) {
            a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kgb
    public final void a() {
        ydd yddVar;
        if (this.i || this.j) {
            return;
        }
        boolean z = this.k == null;
        this.i = true;
        long j = this.p;
        int i = this.a;
        if (j != 0) {
            pdd pddVar = new pdd();
            pddVar.gift_id = this.p;
            pddVar.offset = z ? "" : this.k;
            pddVar.limit = z ? 15 : 30;
            yddVar = pddVar;
        } else {
            ydd yddVar2 = new ydd();
            yddVar2.sort_by_value = !this.e;
            yddVar2.exclude_unupgradable = !TLObject.hasFlag(this.g, 2);
            yddVar2.exclude_upgradable = !TLObject.hasFlag(this.g, 4);
            yddVar2.exclude_unlimited = !TLObject.hasFlag(this.g, 1);
            yddVar2.exclude_unique = !TLObject.hasFlag(this.g, 8);
            yddVar2.exclude_saved = !TLObject.hasFlag(this.g, 256);
            yddVar2.exclude_unsaved = !TLObject.hasFlag(this.g, 512);
            yddVar2.peer_color_available = this.f;
            long j2 = this.b;
            if (j2 == 0) {
                yddVar2.peer = new TLRPC.TL_inputPeerSelf();
            } else {
                yddVar2.peer = kq7.w1(i).n1(j2);
            }
            yddVar2.offset = z ? "" : this.k;
            yddVar2.limit = z ? Math.max(kq7.w1(i).r4.a2.f(), 15) : 30;
            yddVar = yddVar2;
            if (this.c) {
                yddVar2.flags |= 64;
                yddVar2.collection_id = this.d;
                yddVar = yddVar2;
            }
        }
        int[] iArr = new int[1];
        kq7 w1 = kq7.w1(i);
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(yddVar, new lq3(this, iArr, w1.D4 > 0 ? -1 : w1.E4, z));
        this.m = sendRequest;
        iArr[0] = sendRequest;
    }

    @Override // kgb
    public final int b(int i) {
        if (!geb.G1(this.a, this.b)) {
            return -1;
        }
        int i2 = i + 1;
        while (true) {
            ArrayList arrayList = this.l;
            if (i2 >= arrayList.size()) {
                for (int i3 = i - 1; i3 >= 0; i3--) {
                    if (((TL_stars.SavedStarGift) arrayList.get(i3)).can_upgrade) {
                        return i3;
                    }
                }
                return -1;
            }
            if (((TL_stars.SavedStarGift) arrayList.get(i2)).can_upgrade) {
                return i2;
            }
            i2++;
        }
    }

    @Override // kgb
    public final int c() {
        return this.n;
    }

    @Override // kgb
    public final void d() {
        e38.f(this.a).k(e38.M3, Long.valueOf(this.b), this);
    }

    @Override // kgb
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

    @Override // kgb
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

    public final t4c h(TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift == null) {
            return null;
        }
        if ((savedStarGift.flags & 8) != 0) {
            w4c w4cVar = new w4c();
            w4cVar.msg_id = savedStarGift.msg_id;
            return w4cVar;
        }
        u4c u4cVar = new u4c();
        u4cVar.peer = kq7.w1(this.a).n1(this.b);
        u4cVar.saved_id = savedStarGift.saved_id;
        return u4cVar;
    }

    public final ArrayList i() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.l;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList2.get(i);
            if (savedStarGift.pinned_to_top && !savedStarGift.unsaved) {
                arrayList.add(savedStarGift);
            }
            i++;
        }
    }

    @Override // kgb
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
            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.get(i);
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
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
            if (!sgb.h((TL_stars.SavedStarGift) arrayList.get(i), (TL_stars.SavedStarGift) arrayList2.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void m(ArrayList arrayList, TL_stars.StarGift starGift) {
        int i = this.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            boolean z = false;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj;
                int i3 = 0;
                while (true) {
                    ArrayList arrayList2 = this.l;
                    if (i3 < arrayList2.size()) {
                        TL_stars.StarGift starGift3 = ((TL_stars.SavedStarGift) arrayList2.get(i3)).gift;
                        if (starGift3 != null && starGift3.id == starGift2.id) {
                            arrayList2.remove(i3);
                            this.n = Math.max(0, this.n - 1);
                            z = true;
                            break;
                        }
                        i3++;
                    } else {
                        break;
                    }
                }
            }
            if (z) {
                e38.f(i).k(e38.M3, Long.valueOf(this.b), this);
            }
        }
        if (starGift != null) {
            xdd xddVar = new xdd();
            v4c v4cVar = new v4c();
            v4cVar.slug = starGift.slug;
            xddVar.stargift.add(v4cVar);
            ConnectionsManager.getInstance(i).sendRequest(xddVar, new sja(this, (byte) 3));
        }
    }

    public final boolean n(TL_stars.SavedStarGift savedStarGift) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i >= arrayList.size()) {
                return false;
            }
            if (sgb.h((TL_stars.SavedStarGift) arrayList.get(i), savedStarGift)) {
                arrayList.remove(i);
                this.n = Math.max(0, this.n - 1);
                e38.f(this.a).k(e38.M3, Long.valueOf(this.b), this);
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
        TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) arrayList.remove(j);
        int j2 = Utilities.j(i2, arrayList.size() - 1, 0);
        if (j2 < 0 || j2 >= arrayList.size()) {
            return;
        }
        arrayList.add(j2, savedStarGift);
    }

    public final void p(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
            TL_stars.StarGift starGift = savedStarGift.gift;
            if ((starGift instanceof TL_stars.TL_starGiftUnique) && starGift != tL_starGiftUnique && TextUtils.equals(((TL_stars.TL_starGiftUnique) starGift).slug, tL_starGiftUnique.slug)) {
                savedStarGift.gift = tL_starGiftUnique;
                z = true;
            }
        }
        if (z) {
            d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q() {
        boolean z = this.c;
        int i = 0;
        Object[] objArr = 0;
        long j = this.b;
        int i2 = this.a;
        if (z) {
            ffd ffdVar = new ffd();
            ffdVar.peer = kq7.w1(i2).n1(j);
            ffdVar.collection_id = this.d;
            ffdVar.flags |= 8;
            ArrayList arrayList = this.l;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ffdVar.order.add(h((TL_stars.SavedStarGift) obj));
            }
            ConnectionsManager.getInstance(i2).sendRequest(ffdVar, null, 64);
            return;
        }
        dfd dfdVar = new dfd();
        dfdVar.stargift = new ArrayList<>();
        dfdVar.peer = kq7.w1(i2).n1(j);
        ArrayList i3 = i();
        int size2 = i3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = i3.get(i4);
            i4++;
            dfdVar.stargift.add(h((TL_stars.SavedStarGift) obj2));
        }
        ConnectionsManager.getInstance(i2).sendRequest(dfdVar, new cj2(objArr == true ? 1 : 0), 64);
    }

    public final boolean r(TL_stars.SavedStarGift savedStarGift, boolean z, boolean z2) {
        boolean z3;
        ArrayList arrayList;
        if (savedStarGift != null) {
            ArrayList i = i();
            boolean contains = i.contains(savedStarGift);
            int i2 = this.a;
            if (contains) {
                if (!z) {
                    i.remove(savedStarGift);
                    z3 = false;
                    savedStarGift.pinned_to_top = z;
                    arrayList = this.l;
                    arrayList.removeAll(i);
                    if (this.e && !this.c) {
                        Collections.sort(arrayList, new rfa((byte) 11));
                    }
                    arrayList.addAll(0, i);
                    e38.f(i2).k(e38.M3, Long.valueOf(this.b), this);
                    q();
                    return z3;
                }
            } else if (z) {
                if (i.size() + 1 <= kq7.w1(i2).r4.a2.f()) {
                    z3 = false;
                } else {
                    if (!z2) {
                        return true;
                    }
                    while (i.size() > 0 && i.size() + 1 > kq7.w1(i2).r4.a2.f()) {
                        ((TL_stars.SavedStarGift) kl4.n(1, i)).pinned_to_top = false;
                    }
                    z3 = true;
                }
                i.add(savedStarGift);
                savedStarGift.pinned_to_top = z;
                arrayList = this.l;
                arrayList.removeAll(i);
                if (this.e) {
                    Collections.sort(arrayList, new rfa((byte) 11));
                }
                arrayList.addAll(0, i);
                e38.f(i2).k(e38.M3, Long.valueOf(this.b), this);
                q();
                return z3;
            }
        }
        return false;
    }

    public final void s(TL_stars.SavedStarGift savedStarGift, int i, boolean z) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj;
            if (sgb.h(savedStarGift2, savedStarGift)) {
                ArrayList<Integer> arrayList2 = savedStarGift2.collection_id;
                if (!z) {
                    arrayList2.remove(Integer.valueOf(i));
                } else if (!arrayList2.contains(Integer.valueOf(i))) {
                    savedStarGift2.collection_id.add(Integer.valueOf(i));
                }
            }
        }
    }

    public final void t(TL_stars.SavedStarGift savedStarGift, boolean z) {
        ArrayList arrayList = this.l;
        int size = arrayList.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj;
            if (sgb.h(savedStarGift2, savedStarGift) && savedStarGift2.unsaved != z) {
                savedStarGift2.unsaved = z;
                z2 = true;
            }
        }
        if (z2) {
            e38.f(this.a).k(e38.M3, Long.valueOf(this.b), this);
        }
    }
}
