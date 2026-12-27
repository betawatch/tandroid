// default package

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t5e implements kz {
    public final int a;
    public final k14 b;
    public final uv2 c;
    public final m5e d;
    public final tfh e;
    public final oj3 f;
    public final iq2 g;
    public final LogSessionId h;
    public long i;
    public final /* synthetic */ u5e j;

    public t5e(u5e u5eVar, int i, uv2 uv2Var, m5e m5eVar, tfh tfhVar, oj3 oj3Var, iq2 iq2Var, LogSessionId logSessionId) {
        this.j = u5eVar;
        this.a = i;
        this.b = (k14) ((l14) uv2Var.b.get(i)).a.get(0);
        this.c = uv2Var;
        this.d = m5eVar;
        this.e = tfhVar;
        this.f = oj3Var;
        this.g = iq2Var;
        this.h = logSessionId;
    }

    @Override // kz
    public final void a(pe4 pe4Var) {
        this.j.c(pe4Var);
    }

    public final void b(bx4 bx4Var) {
        bx4 bx4Var2;
        long j;
        int i;
        boolean z;
        String str = bx4Var.t;
        int b = j8h.b(str);
        u5e u5eVar = this.j;
        fa7 fa7Var = u5eVar.d;
        e4f e4fVar = u5eVar.l;
        v2h.q(((q9a) ((SparseArray) e4fVar.c).get(b)) == null);
        SparseArray sparseArray = ((r5e) ((ArrayList) e4fVar.b).get(this.a)).a;
        String str2 = ufe.a;
        v2h.q(sparseArray.indexOfKey(b) >= 0);
        bx4 bx4Var3 = (bx4) sparseArray.get(b);
        boolean i2 = ht7.i(str);
        iq2 iq2Var = this.g;
        uv2 uv2Var = this.c;
        if (i2) {
            e4fVar.M(1, new i60(bx4Var3, bx4Var, this.d, this.b, uv2Var.d.a, this.e, fa7Var, u5eVar.n, iq2Var, this.h));
            return;
        }
        if (ht7.m(str)) {
            boolean z2 = this.d.d == 1;
            kq2 kq2Var = bx4Var3.L;
            if (kq2Var == null || !kq2Var.f()) {
                kq2Var = kq2.h;
            }
            if (z2 && kq2.h(kq2Var)) {
                kq2Var = kq2.h;
            }
            ax4 a = bx4Var3.a();
            a.K = kq2Var;
            bx4Var2 = new bx4(a);
        } else {
            if (!ht7.k(str)) {
                throw pe4.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
            }
            ax4 a2 = bx4Var.a();
            kq2 kq2Var2 = bx4Var.L;
            if (kq2Var2 == null || !kq2Var2.f()) {
                kq2Var2 = kq2.h;
            }
            a2.K = kq2Var2;
            bx4Var2 = new bx4(a2);
        }
        Context context = u5eVar.a;
        nch nchVar = uv2Var.c;
        r06 r06Var = uv2Var.d.b;
        jx7 jx7Var = u5eVar.n;
        tjd tjdVar = new tjd((Object) this, (byte) 11);
        bx4 bx4Var4 = bx4Var2;
        long j2 = u5eVar.g;
        ArrayList arrayList = (ArrayList) e4fVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((r5e) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z = true;
                e4fVar.M(i, new qke(context, bx4Var4, this.d, nchVar, r06Var, this.f, fa7Var, jx7Var, tjdVar, iq2Var, j, z, u5eVar.t, this.h));
            }
        }
        z = false;
        e4fVar.M(i, new qke(context, bx4Var4, this.d, nchVar, r06Var, this.f, fa7Var, jx7Var, tjdVar, iq2Var, j, z, u5eVar.t, this.h));
    }

    @Override // kz
    public final void c(int i) {
        if (i <= 0) {
            a(pe4.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            e4f e4fVar = this.j.l;
            ((r5e) ((ArrayList) e4fVar.b).get(this.a)).b = i;
        }
    }

    @Override // kz
    public final n9a d(bx4 bx4Var) {
        synchronized (this.j.k) {
            if (!this.j.l.x()) {
                return null;
            }
            final int b = j8h.b(bx4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            v2h.q(sparseBooleanArray.indexOfKey(b) >= 0);
            if (sparseBooleanArray.get(b)) {
                e4f e4fVar = this.j.l;
                ArrayList arrayList = (ArrayList) e4fVar.b;
                v2h.p("Primary track can only be queried after all tracks are added.", e4fVar.x());
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        i = -1;
                        break;
                    }
                    if (((r5e) arrayList.get(i)).a.indexOfKey(b) >= 0) {
                        break;
                    }
                    i++;
                }
                if (i == this.a) {
                    b(bx4Var);
                }
            } else {
                e(b);
            }
            q9a q9aVar = (q9a) ((SparseArray) this.j.l.c).get(b);
            if (q9aVar == null) {
                return null;
            }
            final jh5 j = q9aVar.j(this.b, bx4Var, this.a);
            n78 n78Var = new n78() { // from class: s5e
                @Override // n78
                public final void c(k14 k14Var, long j2, bx4 bx4Var2, boolean z) {
                    t5e t5eVar = t5e.this;
                    int i2 = b;
                    jh5 jh5Var = j;
                    u5e u5eVar = t5eVar.j;
                    if (u5eVar.c) {
                        synchronized (u5eVar.k) {
                            if (((r5e) ((ArrayList) t5eVar.j.l.b).get(t5eVar.a)).a.size() <= 1 || i2 != 2) {
                                ((l14) t5eVar.c.b.get(t5eVar.a)).getClass();
                                v2h.p("MediaItem duration required for sequence looping could not be extracted.", j2 != -9223372036854775807L);
                                t5eVar.i += j2;
                                synchronized (t5eVar.j.p) {
                                    if (z) {
                                        t5eVar.j.x--;
                                    }
                                    u5e u5eVar2 = t5eVar.j;
                                    boolean z2 = u5eVar2.x == 0;
                                    long j3 = t5eVar.i;
                                    long j4 = u5eVar2.w;
                                    if (j3 > j4 || z2) {
                                        u5eVar2.w = Math.max(j3, j4);
                                        for (int i3 = 0; i3 < t5eVar.j.j.size(); i3++) {
                                            ((ppa) t5eVar.j.j.get(i3)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    jh5Var.c(k14Var, j2, bx4Var2, z);
                }
            };
            HashMap hashMap = ((ppa) this.j.j.get(this.a)).h;
            v2h.f(b == 1 || b == 2);
            v2h.f(hashMap.get(Integer.valueOf(b)) == null);
            hashMap.put(Integer.valueOf(b), n78Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = ufe.a;
            sparseIntArray.put(b, sparseIntArray.indexOfKey(b) >= 0 ? sparseIntArray.get(b) + 1 : 1);
            e4f e4fVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) e4fVar2.b;
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (((r5e) arrayList2.get(i3)).a.indexOfKey(b) >= 0) {
                    i2++;
                }
            }
            if (((SparseIntArray) e4fVar2.e).get(b) == i2) {
                this.j.e();
                this.j.i.c(2, q9aVar).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        u5e u5eVar = this.j;
        e4f e4fVar = u5eVar.l;
        v2h.q(((q9a) ((SparseArray) e4fVar.c).get(i)) == null);
        r06 r06Var = this.c.b;
        int i2 = this.a;
        v2h.e("Gaps can not be transmuxed.", !((l14) r06Var.get(i2)).a());
        SparseArray sparseArray = ((r5e) ((ArrayList) e4fVar.b).get(i2)).a;
        String str = ufe.a;
        v2h.q(sparseArray.indexOfKey(i) >= 0);
        e4fVar.M(i, new ea4((bx4) sparseArray.get(i), this.d, u5eVar.n, this.g, u5eVar.g));
    }

    @Override // kz
    public final boolean g(int i, bx4 bx4Var) {
        boolean h;
        int b = j8h.b(bx4Var.t);
        synchronized (this.j.k) {
            e4f e4fVar = this.j.l;
            int i2 = this.a;
            e4fVar.getClass();
            int b2 = j8h.b(bx4Var.t);
            SparseArray sparseArray = ((r5e) ((ArrayList) e4fVar.b).get(i2)).a;
            v2h.q(!(sparseArray.indexOfKey(b2) >= 0));
            sparseArray.put(b2, bx4Var);
            if (this.j.l.x()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((r5e) arrayList.get(i5)).a;
                    if (sparseArray2.indexOfKey(1) >= 0) {
                        i3 = 1;
                    }
                    if (sparseArray2.indexOfKey(2) >= 0) {
                        i4 = 1;
                    }
                }
                int i6 = i3 + i4;
                jx7 jx7Var = this.j.n;
                if (jx7Var.m != 2) {
                    v2h.p("The track count cannot be changed after adding track formats.", jx7Var.d.size() == 0);
                    jx7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, bx4Var);
            if (!h && j8h.b(bx4Var.t) == 2) {
                jx7 jx7Var2 = this.j.n;
                float c = j8h.c(bx4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    v2h.p("The additional rotation cannot be changed after adding track formats.", jx7Var2.d.size() == 0 || jx7Var2.r == round);
                    jx7Var2.r = round;
                }
            }
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                v2h.q(h == sparseBooleanArray.get(b));
            } else {
                sparseBooleanArray.put(b, h);
            }
        }
        return h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0139, code lost:
    
        if (r9.g == false) goto L76;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i, bx4 bx4Var) {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        u5e u5eVar = this.j;
        boolean z4 = u5eVar.u;
        fa7 fa7Var = u5eVar.d;
        boolean z5 = true;
        boolean z6 = (i & 1) != 0;
        int b = j8h.b(bx4Var.t);
        if (!z6) {
            return true;
        }
        m5e m5eVar = this.d;
        int i2 = this.a;
        uv2 uv2Var = this.c;
        if (b == 1) {
            jx7 jx7Var = u5eVar.n;
            r06 r06Var = uv2Var.b;
            if (r06Var.size() > 1 || ((l14) r06Var.get(i2)).a.d > 1) {
                return true;
            }
            r06 r06Var2 = uv2Var.b;
            int i3 = 0;
            while (true) {
                if (i3 >= r06Var2.size()) {
                    z3 = false;
                    break;
                }
                if (((l14) r06Var2.get(i3)).a()) {
                    z3 = true;
                    break;
                }
                i3++;
            }
            if (z3 || fa7Var.d()) {
                return true;
            }
            String str2 = m5eVar.b;
            if (str2 != null && !str2.equals(bx4Var.t)) {
                return true;
            }
            if ((m5eVar.b == null && !jx7Var.d(bx4Var.t)) || !((k14) ((l14) r06Var.get(i2)).a.get(0)).f.a.isEmpty() || !uv2Var.d.a.isEmpty()) {
                return true;
            }
        } else if (b == 2) {
            jx7 jx7Var2 = u5eVar.n;
            r06 r06Var3 = uv2Var.b;
            if (r06Var3.size() > 1 || ((l14) r06Var3.get(i2)).a.d > 1) {
                z = !uv2Var.e;
            } else {
                if (!fa7Var.c() && m5eVar.d == 0 && (((str = m5eVar.c) == null || str.equals(bx4Var.t) || str.equals(b07.c(bx4Var))) && ((str != null || jx7Var2.d(bx4Var.t) || jx7Var2.d(b07.c(bx4Var))) && bx4Var.I == 1.0f))) {
                    k14 k14Var = (k14) ((l14) r06Var3.get(i2)).a.get(0);
                    p06 p06Var = new p06(4);
                    p06Var.d(k14Var.f.b);
                    p06Var.d(uv2Var.d.b);
                    up9 g = p06Var.g();
                    if (g.isEmpty() || j8h.c(bx4Var, g) != -1.0f) {
                        z = false;
                    }
                }
                z = true;
            }
            if (!z) {
                x57 x57Var = this.b.a;
                if (!z4) {
                    n57 n57Var = x57Var.e;
                    if (n57Var.a > 0) {
                    }
                }
                z2 = false;
                if (z4 && z2) {
                    z5 = false;
                }
                v2h.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", bx4Var);
                return z2;
            }
            z2 = true;
            if (z4) {
                z5 = false;
            }
            v2h.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", bx4Var);
            return z2;
        }
        return false;
    }

    @Override // kz
    public final void f(long j) {
    }
}
