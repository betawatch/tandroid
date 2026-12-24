// default package

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getResaleStarGifts;
import org.telegram.tlgen.TLMethod_payments_getResaleStarGiftsMerged;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pu9 implements qgb {
    public boolean A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public final int a;
    public final ArrayList b;
    public String c;
    public final kyc d;
    public final ArrayList e;
    public int f;
    public int g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public long k;
    public final HashSet l;
    public final HashSet m;
    public final HashSet n;
    public final HashMap o;
    public final HashMap p;
    public final HashMap q;
    public ou9 r;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean x;
    public boolean y;
    public boolean z;

    public pu9(int i, long j, kyc kycVar) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.e = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.l = new HashSet();
        this.m = new HashSet();
        this.n = new HashSet();
        this.o = new HashMap();
        this.p = new HashMap();
        this.q = new HashMap();
        this.r = ou9.b;
        this.A = false;
        this.B = -1;
        this.a = i;
        arrayList.add(Long.valueOf(j));
        this.d = kycVar;
        j();
        for (int size = zu9.U.size() - 1; size >= 0; size--) {
            ArrayList arrayList2 = zu9.U;
            if (((WeakReference) arrayList2.get(size)).get() == null) {
                arrayList2.remove(size);
            }
        }
        zu9.U.add(new WeakReference(this));
    }

    @Override // qgb
    public final void a() {
        q(false);
    }

    @Override // qgb
    public final int b(int i) {
        return -1;
    }

    @Override // qgb
    public final int c() {
        return this.f;
    }

    @Override // qgb
    public final int e() {
        return this.e.size();
    }

    public final boolean f() {
        return !this.y && !n() && pq7.v1(this.a).r4.s.f && pq7.v1(this.a).r4.B0.f;
    }

    public final boolean g() {
        return !"hidden".equals(ht.c(pq7.v1(this.a).r4.u));
    }

    @Override // qgb
    public final Object get(int i) {
        return this.e.get(i);
    }

    public final boolean h() {
        return !"hidden".equals(ht.c(pq7.v1(this.a).r4.v));
    }

    public final void i() {
        this.C++;
        if (this.B >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.B, true);
            this.B = -1;
        }
        this.z = false;
    }

    @Override // qgb
    public final int indexOf(Object obj) {
        return this.e.indexOf(obj);
    }

    public final void j() {
        ht htVar = pq7.v1(this.a).r4;
        this.t = "default".equals(ht.c(htVar.u));
        this.u = "default".equals(ht.c(htVar.v)) && h();
        boolean f = f();
        this.v = f;
        if (this.t || this.u || f) {
            return;
        }
        this.t = g();
        this.u = h();
    }

    public final boolean k(long j) {
        return this.b.contains(Long.valueOf(j));
    }

    public final void l(ArrayList arrayList, boolean z) {
        int i = 0;
        if (z) {
            HashSet hashSet = this.l;
            if (!hashSet.isEmpty()) {
                ArrayList arrayList2 = this.h;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                    if (!hashSet.contains(Long.valueOf(stargiftattributemodel.document.id))) {
                        TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                        stargiftattributeidmodel.document_id = stargiftattributemodel.document.id;
                        arrayList.add(stargiftattributeidmodel);
                    }
                }
            }
        }
        HashSet hashSet2 = this.m;
        if (!hashSet2.isEmpty()) {
            ArrayList arrayList3 = this.i;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                if (!hashSet2.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id))) {
                    TL_stars.starGiftAttributeIdBackdrop stargiftattributeidbackdrop = new TL_stars.starGiftAttributeIdBackdrop();
                    stargiftattributeidbackdrop.backdrop_id = stargiftattributebackdrop.backdrop_id;
                    arrayList.add(stargiftattributeidbackdrop);
                }
            }
        }
        HashSet hashSet3 = this.n;
        if (hashSet3.isEmpty()) {
            return;
        }
        ArrayList arrayList4 = this.j;
        int size3 = arrayList4.size();
        while (i < size3) {
            Object obj3 = arrayList4.get(i);
            i++;
            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
            if (!hashSet3.contains(Long.valueOf(stargiftattributepattern.document.id))) {
                TL_stars.starGiftAttributeIdPattern stargiftattributeidpattern = new TL_stars.starGiftAttributeIdPattern();
                stargiftattributeidpattern.document_id = stargiftattributepattern.document.id;
                arrayList.add(stargiftattributeidpattern);
            }
        }
    }

    public final boolean m() {
        return this.b.size() != 1;
    }

    public final boolean n() {
        return m() || !TextUtils.isEmpty(this.c) || this.r == ou9.c;
    }

    public final boolean o() {
        if (!this.t) {
            return false;
        }
        if (this.u && h()) {
            return false;
        }
        return (this.v && f()) ? false : true;
    }

    public final void p() {
        if (n()) {
            if (this.t && g()) {
                return;
            }
            if (this.u && h()) {
                return;
            }
            this.t = g();
            this.u = h();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0183, code lost:
    
        if (r16.n.isEmpty() == false) goto L106;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(boolean z) {
        TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts;
        if (this.z) {
            return;
        }
        if (z || !this.A) {
            if (!this.y && !this.x && ((!this.t || !g()) && ((!this.u || !h()) && (!this.v || !f())))) {
                boolean z2 = this.A;
                ArrayList arrayList = this.e;
                boolean z3 = (z2 && arrayList.isEmpty() && this.f == 0) ? false : true;
                this.A = true;
                this.s = null;
                arrayList.clear();
                this.f = 0;
                this.g = 0;
                this.w = 0;
                this.o.clear();
                this.p.clear();
                this.q.clear();
                if (!z3 || this.d == null) {
                    return;
                }
                cn.g3(new h99(this, (byte) 25));
                return;
            }
            this.z = true;
            String str = this.s;
            if (str == null) {
                str = "";
            }
            boolean n = n();
            ArrayList arrayList2 = this.j;
            ArrayList arrayList3 = this.i;
            ArrayList arrayList4 = this.h;
            ou9 ou9Var = ou9.b;
            ou9 ou9Var2 = ou9.e;
            ArrayList arrayList5 = this.b;
            ou9 ou9Var3 = ou9.c;
            if (!n || this.y || this.x) {
                TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts2 = new TLMethod_payments_getResaleStarGifts();
                tLMethod_payments_getResaleStarGifts2.gift_id = ((Long) arrayList5.get(0)).longValue();
                tLMethod_payments_getResaleStarGifts2.offset = str;
                tLMethod_payments_getResaleStarGifts2.limit = 15;
                tLMethod_payments_getResaleStarGifts2.for_craft = this.y;
                x(tLMethod_payments_getResaleStarGifts2);
                ou9 ou9Var4 = this.r;
                tLMethod_payments_getResaleStarGifts2.sort_by_num = ou9Var4 == ou9Var2;
                tLMethod_payments_getResaleStarGifts2.sort_by_price = ou9Var4 == ou9Var || ou9Var4 == ou9Var3;
                long j = this.k;
                if (j != 0) {
                    tLMethod_payments_getResaleStarGifts2.flags |= 1;
                    tLMethod_payments_getResaleStarGifts2.attributes_hash = j;
                } else if (arrayList4.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
                    tLMethod_payments_getResaleStarGifts2.flags |= 1;
                    tLMethod_payments_getResaleStarGifts2.attributes_hash = 0L;
                }
                if (this.l.isEmpty() && this.m.isEmpty()) {
                    tLMethod_payments_getResaleStarGifts = tLMethod_payments_getResaleStarGifts2;
                }
                tLMethod_payments_getResaleStarGifts2.flags |= 8;
                l(tLMethod_payments_getResaleStarGifts2.attributes, true);
                tLMethod_payments_getResaleStarGifts = tLMethod_payments_getResaleStarGifts2;
            } else {
                TLMethod_payments_getResaleStarGiftsMerged tLMethod_payments_getResaleStarGiftsMerged = new TLMethod_payments_getResaleStarGiftsMerged();
                tLMethod_payments_getResaleStarGiftsMerged.gift_ids.addAll(arrayList5);
                tLMethod_payments_getResaleStarGiftsMerged.query = this.c;
                tLMethod_payments_getResaleStarGiftsMerged.offset = str;
                tLMethod_payments_getResaleStarGiftsMerged.limit = 15;
                tLMethod_payments_getResaleStarGiftsMerged.stars_only = this.t && g();
                tLMethod_payments_getResaleStarGiftsMerged.ton_only = this.u && h();
                ou9 ou9Var5 = this.r;
                tLMethod_payments_getResaleStarGiftsMerged.sort_by_num = ou9Var5 == ou9Var2;
                tLMethod_payments_getResaleStarGiftsMerged.sort_by_price = ou9Var5 == ou9Var || ou9Var5 == ou9Var3;
                tLMethod_payments_getResaleStarGiftsMerged.sort_desc = ou9Var5 == ou9Var3;
                long j2 = this.k;
                if (j2 != 0) {
                    tLMethod_payments_getResaleStarGiftsMerged.flags |= 1;
                    tLMethod_payments_getResaleStarGiftsMerged.attributes_hash = j2;
                } else if (arrayList4.isEmpty() && arrayList3.isEmpty() && arrayList2.isEmpty()) {
                    tLMethod_payments_getResaleStarGiftsMerged.flags |= 1;
                    tLMethod_payments_getResaleStarGiftsMerged.attributes_hash = 0L;
                }
                l(tLMethod_payments_getResaleStarGiftsMerged.attributes, !m());
                tLMethod_payments_getResaleStarGifts = tLMethod_payments_getResaleStarGiftsMerged;
            }
            this.B = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_payments_getResaleStarGifts, new ap7((Object) this, this.C, (Object) str, (byte) 12));
        }
    }

    public final void r() {
        boolean z = this.D;
        this.E = z;
        if (z) {
            return;
        }
        i();
        this.s = null;
        this.e.clear();
        q(true);
        kyc kycVar = this.d;
        if (kycVar != null) {
            kycVar.a(Boolean.TRUE);
        }
    }

    public final void s(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ArrayList arrayList;
        String str;
        if (tL_starGiftUnique != null) {
            int i = 0;
            while (true) {
                arrayList = this.e;
                if (i >= arrayList.size()) {
                    return;
                }
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i);
                if (tL_starGiftUnique2 == tL_starGiftUnique || ((str = tL_starGiftUnique2.slug) != null && str.equals(tL_starGiftUnique.slug))) {
                    break;
                } else {
                    i++;
                }
            }
            arrayList.remove(i);
            int i2 = this.f;
            if (i2 > 0) {
                this.f = i2 - 1;
            }
            kyc kycVar = this.d;
            if (kycVar != null) {
                kycVar.a(Boolean.FALSE);
            }
        }
    }

    public final void t(ArrayList arrayList) {
        ArrayList arrayList2 = this.b;
        if (arrayList.equals(arrayList2)) {
            return;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.h.clear();
        this.i.clear();
        this.j.clear();
        this.l.clear();
        this.m.clear();
        this.n.clear();
        this.k = 0L;
        p();
        r();
    }

    public final void u(boolean z, boolean z2, boolean z3) {
        boolean z4 = false;
        boolean z5 = z && g();
        if (z2 && h()) {
            z4 = true;
        }
        if (z5 || z4 || (z3 && f())) {
            if (!f()) {
                z3 = this.v;
            }
            if (this.t == z5 && this.u == z4 && this.v == z3) {
                return;
            }
            this.t = z5;
            this.u = z4;
            this.v = z3;
            r();
        }
    }

    public final void v(String str) {
        String trim = str == null ? null : str.trim();
        String str2 = TextUtils.isEmpty(trim) ? null : trim;
        if (TextUtils.equals(this.c, str2)) {
            return;
        }
        this.c = str2;
        p();
        r();
    }

    public final void w(ou9 ou9Var) {
        if (this.r != ou9Var) {
            this.r = ou9Var;
            p();
            r();
        }
    }

    public final void x(TLMethod_payments_getResaleStarGifts tLMethod_payments_getResaleStarGifts) {
        if (this.y || this.x) {
            return;
        }
        boolean z = false;
        tLMethod_payments_getResaleStarGifts.stars_only = this.t && g();
        tLMethod_payments_getResaleStarGifts.ton_only = this.u && h();
        if (this.v && f()) {
            z = true;
        }
        tLMethod_payments_getResaleStarGifts.fragment_only = z;
    }

    @Override // qgb
    public final void d() {
    }
}
