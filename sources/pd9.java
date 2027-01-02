// default package

import android.text.TextUtils;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pd9 implements fva {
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
    public final xjf d;
    public final ArrayList e;
    public int f;
    public int g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public nd9 k;
    public long l;
    public final HashSet m;
    public final HashSet n;
    public final HashSet o;
    public final HashMap p;
    public final HashMap q;
    public final HashMap r;
    public od9 s;
    public String t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public boolean y;
    public boolean z;

    public pd9(int i, long j, xjf xjfVar) {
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
        this.s = od9.b;
        this.B = false;
        this.C = -1;
        this.a = i;
        arrayList.add(Long.valueOf(j));
        this.d = xjfVar;
        j();
        for (int size = zd9.T.size() - 1; size >= 0; size--) {
            ArrayList arrayList2 = zd9.T;
            if (((WeakReference) arrayList2.get(size)).get() == null) {
                arrayList2.remove(size);
            }
        }
        zd9.T.add(new WeakReference(this));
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

    @Override // fva
    public final void a() {
        r(false);
    }

    @Override // fva
    public final int b(int i) {
        return -1;
    }

    @Override // fva
    public final int c() {
        return this.f;
    }

    @Override // fva
    public final int e() {
        return this.e.size();
    }

    public final boolean f() {
        return !this.z && !o() && rd7.w1(this.a).r4.s.f && rd7.w1(this.a).r4.D0.f;
    }

    public final boolean g() {
        return !"hidden".equals(us.c(rd7.w1(this.a).r4.u));
    }

    @Override // fva
    public final Object get(int i) {
        return this.e.get(i);
    }

    public final boolean h() {
        return !"hidden".equals(us.c(rd7.w1(this.a).r4.v));
    }

    public final void i() {
        this.D++;
        if (this.C >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.C, true);
            this.C = -1;
        }
        this.A = false;
    }

    @Override // fva
    public final int indexOf(Object obj) {
        return this.e.indexOf(obj);
    }

    public final void j() {
        us usVar = rd7.w1(this.a).r4;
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
                iwc iwcVar = new iwc();
                iwcVar.document_id = longValue;
                arrayList.add(iwcVar);
            }
        }
        Iterator it2 = this.n.iterator();
        while (it2.hasNext()) {
            int intValue = ((Integer) it2.next()).intValue();
            hwc hwcVar = new hwc();
            hwcVar.backdrop_id = intValue;
            arrayList.add(hwcVar);
        }
        Iterator it3 = this.o.iterator();
        while (it3.hasNext()) {
            long longValue2 = ((Long) it3.next()).longValue();
            jwc jwcVar = new jwc();
            jwcVar.document_id = longValue2;
            arrayList.add(jwcVar);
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
        return n() || !TextUtils.isEmpty(this.c) || this.s == od9.c;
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
        zhe zheVar;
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
                pm.h3(new xs8(this, (byte) 26));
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
                n64 n64Var = new n64((Object) this, this.D, z, (byte) 3);
                hg7 c0 = hg7.c0(i);
                c0.a.b(new g56(arrayList3, c0, i, n64Var));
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
                    zhe zheVar2 = new zhe();
                    zheVar2.gift_id = m;
                    zheVar2.offset = "";
                    zheVar2.limit = 1;
                    zheVar2.flags |= 1;
                    y(zheVar2);
                    ConnectionsManager.getInstance(i).sendRequest(zheVar2, new ju2(this, m, (byte) 4));
                }
            }
            nd9 nd9Var = (nd9) l(i).get(Long.valueOf(longValue));
            long j2 = nd9Var == null ? 0L : nd9Var.a;
            od9 od9Var = od9.b;
            od9 od9Var2 = od9.e;
            int i3 = 15;
            od9 od9Var3 = od9.c;
            if (z4) {
                aie aieVar = new aie();
                aieVar.gift_ids = new ArrayList<>();
                aieVar.attributes = new ArrayList<>();
                aieVar.gift_ids.addAll(arrayList2);
                aieVar.query = this.c;
                aieVar.offset = str;
                if (arrayList.isEmpty() && !TextUtils.isEmpty(str)) {
                    i3 = 60;
                }
                aieVar.limit = i3;
                aieVar.stars_only = this.u && g();
                aieVar.ton_only = this.v && h();
                od9 od9Var4 = this.s;
                aieVar.sort_by_num = od9Var4 == od9Var2;
                aieVar.sort_by_price = od9Var4 == od9Var || od9Var4 == od9Var3;
                aieVar.sort_desc = od9Var4 == od9Var3;
                aieVar.flags |= 1;
                aieVar.attributes_hash = j2;
                k(aieVar.attributes, !n());
                zheVar = aieVar;
            } else {
                zhe zheVar3 = new zhe();
                zheVar3.gift_id = ((Long) arrayList2.get(0)).longValue();
                zheVar3.offset = str;
                zheVar3.limit = 15;
                zheVar3.for_craft = this.z;
                y(zheVar3);
                od9 od9Var5 = this.s;
                zheVar3.sort_by_num = od9Var5 == od9Var2;
                zheVar3.sort_by_price = od9Var5 == od9Var || od9Var5 == od9Var3;
                zheVar3.flags |= 1;
                zheVar3.attributes_hash = j2;
                if (this.m.isEmpty() && this.n.isEmpty()) {
                    zheVar = zheVar3;
                }
                zheVar3.flags |= 8;
                k(zheVar3.attributes, true);
                zheVar = zheVar3;
            }
            this.C = ConnectionsManager.getInstance(i).sendRequest(zheVar, new bi((Object) this, this.D, (Object) str, longValue, (byte) 6));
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
        xjf xjfVar = this.d;
        if (xjfVar != null) {
            xjfVar.a(Boolean.TRUE);
        }
    }

    public final void t(kxc kxcVar) {
        ArrayList arrayList;
        String str;
        if (kxcVar != null) {
            int i = 0;
            while (true) {
                arrayList = this.e;
                if (i >= arrayList.size()) {
                    return;
                }
                kxc kxcVar2 = (kxc) arrayList.get(i);
                if (kxcVar2 == kxcVar || ((str = kxcVar2.slug) != null && str.equals(kxcVar.slug))) {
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
            xjf xjfVar = this.d;
            if (xjfVar != null) {
                xjfVar.a(Boolean.FALSE);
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

    public final void x(od9 od9Var) {
        if (this.s != od9Var) {
            this.s = od9Var;
            q();
            s();
        }
    }

    public final void y(zhe zheVar) {
        if (this.z || this.y) {
            return;
        }
        boolean z = false;
        zheVar.stars_only = this.u && g();
        zheVar.ton_only = this.v && h();
        if (this.w && f()) {
            z = true;
        }
        zheVar.fragment_only = z;
    }

    public final void z() {
        nd9 nd9Var = (nd9) l(this.a).get(Long.valueOf(m()));
        if (this.k != nd9Var) {
            this.k = nd9Var;
            ArrayList arrayList = this.h;
            arrayList.clear();
            ArrayList arrayList2 = this.i;
            arrayList2.clear();
            ArrayList arrayList3 = this.j;
            arrayList3.clear();
            if (nd9Var != null) {
                arrayList.addAll(nd9Var.b);
                arrayList2.addAll(nd9Var.c);
                arrayList3.addAll(nd9Var.d);
            }
        }
    }

    @Override // fva
    public final void d() {
    }
}
