// default package

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dl9 implements g5b {
    public static final jo4[] F = new jo4[4];
    public static final boolean[] G = new boolean[4];
    public boolean A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public final int a;
    public final ArrayList b;
    public String c;
    public final d8f d;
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
    public cl9 r;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean x;
    public boolean y;
    public boolean z;

    public dl9(int i, long j, d8f d8fVar) {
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
        this.r = cl9.b;
        this.A = false;
        this.B = -1;
        this.a = i;
        arrayList.add(Long.valueOf(j));
        this.d = d8fVar;
        j();
        for (int size = ol9.V.size() - 1; size >= 0; size--) {
            ArrayList arrayList2 = ol9.V;
            if (((WeakReference) arrayList2.get(size)).get() == null) {
                arrayList2.remove(size);
            }
        }
        ol9.V.add(new WeakReference(this));
    }

    @Override // g5b
    public final void a() {
        q(false);
    }

    @Override // g5b
    public final int b(int i) {
        return -1;
    }

    @Override // g5b
    public final int c() {
        return this.f;
    }

    @Override // g5b
    public final int e() {
        return this.e.size();
    }

    public final boolean f() {
        return !this.y && !n() && gj7.w1(this.a).r4.s.f && gj7.w1(this.a).r4.C0.f;
    }

    public final boolean g() {
        return !"hidden".equals(ss.c(gj7.w1(this.a).r4.u));
    }

    @Override // g5b
    public final Object get(int i) {
        return this.e.get(i);
    }

    public final boolean h() {
        return !"hidden".equals(ss.c(gj7.w1(this.a).r4.v));
    }

    public final void i() {
        this.C++;
        if (this.B >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.B, true);
            this.B = -1;
        }
        this.z = false;
    }

    @Override // g5b
    public final int indexOf(Object obj) {
        return this.e.indexOf(obj);
    }

    public final void j() {
        ss ssVar = gj7.w1(this.a).r4;
        this.t = "default".equals(ss.c(ssVar.u));
        this.u = "default".equals(ss.c(ssVar.v)) && h();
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
                    tpc tpcVar = (tpc) obj;
                    if (!hashSet.contains(Long.valueOf(tpcVar.document.id))) {
                        jpc jpcVar = new jpc();
                        jpcVar.document_id = tpcVar.document.id;
                        arrayList.add(jpcVar);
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
                rpc rpcVar = (rpc) obj2;
                if (!hashSet2.contains(Integer.valueOf(rpcVar.backdrop_id))) {
                    ipc ipcVar = new ipc();
                    ipcVar.backdrop_id = rpcVar.backdrop_id;
                    arrayList.add(ipcVar);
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
            xpc xpcVar = (xpc) obj3;
            if (!hashSet3.contains(Long.valueOf(xpcVar.document.id))) {
                kpc kpcVar = new kpc();
                kpcVar.document_id = xpcVar.document.id;
                arrayList.add(kpcVar);
            }
        }
    }

    public final boolean m() {
        return this.b.size() != 1;
    }

    public final boolean n() {
        return m() || !TextUtils.isEmpty(this.c) || this.r == cl9.c;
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

    /* JADX WARN: Code restructure failed: missing block: B:148:0x024e, code lost:
    
        if (r17.n.isEmpty() == false) goto L153;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(boolean z) {
        t5e t5eVar;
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
                nm.h3(new qy8(this, (byte) 28));
                return;
            }
            ArrayList arrayList2 = this.b;
            boolean isEmpty = arrayList2.isEmpty();
            int i = this.a;
            if (isEmpty && !G[i]) {
                this.z = true;
                fa4 fa4Var = new fa4((Object) this, this.C, z, (byte) 3);
                xl7 b0 = xl7.b0(i);
                b0.a.b(new wz8((Object) b0, i, (Object) fa4Var, (byte) 6));
                return;
            }
            this.z = true;
            String str = this.s;
            if (str == null) {
                str = "";
            }
            jo4 jo4Var = F[i];
            ArrayList arrayList3 = this.h;
            ArrayList arrayList4 = this.i;
            ArrayList arrayList5 = this.j;
            if (jo4Var != null && arrayList2.isEmpty() && this.k == 0 && arrayList3.isEmpty() && arrayList4.isEmpty() && arrayList5.isEmpty()) {
                arrayList3.addAll((ArrayList) jo4Var.c);
                arrayList4.addAll((ArrayList) jo4Var.d);
                arrayList5.addAll((ArrayList) jo4Var.b);
                this.k = jo4Var.a;
            }
            boolean n = n();
            cl9 cl9Var = cl9.b;
            cl9 cl9Var2 = cl9.e;
            cl9 cl9Var3 = cl9.c;
            if (!n || this.y || this.x) {
                t5e t5eVar2 = new t5e();
                t5eVar2.attributes = new ArrayList<>();
                t5eVar2.gift_id = ((Long) arrayList2.get(0)).longValue();
                t5eVar2.offset = str;
                t5eVar2.limit = 15;
                boolean z4 = this.y;
                t5eVar2.for_craft = z4;
                if (!z4 && !this.x) {
                    t5eVar2.stars_only = this.t && g();
                    t5eVar2.ton_only = this.u && h();
                    t5eVar2.fragment_only = this.v && f();
                }
                cl9 cl9Var4 = this.r;
                t5eVar2.sort_by_num = cl9Var4 == cl9Var2;
                t5eVar2.sort_by_price = cl9Var4 == cl9Var || cl9Var4 == cl9Var3;
                long j = this.k;
                if (j != 0) {
                    t5eVar2.flags |= 1;
                    t5eVar2.attributes_hash = j;
                } else if (arrayList3.isEmpty() && arrayList4.isEmpty() && arrayList5.isEmpty()) {
                    t5eVar2.flags |= 1;
                    t5eVar2.attributes_hash = 0L;
                }
                if (this.l.isEmpty() && this.m.isEmpty()) {
                    t5eVar = t5eVar2;
                }
                t5eVar2.flags |= 8;
                l(t5eVar2.attributes, true);
                t5eVar = t5eVar2;
            } else {
                u5e u5eVar = new u5e();
                u5eVar.gift_ids = new ArrayList<>();
                u5eVar.attributes = new ArrayList<>();
                u5eVar.gift_ids.addAll(arrayList2);
                u5eVar.query = this.c;
                u5eVar.offset = str;
                u5eVar.limit = (!arrayList.isEmpty() || TextUtils.isEmpty(str)) ? 15 : 60;
                u5eVar.stars_only = this.t && g();
                u5eVar.ton_only = this.u && h();
                cl9 cl9Var5 = this.r;
                u5eVar.sort_by_num = cl9Var5 == cl9Var2;
                u5eVar.sort_by_price = cl9Var5 == cl9Var || cl9Var5 == cl9Var3;
                u5eVar.sort_desc = cl9Var5 == cl9Var3;
                long j2 = this.k;
                if (j2 != 0) {
                    u5eVar.flags |= 1;
                    u5eVar.attributes_hash = j2;
                } else if (arrayList3.isEmpty() && arrayList4.isEmpty() && arrayList5.isEmpty()) {
                    u5eVar.flags |= 1;
                    u5eVar.attributes_hash = 0L;
                }
                l(u5eVar.attributes, !m());
                t5eVar = u5eVar;
            }
            this.B = ConnectionsManager.getInstance(i).sendRequest(t5eVar, new uh7((Object) this, this.C, (Object) str, (byte) 12));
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
        d8f d8fVar = this.d;
        if (d8fVar != null) {
            d8fVar.a(Boolean.TRUE);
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
            d8f d8fVar = this.d;
            if (d8fVar != null) {
                d8fVar.a(Boolean.FALSE);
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

    public final void w(cl9 cl9Var) {
        if (this.r != cl9Var) {
            this.r = cl9Var;
            p();
            r();
        }
    }

    @Override // g5b
    public final void d() {
    }
}
