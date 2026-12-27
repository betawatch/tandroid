// default package

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kt9 implements lfb {
    public static final it9[] F = new it9[4];
    public static final boolean[] G = new boolean[4];
    public boolean A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public final int a;
    public final ArrayList b;
    public String c;
    public final ege d;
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
    public jt9 r;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean x;
    public boolean y;
    public boolean z;

    public kt9(int i, long j, ege egeVar) {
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
        this.r = jt9.b;
        this.A = false;
        this.B = -1;
        this.a = i;
        arrayList.add(Long.valueOf(j));
        this.d = egeVar;
        j();
        for (int size = vt9.V.size() - 1; size >= 0; size--) {
            ArrayList arrayList2 = vt9.V;
            if (((WeakReference) arrayList2.get(size)).get() == null) {
                arrayList2.remove(size);
            }
        }
        vt9.V.add(new WeakReference(this));
    }

    @Override // lfb
    public final void a() {
        q(false);
    }

    @Override // lfb
    public final int b(int i) {
        return -1;
    }

    @Override // lfb
    public final int c() {
        return this.f;
    }

    @Override // lfb
    public final int e() {
        return this.e.size();
    }

    public final boolean f() {
        return !this.y && !n() && wp7.w1(this.a).r4.s.f && wp7.w1(this.a).r4.C0.f;
    }

    public final boolean g() {
        return !"hidden".equals(ft.c(wp7.w1(this.a).r4.u));
    }

    @Override // lfb
    public final Object get(int i) {
        return this.e.get(i);
    }

    public final boolean h() {
        return !"hidden".equals(ft.c(wp7.w1(this.a).r4.v));
    }

    public final void i() {
        this.C++;
        if (this.B >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.B, true);
            this.B = -1;
        }
        this.z = false;
    }

    @Override // lfb
    public final int indexOf(Object obj) {
        return this.e.indexOf(obj);
    }

    public final void j() {
        ft ftVar = wp7.w1(this.a).r4;
        this.t = "default".equals(ft.c(ftVar.u));
        this.u = "default".equals(ft.c(ftVar.v)) && h();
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
        return m() || !TextUtils.isEmpty(this.c) || this.r == jt9.c;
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

    /* JADX WARN: Code restructure failed: missing block: B:148:0x0248, code lost:
    
        if (r17.n.isEmpty() == false) goto L153;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(boolean z) {
        lcd lcdVar;
        if (this.z) {
            return;
        }
        if (z || !this.A) {
            boolean z2 = this.y;
            ArrayList arrayList = this.e;
            if (!z2 && !this.x && ((!this.t || !g()) && ((!this.u || !h()) && (!this.v || !f())))) {
                boolean z3 = (this.A && arrayList.isEmpty() && this.f == 0) ? false : true;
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
                an.h3(new e89(this, (byte) 25));
                return;
            }
            ArrayList arrayList2 = this.b;
            boolean isEmpty = arrayList2.isEmpty();
            int i = this.a;
            if (isEmpty && !G[i]) {
                this.z = true;
                td4 td4Var = new td4((Object) this, this.C, z, (byte) 3);
                ms7 b0 = ms7.b0(i);
                b0.a.b(new q79((Object) b0, i, (Object) td4Var, (byte) 6));
                return;
            }
            this.z = true;
            String str = this.s;
            if (str == null) {
                str = "";
            }
            it9 it9Var = F[i];
            ArrayList arrayList3 = this.h;
            ArrayList arrayList4 = this.i;
            ArrayList arrayList5 = this.j;
            if (it9Var != null && arrayList2.isEmpty() && this.k == 0 && arrayList3.isEmpty() && arrayList4.isEmpty() && arrayList5.isEmpty()) {
                arrayList3.addAll(it9Var.b);
                arrayList4.addAll(it9Var.c);
                arrayList5.addAll(it9Var.d);
                this.k = it9Var.a;
            }
            boolean n = n();
            jt9 jt9Var = jt9.b;
            jt9 jt9Var2 = jt9.e;
            jt9 jt9Var3 = jt9.c;
            if (!n || this.y || this.x) {
                lcd lcdVar2 = new lcd();
                lcdVar2.attributes = new ArrayList<>();
                lcdVar2.gift_id = ((Long) arrayList2.get(0)).longValue();
                lcdVar2.offset = str;
                lcdVar2.limit = 15;
                boolean z4 = this.y;
                lcdVar2.for_craft = z4;
                if (!z4 && !this.x) {
                    lcdVar2.stars_only = this.t && g();
                    lcdVar2.ton_only = this.u && h();
                    lcdVar2.fragment_only = this.v && f();
                }
                jt9 jt9Var4 = this.r;
                lcdVar2.sort_by_num = jt9Var4 == jt9Var2;
                lcdVar2.sort_by_price = jt9Var4 == jt9Var || jt9Var4 == jt9Var3;
                long j = this.k;
                if (j != 0) {
                    lcdVar2.flags |= 1;
                    lcdVar2.attributes_hash = j;
                } else if (arrayList3.isEmpty() && arrayList4.isEmpty() && arrayList5.isEmpty()) {
                    lcdVar2.flags |= 1;
                    lcdVar2.attributes_hash = 0L;
                }
                if (this.l.isEmpty() && this.m.isEmpty()) {
                    lcdVar = lcdVar2;
                }
                lcdVar2.flags |= 8;
                l(lcdVar2.attributes, true);
                lcdVar = lcdVar2;
            } else {
                mcd mcdVar = new mcd();
                mcdVar.gift_ids = new ArrayList<>();
                mcdVar.attributes = new ArrayList<>();
                mcdVar.gift_ids.addAll(arrayList2);
                mcdVar.query = this.c;
                mcdVar.offset = str;
                mcdVar.limit = (!arrayList.isEmpty() || TextUtils.isEmpty(str)) ? 15 : 60;
                mcdVar.stars_only = this.t && g();
                mcdVar.ton_only = this.u && h();
                jt9 jt9Var5 = this.r;
                mcdVar.sort_by_num = jt9Var5 == jt9Var2;
                mcdVar.sort_by_price = jt9Var5 == jt9Var || jt9Var5 == jt9Var3;
                mcdVar.sort_desc = jt9Var5 == jt9Var3;
                long j2 = this.k;
                if (j2 != 0) {
                    mcdVar.flags |= 1;
                    mcdVar.attributes_hash = j2;
                } else if (arrayList3.isEmpty() && arrayList4.isEmpty() && arrayList5.isEmpty()) {
                    mcdVar.flags |= 1;
                    mcdVar.attributes_hash = 0L;
                }
                l(mcdVar.attributes, !m());
                lcdVar = mcdVar;
            }
            this.B = ConnectionsManager.getInstance(i).sendRequest(lcdVar, new io7((Object) this, this.C, (Object) str, (byte) 12));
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
        ege egeVar = this.d;
        if (egeVar != null) {
            egeVar.a(Boolean.TRUE);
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
            ege egeVar = this.d;
            if (egeVar != null) {
                egeVar.a(Boolean.FALSE);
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

    public final void w(jt9 jt9Var) {
        if (this.r != jt9Var) {
            this.r = jt9Var;
            p();
            r();
        }
    }

    @Override // lfb
    public final void d() {
    }
}
