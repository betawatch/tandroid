// default package

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class f7e implements kz {
    public final int a;
    public final l14 b;
    public final vv2 c;
    public final y6e d;
    public final ihh e;
    public final pj3 f;
    public final jq2 g;
    public final LogSessionId h;
    public long i;
    public final /* synthetic */ g7e j;

    public f7e(g7e g7eVar, int i, vv2 vv2Var, y6e y6eVar, ihh ihhVar, pj3 pj3Var, jq2 jq2Var, LogSessionId logSessionId) {
        this.j = g7eVar;
        this.a = i;
        this.b = (l14) ((m14) vv2Var.b.get(i)).a.get(0);
        this.c = vv2Var;
        this.d = y6eVar;
        this.e = ihhVar;
        this.f = pj3Var;
        this.g = jq2Var;
        this.h = logSessionId;
    }

    @Override // kz
    public final void a(qe4 qe4Var) {
        this.j.c(qe4Var);
    }

    public final void b(cx4 cx4Var) {
        cx4 cx4Var2;
        long j;
        int i;
        boolean z;
        String str = cx4Var.t;
        int b = x9h.b(str);
        g7e g7eVar = this.j;
        ta7 ta7Var = g7eVar.d;
        t5f t5fVar = g7eVar.l;
        i4h.q(((paa) ((SparseArray) t5fVar.c).get(b)) == null);
        SparseArray sparseArray = ((d7e) ((ArrayList) t5fVar.b).get(this.a)).a;
        String str2 = ghe.a;
        i4h.q(sparseArray.indexOfKey(b) >= 0);
        cx4 cx4Var3 = (cx4) sparseArray.get(b);
        boolean i2 = vt7.i(str);
        jq2 jq2Var = this.g;
        vv2 vv2Var = this.c;
        if (i2) {
            t5fVar.M(1, new i60(cx4Var3, cx4Var, this.d, this.b, vv2Var.d.a, this.e, ta7Var, g7eVar.n, jq2Var, this.h));
            return;
        }
        if (vt7.m(str)) {
            boolean z2 = this.d.d == 1;
            lq2 lq2Var = cx4Var3.L;
            if (lq2Var == null || !lq2Var.f()) {
                lq2Var = lq2.h;
            }
            if (z2 && lq2.h(lq2Var)) {
                lq2Var = lq2.h;
            }
            bx4 a = cx4Var3.a();
            a.K = lq2Var;
            cx4Var2 = new cx4(a);
        } else {
            if (!vt7.k(str)) {
                throw qe4.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
            }
            bx4 a2 = cx4Var.a();
            lq2 lq2Var2 = cx4Var.L;
            if (lq2Var2 == null || !lq2Var2.f()) {
                lq2Var2 = lq2.h;
            }
            a2.K = lq2Var2;
            cx4Var2 = new cx4(a2);
        }
        Context context = g7eVar.a;
        ceh cehVar = vv2Var.c;
        t06 t06Var = vv2Var.d.b;
        xx7 xx7Var = g7eVar.n;
        ryb rybVar = new ryb((Object) this, (byte) 13);
        cx4 cx4Var4 = cx4Var2;
        long j2 = g7eVar.g;
        ArrayList arrayList = (ArrayList) t5fVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((d7e) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z = true;
                t5fVar.M(i, new fme(context, cx4Var4, this.d, cehVar, t06Var, this.f, ta7Var, xx7Var, rybVar, jq2Var, j, z, g7eVar.t, this.h));
            }
        }
        z = false;
        t5fVar.M(i, new fme(context, cx4Var4, this.d, cehVar, t06Var, this.f, ta7Var, xx7Var, rybVar, jq2Var, j, z, g7eVar.t, this.h));
    }

    @Override // kz
    public final void c(int i) {
        if (i <= 0) {
            a(qe4.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            t5f t5fVar = this.j.l;
            ((d7e) ((ArrayList) t5fVar.b).get(this.a)).b = i;
        }
    }

    @Override // kz
    public final maa d(cx4 cx4Var) {
        synchronized (this.j.k) {
            if (!this.j.l.x()) {
                return null;
            }
            final int b = x9h.b(cx4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            i4h.q(sparseBooleanArray.indexOfKey(b) >= 0);
            if (sparseBooleanArray.get(b)) {
                t5f t5fVar = this.j.l;
                ArrayList arrayList = (ArrayList) t5fVar.b;
                i4h.p("Primary track can only be queried after all tracks are added.", t5fVar.x());
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        i = -1;
                        break;
                    }
                    if (((d7e) arrayList.get(i)).a.indexOfKey(b) >= 0) {
                        break;
                    }
                    i++;
                }
                if (i == this.a) {
                    b(cx4Var);
                }
            } else {
                e(b);
            }
            paa paaVar = (paa) ((SparseArray) this.j.l.c).get(b);
            if (paaVar == null) {
                return null;
            }
            final lh5 j = paaVar.j(this.b, cx4Var, this.a);
            k88 k88Var = new k88() { // from class: e7e
                @Override // k88
                public final void c(l14 l14Var, long j2, cx4 cx4Var2, boolean z) {
                    f7e f7eVar = f7e.this;
                    int i2 = b;
                    lh5 lh5Var = j;
                    g7e g7eVar = f7eVar.j;
                    if (g7eVar.c) {
                        synchronized (g7eVar.k) {
                            if (((d7e) ((ArrayList) f7eVar.j.l.b).get(f7eVar.a)).a.size() <= 1 || i2 != 2) {
                                ((m14) f7eVar.c.b.get(f7eVar.a)).getClass();
                                i4h.p("MediaItem duration required for sequence looping could not be extracted.", j2 != -9223372036854775807L);
                                f7eVar.i += j2;
                                synchronized (f7eVar.j.p) {
                                    if (z) {
                                        f7eVar.j.x--;
                                    }
                                    g7e g7eVar2 = f7eVar.j;
                                    boolean z2 = g7eVar2.x == 0;
                                    long j3 = f7eVar.i;
                                    long j4 = g7eVar2.w;
                                    if (j3 > j4 || z2) {
                                        g7eVar2.w = Math.max(j3, j4);
                                        for (int i3 = 0; i3 < f7eVar.j.j.size(); i3++) {
                                            ((oqa) f7eVar.j.j.get(i3)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    lh5Var.c(l14Var, j2, cx4Var2, z);
                }
            };
            HashMap hashMap = ((oqa) this.j.j.get(this.a)).h;
            i4h.f(b == 1 || b == 2);
            i4h.f(hashMap.get(Integer.valueOf(b)) == null);
            hashMap.put(Integer.valueOf(b), k88Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = ghe.a;
            sparseIntArray.put(b, sparseIntArray.indexOfKey(b) >= 0 ? sparseIntArray.get(b) + 1 : 1);
            t5f t5fVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) t5fVar2.b;
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (((d7e) arrayList2.get(i3)).a.indexOfKey(b) >= 0) {
                    i2++;
                }
            }
            if (((SparseIntArray) t5fVar2.e).get(b) == i2) {
                this.j.e();
                this.j.i.c(2, paaVar).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        g7e g7eVar = this.j;
        t5f t5fVar = g7eVar.l;
        i4h.q(((paa) ((SparseArray) t5fVar.c).get(i)) == null);
        t06 t06Var = this.c.b;
        int i2 = this.a;
        i4h.e("Gaps can not be transmuxed.", !((m14) t06Var.get(i2)).a());
        SparseArray sparseArray = ((d7e) ((ArrayList) t5fVar.b).get(i2)).a;
        String str = ghe.a;
        i4h.q(sparseArray.indexOfKey(i) >= 0);
        t5fVar.M(i, new fa4((cx4) sparseArray.get(i), this.d, g7eVar.n, this.g, g7eVar.g));
    }

    @Override // kz
    public final boolean g(int i, cx4 cx4Var) {
        boolean h;
        int b = x9h.b(cx4Var.t);
        synchronized (this.j.k) {
            t5f t5fVar = this.j.l;
            int i2 = this.a;
            t5fVar.getClass();
            int b2 = x9h.b(cx4Var.t);
            SparseArray sparseArray = ((d7e) ((ArrayList) t5fVar.b).get(i2)).a;
            i4h.q(!(sparseArray.indexOfKey(b2) >= 0));
            sparseArray.put(b2, cx4Var);
            if (this.j.l.x()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((d7e) arrayList.get(i5)).a;
                    if (sparseArray2.indexOfKey(1) >= 0) {
                        i3 = 1;
                    }
                    if (sparseArray2.indexOfKey(2) >= 0) {
                        i4 = 1;
                    }
                }
                int i6 = i3 + i4;
                xx7 xx7Var = this.j.n;
                if (xx7Var.m != 2) {
                    i4h.p("The track count cannot be changed after adding track formats.", xx7Var.d.size() == 0);
                    xx7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, cx4Var);
            if (!h && x9h.b(cx4Var.t) == 2) {
                xx7 xx7Var2 = this.j.n;
                float c = x9h.c(cx4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    i4h.p("The additional rotation cannot be changed after adding track formats.", xx7Var2.d.size() == 0 || xx7Var2.r == round);
                    xx7Var2.r = round;
                }
            }
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                i4h.q(h == sparseBooleanArray.get(b));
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
    public final boolean h(int i, cx4 cx4Var) {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        g7e g7eVar = this.j;
        boolean z4 = g7eVar.u;
        ta7 ta7Var = g7eVar.d;
        boolean z5 = true;
        boolean z6 = (i & 1) != 0;
        int b = x9h.b(cx4Var.t);
        if (!z6) {
            return true;
        }
        y6e y6eVar = this.d;
        int i2 = this.a;
        vv2 vv2Var = this.c;
        if (b == 1) {
            xx7 xx7Var = g7eVar.n;
            t06 t06Var = vv2Var.b;
            if (t06Var.size() > 1 || ((m14) t06Var.get(i2)).a.d > 1) {
                return true;
            }
            t06 t06Var2 = vv2Var.b;
            int i3 = 0;
            while (true) {
                if (i3 >= t06Var2.size()) {
                    z3 = false;
                    break;
                }
                if (((m14) t06Var2.get(i3)).a()) {
                    z3 = true;
                    break;
                }
                i3++;
            }
            if (z3 || ta7Var.d()) {
                return true;
            }
            String str2 = y6eVar.b;
            if (str2 != null && !str2.equals(cx4Var.t)) {
                return true;
            }
            if ((y6eVar.b == null && !xx7Var.d(cx4Var.t)) || !((l14) ((m14) t06Var.get(i2)).a.get(0)).f.a.isEmpty() || !vv2Var.d.a.isEmpty()) {
                return true;
            }
        } else if (b == 2) {
            xx7 xx7Var2 = g7eVar.n;
            t06 t06Var3 = vv2Var.b;
            if (t06Var3.size() > 1 || ((m14) t06Var3.get(i2)).a.d > 1) {
                z = !vv2Var.e;
            } else {
                if (!ta7Var.c() && y6eVar.d == 0 && (((str = y6eVar.c) == null || str.equals(cx4Var.t) || str.equals(p07.c(cx4Var))) && ((str != null || xx7Var2.d(cx4Var.t) || xx7Var2.d(p07.c(cx4Var))) && cx4Var.I == 1.0f))) {
                    l14 l14Var = (l14) ((m14) t06Var3.get(i2)).a.get(0);
                    r06 r06Var = new r06(4);
                    r06Var.d(l14Var.f.b);
                    r06Var.d(vv2Var.d.b);
                    tq9 g = r06Var.g();
                    if (g.isEmpty() || x9h.c(cx4Var, g) != -1.0f) {
                        z = false;
                    }
                }
                z = true;
            }
            if (!z) {
                l67 l67Var = this.b.a;
                if (!z4) {
                    b67 b67Var = l67Var.e;
                    if (b67Var.a > 0) {
                    }
                }
                z2 = false;
                if (z4 && z2) {
                    z5 = false;
                }
                i4h.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", cx4Var);
                return z2;
            }
            z2 = true;
            if (z4) {
                z5 = false;
            }
            i4h.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", cx4Var);
            return z2;
        }
        return false;
    }

    @Override // kz
    public final void f(long j) {
    }
}
