// default package

import android.text.TextUtils;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kh9 implements d0b {
    public static final SparseArray G = new SparseArray();
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public final int a;
    public final ArrayList b;
    public String c;
    public final yjf d;
    public final ArrayList e;
    public int f;
    public int g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public ih9 k;
    public long l;
    public final HashSet m;
    public final HashSet n;
    public final HashSet o;
    public final HashMap p;
    public final HashMap q;
    public final HashMap r;
    public jh9 s;
    public String t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public boolean y;
    public boolean z;

    public kh9(int i, long j, yjf yjfVar) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.e = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.m = new HashSet();
        this.n = new HashSet();
        this.o = new HashSet();
        this.p = new HashMap();
        this.q = new HashMap();
        this.r = new HashMap();
        this.s = jh9.b;
        this.B = false;
        this.C = -1;
        this.a = i;
        arrayList.add(Long.valueOf(j));
        this.d = yjfVar;
        j();
        for (int size = uh9.T.size() - 1; size >= 0; size--) {
            ArrayList arrayList2 = uh9.T;
            if (((WeakReference) arrayList2.get(size)).get() == null) {
                arrayList2.remove(size);
            }
        }
        uh9.T.add(new WeakReference(this));
    }

    public static void A(HashSet hashSet, Number number, int i) {
        if (hashSet.remove(number)) {
            return;
        }
        hashSet.add(number);
        if (hashSet.size() >= i) {
            hashSet.clear();
        }
    }

    public static HashMap l(int i) {
        SparseArray sparseArray = G;
        HashMap hashMap = (HashMap) sparseArray.get(i);
        if (hashMap != null) {
            return hashMap;
        }
        HashMap hashMap2 = new HashMap();
        sparseArray.put(i, hashMap2);
        return hashMap2;
    }

    @Override // d0b
    public final void a() {
        r(false);
    }

    @Override // d0b
    public final int b(int i) {
        return -1;
    }

    @Override // d0b
    public final int c() {
        return this.f;
    }

    @Override // d0b
    public final int e() {
        return this.e.size();
    }

    public final boolean f() {
        return !this.z && !o() && gg7.w1(this.a).r4.s.f && gg7.w1(this.a).r4.D0.f;
    }

    public final boolean g() {
        return !"hidden".equals(us.c(gg7.w1(this.a).r4.u));
    }

    @Override // d0b
    public final Object get(int i) {
        return this.e.get(i);
    }

    public final boolean h() {
        return !"hidden".equals(us.c(gg7.w1(this.a).r4.v));
    }

    public final void i() {
        this.D++;
        if (this.C >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.C, true);
            this.C = -1;
        }
        this.A = false;
    }

    @Override // d0b
    public final int indexOf(Object obj) {
        return this.e.indexOf(obj);
    }

    public final void j() {
        us usVar = gg7.w1(this.a).r4;
        this.u = "default".equals(us.c(usVar.u));
        this.v = "default".equals(us.c(usVar.v)) && h();
        boolean f = f();
        this.w = f;
        if (this.u || this.v || f) {
            return;
        }
        this.u = g();
        this.v = h();
    }

    public final void k(ArrayList arrayList, boolean z) {
        if (z) {
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                long longValue = ((Long) it.next()).longValue();
                lwc lwcVar = new lwc();
                lwcVar.document_id = longValue;
                arrayList.add(lwcVar);
            }
        }
        Iterator it2 = this.n.iterator();
        while (it2.hasNext()) {
            int intValue = ((Integer) it2.next()).intValue();
            kwc kwcVar = new kwc();
            kwcVar.backdrop_id = intValue;
            arrayList.add(kwcVar);
        }
        Iterator it3 = this.o.iterator();
        while (it3.hasNext()) {
            long longValue2 = ((Long) it3.next()).longValue();
            mwc mwcVar = new mwc();
            mwcVar.document_id = longValue2;
            arrayList.add(mwcVar);
        }
    }

    public final long m() {
        ArrayList arrayList = this.b;
        if (arrayList.size() == 1) {
            return ((Long) arrayList.get(0)).longValue();
        }
        return 0L;
    }

    public final boolean n() {
        return this.b.size() != 1;
    }

    public final boolean o() {
        return n() || !TextUtils.isEmpty(this.c) || this.s == jh9.c;
    }

    public final boolean p() {
        if (!this.u) {
            return false;
        }
        if (this.v && h()) {
            return false;
        }
        return (this.w && f()) ? false : true;
    }

    public final void q() {
        if (o()) {
            if (this.u && g()) {
                return;
            }
            if (this.v && h()) {
                return;
            }
            this.u = g();
            this.v = h();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x022b, code lost:
    
        if (r20.o.isEmpty() == false) goto L125;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(boolean z) {
        int i;
        rhe rheVar;
        if (this.A) {
            return;
        }
        if (z || !this.B) {
            boolean z2 = this.z;
            ArrayList arrayList = this.e;
            if (!z2 && !this.y && ((!this.u || !g()) && ((!this.v || !h()) && (!this.w || !f())))) {
                boolean z3 = (this.B && arrayList.isEmpty() && this.f == 0) ? false : true;
                this.B = true;
                this.t = null;
                arrayList.clear();
                this.f = 0;
                this.g = 0;
                this.x = 0;
                this.p.clear();
                this.q.clear();
                this.r.clear();
                if (!z3 || this.d == null) {
                    return;
                }
                pm.h3(new nv8(this, (byte) 27));
                return;
            }
            boolean z4 = (!o() || this.z || this.y) ? false : true;
            ArrayList arrayList2 = this.b;
            long longValue = z4 ? 0L : ((Long) arrayList2.get(0)).longValue();
            ArrayList arrayList3 = new ArrayList();
            long[] jArr = {longValue, m()};
            int i2 = 0;
            while (true) {
                i = this.a;
                if (i2 >= 2) {
                    break;
                }
                long j = jArr[i2];
                if (!l(i).containsKey(Long.valueOf(j)) && !arrayList3.contains(Long.valueOf(j))) {
                    arrayList3.add(Long.valueOf(j));
                }
                i2++;
            }
            if (!arrayList3.isEmpty()) {
                this.A = true;
                f84 f84Var = new f84((Object) this, this.D, z, (byte) 3);
                wi7 c0 = wi7.c0(i);
                c0.a.b(new l76(arrayList3, c0, i, f84Var));
                return;
            }
            this.A = true;
            String str = this.t;
            if (str == null) {
                str = "";
            }
            z();
            if (z4) {
                long m = m();
                if (m != 0 && l(i).get(Long.valueOf(m)) == null && this.l != m) {
                    this.l = m;
                    rhe rheVar2 = new rhe();
                    rheVar2.gift_id = m;
                    rheVar2.offset = "";
                    rheVar2.limit = 1;
                    rheVar2.flags |= 1;
                    y(rheVar2);
                    ConnectionsManager.getInstance(i).sendRequest(rheVar2, new hv2(this, m, (byte) 4));
                }
            }
            ih9 ih9Var = (ih9) l(i).get(Long.valueOf(longValue));
            long j2 = ih9Var == null ? 0L : ih9Var.a;
            jh9 jh9Var = jh9.b;
            jh9 jh9Var2 = jh9.e;
            int i3 = 15;
            jh9 jh9Var3 = jh9.c;
            if (z4) {
                she sheVar = new she();
                sheVar.gift_ids = new ArrayList<>();
                sheVar.attributes = new ArrayList<>();
                sheVar.gift_ids.addAll(arrayList2);
                sheVar.query = this.c;
                sheVar.offset = str;
                if (arrayList.isEmpty() && !TextUtils.isEmpty(str)) {
                    i3 = 60;
                }
                sheVar.limit = i3;
                sheVar.stars_only = this.u && g();
                sheVar.ton_only = this.v && h();
                jh9 jh9Var4 = this.s;
                sheVar.sort_by_num = jh9Var4 == jh9Var2;
                sheVar.sort_by_price = jh9Var4 == jh9Var || jh9Var4 == jh9Var3;
                sheVar.sort_desc = jh9Var4 == jh9Var3;
                sheVar.flags |= 1;
                sheVar.attributes_hash = j2;
                k(sheVar.attributes, !n());
                rheVar = sheVar;
            } else {
                rhe rheVar3 = new rhe();
                rheVar3.gift_id = ((Long) arrayList2.get(0)).longValue();
                rheVar3.offset = str;
                rheVar3.limit = 15;
                rheVar3.for_craft = this.z;
                y(rheVar3);
                jh9 jh9Var5 = this.s;
                rheVar3.sort_by_num = jh9Var5 == jh9Var2;
                rheVar3.sort_by_price = jh9Var5 == jh9Var || jh9Var5 == jh9Var3;
                rheVar3.flags |= 1;
                rheVar3.attributes_hash = j2;
                if (this.m.isEmpty() && this.n.isEmpty()) {
                    rheVar = rheVar3;
                }
                rheVar3.flags |= 8;
                k(rheVar3.attributes, true);
                rheVar = rheVar3;
            }
            this.C = ConnectionsManager.getInstance(i).sendRequest(rheVar, new ai((Object) this, this.D, (Object) str, longValue, (byte) 6));
        }
    }

    public final void s() {
        boolean z = this.E;
        this.F = z;
        if (z) {
            return;
        }
        i();
        this.t = null;
        this.e.clear();
        r(true);
        yjf yjfVar = this.d;
        if (yjfVar != null) {
            yjfVar.a(Boolean.TRUE);
        }
    }

    public final void t(nxc nxcVar) {
        ArrayList arrayList;
        String str;
        if (nxcVar != null) {
            int i = 0;
            while (true) {
                arrayList = this.e;
                if (i >= arrayList.size()) {
                    return;
                }
                nxc nxcVar2 = (nxc) arrayList.get(i);
                if (nxcVar2 == nxcVar || ((str = nxcVar2.slug) != null && str.equals(nxcVar.slug))) {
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
            yjf yjfVar = this.d;
            if (yjfVar != null) {
                yjfVar.a(Boolean.FALSE);
            }
        }
    }

    public final void u(ArrayList arrayList) {
        ArrayList arrayList2 = this.b;
        if (arrayList.equals(arrayList2)) {
            return;
        }
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.m.clear();
        this.n.clear();
        this.o.clear();
        z();
        q();
        s();
    }

    public final void v(boolean z, boolean z2, boolean z3) {
        boolean z4 = false;
        boolean z5 = z && g();
        if (z2 && h()) {
            z4 = true;
        }
        if (z5 || z4 || (z3 && f())) {
            if (!f()) {
                z3 = this.w;
            }
            if (this.u == z5 && this.v == z4 && this.w == z3) {
                return;
            }
            this.u = z5;
            this.v = z4;
            this.w = z3;
            s();
        }
    }

    public final void w(String str) {
        String trim = str == null ? null : str.trim();
        String str2 = TextUtils.isEmpty(trim) ? null : trim;
        if (TextUtils.equals(this.c, str2)) {
            return;
        }
        this.c = str2;
        q();
        s();
    }

    public final void x(jh9 jh9Var) {
        if (this.s != jh9Var) {
            this.s = jh9Var;
            q();
            s();
        }
    }

    public final void y(rhe rheVar) {
        if (this.z || this.y) {
            return;
        }
        boolean z = false;
        rheVar.stars_only = this.u && g();
        rheVar.ton_only = this.v && h();
        if (this.w && f()) {
            z = true;
        }
        rheVar.fragment_only = z;
    }

    public final void z() {
        ih9 ih9Var = (ih9) l(this.a).get(Long.valueOf(m()));
        if (this.k != ih9Var) {
            this.k = ih9Var;
            ArrayList arrayList = this.h;
            arrayList.clear();
            ArrayList arrayList2 = this.i;
            arrayList2.clear();
            ArrayList arrayList3 = this.j;
            arrayList3.clear();
            if (ih9Var != null) {
                arrayList.addAll(ih9Var.b);
                arrayList2.addAll(ih9Var.c);
                arrayList3.addAll(ih9Var.d);
            }
        }
    }

    @Override // d0b
    public final void d() {
    }
}
