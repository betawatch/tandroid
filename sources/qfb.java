// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getCraftStarGifts;
import org.telegram.tlgen.TLMethod_payments_getSavedStarGift;
import org.telegram.tlgen.TLMethod_payments_getSavedStarGifts;
import org.telegram.tlgen.TLMethod_payments_toggleStarGiftsPinnedToTop;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftCollection;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class qfb implements rfb {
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

    public qfb(int i, long j, boolean z) {
        this.a = i;
        this.b = j;
        if (z) {
            a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rfb
    public final void a() {
        TLMethod_payments_getSavedStarGifts tLMethod_payments_getSavedStarGifts;
        if (this.i || this.j) {
            return;
        }
        boolean z = this.k == null;
        this.i = true;
        long j = this.p;
        int i = this.a;
        if (j != 0) {
            TLMethod_payments_getCraftStarGifts tLMethod_payments_getCraftStarGifts = new TLMethod_payments_getCraftStarGifts();
            tLMethod_payments_getCraftStarGifts.gift_id = this.p;
            tLMethod_payments_getCraftStarGifts.offset = z ? "" : this.k;
            tLMethod_payments_getCraftStarGifts.limit = z ? 15 : 30;
            tLMethod_payments_getSavedStarGifts = tLMethod_payments_getCraftStarGifts;
        } else {
            TLMethod_payments_getSavedStarGifts tLMethod_payments_getSavedStarGifts2 = new TLMethod_payments_getSavedStarGifts();
            tLMethod_payments_getSavedStarGifts2.sort_by_value = !this.e;
            tLMethod_payments_getSavedStarGifts2.exclude_unupgradable = !TLObject.hasFlag(this.g, 2);
            tLMethod_payments_getSavedStarGifts2.exclude_upgradable = !TLObject.hasFlag(this.g, 4);
            tLMethod_payments_getSavedStarGifts2.exclude_unlimited = !TLObject.hasFlag(this.g, 1);
            tLMethod_payments_getSavedStarGifts2.exclude_unique = !TLObject.hasFlag(this.g, 8);
            tLMethod_payments_getSavedStarGifts2.exclude_saved = !TLObject.hasFlag(this.g, 256);
            tLMethod_payments_getSavedStarGifts2.exclude_unsaved = !TLObject.hasFlag(this.g, 512);
            tLMethod_payments_getSavedStarGifts2.peer_color_available = this.f;
            long j2 = this.b;
            if (j2 == 0) {
                tLMethod_payments_getSavedStarGifts2.peer = new TLRPC.TL_inputPeerSelf();
            } else {
                tLMethod_payments_getSavedStarGifts2.peer = cq7.w1(i).n1(j2);
            }
            tLMethod_payments_getSavedStarGifts2.offset = z ? "" : this.k;
            tLMethod_payments_getSavedStarGifts2.limit = z ? Math.max(cq7.w1(i).r4.Y1.f(), 15) : 30;
            tLMethod_payments_getSavedStarGifts = tLMethod_payments_getSavedStarGifts2;
            if (this.c) {
                tLMethod_payments_getSavedStarGifts2.flags |= 64;
                tLMethod_payments_getSavedStarGifts2.collection_id = this.d;
                tLMethod_payments_getSavedStarGifts = tLMethod_payments_getSavedStarGifts2;
            }
        }
        int[] iArr = new int[1];
        cq7 w1 = cq7.w1(i);
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getSavedStarGifts, new qq3(this, iArr, w1.D4 > 0 ? -1 : w1.E4, z));
        this.m = sendRequest;
        iArr[0] = sendRequest;
    }

    @Override // rfb
    public final int b(int i) {
        if (!ndb.G1(this.a, this.b)) {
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

    @Override // rfb
    public final int c() {
        return this.n;
    }

    @Override // rfb
    public final void d() {
        v28.f(this.a).k(v28.M3, Long.valueOf(this.b), this);
    }

    @Override // rfb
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

    @Override // rfb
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

    public final TL_stars.InputSavedStarGift h(TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift == null) {
            return null;
        }
        if ((savedStarGift.flags & 8) != 0) {
            TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
            tL_inputSavedStarGiftUser.msg_id = savedStarGift.msg_id;
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
        tL_inputSavedStarGiftChat.peer = cq7.w1(this.a).n1(this.b);
        tL_inputSavedStarGiftChat.saved_id = savedStarGift.saved_id;
        return tL_inputSavedStarGiftChat;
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

    @Override // rfb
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
            if (!zfb.h((TL_stars.SavedStarGift) arrayList.get(i), (TL_stars.SavedStarGift) arrayList2.get(i))) {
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
                v28.f(i).k(v28.M3, Long.valueOf(this.b), this);
            }
        }
        if (starGift != null) {
            TLMethod_payments_getSavedStarGift tLMethod_payments_getSavedStarGift = new TLMethod_payments_getSavedStarGift();
            TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
            tL_inputSavedStarGiftSlug.slug = starGift.slug;
            tLMethod_payments_getSavedStarGift.stargift.add(tL_inputSavedStarGiftSlug);
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getSavedStarGift, new aja(this, (byte) 3));
        }
    }

    public final boolean n(TL_stars.SavedStarGift savedStarGift) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i >= arrayList.size()) {
                return false;
            }
            if (zfb.h((TL_stars.SavedStarGift) arrayList.get(i), savedStarGift)) {
                arrayList.remove(i);
                this.n = Math.max(0, this.n - 1);
                v28.f(this.a).k(v28.M3, Long.valueOf(this.b), this);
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
        if (!z) {
            TLMethod_payments_toggleStarGiftsPinnedToTop tLMethod_payments_toggleStarGiftsPinnedToTop = new TLMethod_payments_toggleStarGiftsPinnedToTop();
            tLMethod_payments_toggleStarGiftsPinnedToTop.peer = cq7.w1(i2).n1(j);
            ArrayList i3 = i();
            int size = i3.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = i3.get(i4);
                i4++;
                tLMethod_payments_toggleStarGiftsPinnedToTop.stargift.add(h((TL_stars.SavedStarGift) obj));
            }
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_toggleStarGiftsPinnedToTop, new jj2(objArr == true ? 1 : 0), 64);
            return;
        }
        TLMethod_payments_updateStarGiftCollection tLMethod_payments_updateStarGiftCollection = new TLMethod_payments_updateStarGiftCollection();
        tLMethod_payments_updateStarGiftCollection.peer = cq7.w1(i2).n1(j);
        tLMethod_payments_updateStarGiftCollection.collection_id = this.d;
        tLMethod_payments_updateStarGiftCollection.flags |= 8;
        ArrayList arrayList = this.l;
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            tLMethod_payments_updateStarGiftCollection.order.add(h((TL_stars.SavedStarGift) obj2));
        }
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_payments_updateStarGiftCollection, null, 64);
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
                        Collections.sort(arrayList, new zea((byte) 11));
                    }
                    arrayList.addAll(0, i);
                    v28.f(i2).k(v28.M3, Long.valueOf(this.b), this);
                    q();
                    return z3;
                }
            } else if (z) {
                if (i.size() + 1 <= cq7.w1(i2).r4.Y1.f()) {
                    z3 = false;
                } else {
                    if (!z2) {
                        return true;
                    }
                    while (i.size() > 0 && i.size() + 1 > cq7.w1(i2).r4.Y1.f()) {
                        ((TL_stars.SavedStarGift) pl4.n(1, i)).pinned_to_top = false;
                    }
                    z3 = true;
                }
                i.add(savedStarGift);
                savedStarGift.pinned_to_top = z;
                arrayList = this.l;
                arrayList.removeAll(i);
                if (this.e) {
                    Collections.sort(arrayList, new zea((byte) 11));
                }
                arrayList.addAll(0, i);
                v28.f(i2).k(v28.M3, Long.valueOf(this.b), this);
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
            if (zfb.h(savedStarGift2, savedStarGift)) {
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
            if (zfb.h(savedStarGift2, savedStarGift) && savedStarGift2.unsaved != z) {
                savedStarGift2.unsaved = z;
                z2 = true;
            }
        }
        if (z2) {
            v28.f(this.a).k(v28.M3, Long.valueOf(this.b), this);
        }
    }
}
