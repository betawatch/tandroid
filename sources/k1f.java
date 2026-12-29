// default package

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k1f implements vy {
    public final int a;
    public final ky3 b;
    public final ht2 c;
    public final d1f d;
    public final wki e;
    public final vg3 f;
    public final vn2 g;
    public final LogSessionId h;
    public long i;
    public final /* synthetic */ l1f j;

    public k1f(l1f l1fVar, int i, ht2 ht2Var, d1f d1fVar, wki wkiVar, vg3 vg3Var, vn2 vn2Var, LogSessionId logSessionId) {
        this.j = l1fVar;
        this.a = i;
        this.b = (ky3) ((ly3) ht2Var.b.get(i)).a.get(0);
        this.c = ht2Var;
        this.d = d1fVar;
        this.e = wkiVar;
        this.f = vg3Var;
        this.g = vn2Var;
        this.h = logSessionId;
    }

    @Override // vy
    public final void a(cb4 cb4Var) {
        this.j.c(cb4Var);
    }

    public final void b(et4 et4Var) {
        et4 et4Var2;
        long j;
        int i;
        boolean z;
        String str = et4Var.t;
        int b = l4i.b(str);
        l1f l1fVar = this.j;
        d57 d57Var = l1fVar.d;
        zzf zzfVar = l1fVar.l;
        wyh.q(((t2a) ((SparseArray) zzfVar.c).get(b)) == null);
        SparseArray sparseArray = ((i1f) ((ArrayList) zzfVar.b).get(this.a)).a;
        String str2 = lbf.a;
        wyh.q(sparseArray.indexOfKey(b) >= 0);
        et4 et4Var3 = (et4) sparseArray.get(b);
        boolean i2 = xn7.i(str);
        vn2 vn2Var = this.g;
        ht2 ht2Var = this.c;
        if (i2) {
            zzfVar.A(1, new t50(et4Var3, et4Var, this.d, this.b, ht2Var.d.a, this.e, d57Var, l1fVar.n, vn2Var, this.h));
            return;
        }
        if (xn7.m(str)) {
            boolean z2 = this.d.d == 1;
            xn2 xn2Var = et4Var3.L;
            if (xn2Var == null || !xn2Var.f()) {
                xn2Var = xn2.h;
            }
            if (z2 && xn2.h(xn2Var)) {
                xn2Var = xn2.h;
            }
            dt4 a = et4Var3.a();
            a.K = xn2Var;
            et4Var2 = new et4(a);
        } else {
            if (!xn7.k(str)) {
                throw cb4.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
            }
            dt4 a2 = et4Var.a();
            xn2 xn2Var2 = et4Var.L;
            if (xn2Var2 == null || !xn2Var2.f()) {
                xn2Var2 = xn2.h;
            }
            a2.K = xn2Var2;
            et4Var2 = new et4(a2);
        }
        Context context = l1fVar.a;
        d8i d8iVar = ht2Var.c;
        fv5 fv5Var = ht2Var.d.b;
        yr7 yr7Var = l1fVar.n;
        tlb tlbVar = new tlb((Object) this, (byte) 14);
        et4 et4Var4 = et4Var2;
        long j2 = l1fVar.g;
        ArrayList arrayList = (ArrayList) zzfVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((i1f) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z = true;
                zzfVar.A(i, new ngf(context, et4Var4, this.d, d8iVar, fv5Var, this.f, d57Var, yr7Var, tlbVar, vn2Var, j, z, l1fVar.t, this.h));
            }
        }
        z = false;
        zzfVar.A(i, new ngf(context, et4Var4, this.d, d8iVar, fv5Var, this.f, d57Var, yr7Var, tlbVar, vn2Var, j, z, l1fVar.t, this.h));
    }

    @Override // vy
    public final void c(int i) {
        if (i <= 0) {
            a(cb4.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            zzf zzfVar = this.j.l;
            ((i1f) ((ArrayList) zzfVar.b).get(this.a)).b = i;
        }
    }

    @Override // vy
    public final q2a d(et4 et4Var) {
        synchronized (this.j.k) {
            if (!this.j.l.t()) {
                return null;
            }
            final int b = l4i.b(et4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            wyh.q(sparseBooleanArray.indexOfKey(b) >= 0);
            if (sparseBooleanArray.get(b)) {
                zzf zzfVar = this.j.l;
                ArrayList arrayList = (ArrayList) zzfVar.b;
                wyh.p("Primary track can only be queried after all tracks are added.", zzfVar.t());
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        i = -1;
                        break;
                    }
                    if (((i1f) arrayList.get(i)).a.indexOfKey(b) >= 0) {
                        break;
                    }
                    i++;
                }
                if (i == this.a) {
                    b(et4Var);
                }
            } else {
                e(b);
            }
            t2a t2aVar = (t2a) ((SparseArray) this.j.l.c).get(b);
            if (t2aVar == null) {
                return null;
            }
            final jd5 j = t2aVar.j(this.b, et4Var, this.a);
            l28 l28Var = new l28() { // from class: j1f
                @Override // l28
                public final void c(ky3 ky3Var, long j2, et4 et4Var2, boolean z) {
                    k1f k1fVar = k1f.this;
                    int i2 = b;
                    jd5 jd5Var = j;
                    l1f l1fVar = k1fVar.j;
                    if (l1fVar.c) {
                        synchronized (l1fVar.k) {
                            if (((i1f) ((ArrayList) k1fVar.j.l.b).get(k1fVar.a)).a.size() <= 1 || i2 != 2) {
                                ((ly3) k1fVar.c.b.get(k1fVar.a)).getClass();
                                wyh.p("MediaItem duration required for sequence looping could not be extracted.", j2 != -9223372036854775807L);
                                k1fVar.i += j2;
                                synchronized (k1fVar.j.p) {
                                    if (z) {
                                        k1fVar.j.x--;
                                    }
                                    l1f l1fVar2 = k1fVar.j;
                                    boolean z2 = l1fVar2.x == 0;
                                    long j3 = k1fVar.i;
                                    long j4 = l1fVar2.w;
                                    if (j3 > j4 || z2) {
                                        l1fVar2.w = Math.max(j3, j4);
                                        for (int i3 = 0; i3 < k1fVar.j.j.size(); i3++) {
                                            ((fia) k1fVar.j.j.get(i3)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    jd5Var.c(ky3Var, j2, et4Var2, z);
                }
            };
            HashMap hashMap = ((fia) this.j.j.get(this.a)).h;
            wyh.f(b == 1 || b == 2);
            wyh.f(hashMap.get(Integer.valueOf(b)) == null);
            hashMap.put(Integer.valueOf(b), l28Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = lbf.a;
            sparseIntArray.put(b, sparseIntArray.indexOfKey(b) >= 0 ? sparseIntArray.get(b) + 1 : 1);
            zzf zzfVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) zzfVar2.b;
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (((i1f) arrayList2.get(i3)).a.indexOfKey(b) >= 0) {
                    i2++;
                }
            }
            if (((SparseIntArray) zzfVar2.e).get(b) == i2) {
                this.j.e();
                this.j.i.c(2, t2aVar).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        l1f l1fVar = this.j;
        zzf zzfVar = l1fVar.l;
        wyh.q(((t2a) ((SparseArray) zzfVar.c).get(i)) == null);
        fv5 fv5Var = this.c.b;
        int i2 = this.a;
        wyh.e("Gaps can not be transmuxed.", !((ly3) fv5Var.get(i2)).a());
        SparseArray sparseArray = ((i1f) ((ArrayList) zzfVar.b).get(i2)).a;
        String str = lbf.a;
        wyh.q(sparseArray.indexOfKey(i) >= 0);
        zzfVar.A(i, new q64((et4) sparseArray.get(i), this.d, l1fVar.n, this.g, l1fVar.g));
    }

    @Override // vy
    public final boolean g(int i, et4 et4Var) {
        boolean h;
        int b = l4i.b(et4Var.t);
        synchronized (this.j.k) {
            zzf zzfVar = this.j.l;
            int i2 = this.a;
            zzfVar.getClass();
            int b2 = l4i.b(et4Var.t);
            SparseArray sparseArray = ((i1f) ((ArrayList) zzfVar.b).get(i2)).a;
            wyh.q(!(sparseArray.indexOfKey(b2) >= 0));
            sparseArray.put(b2, et4Var);
            if (this.j.l.t()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((i1f) arrayList.get(i5)).a;
                    if (sparseArray2.indexOfKey(1) >= 0) {
                        i3 = 1;
                    }
                    if (sparseArray2.indexOfKey(2) >= 0) {
                        i4 = 1;
                    }
                }
                int i6 = i3 + i4;
                yr7 yr7Var = this.j.n;
                if (yr7Var.m != 2) {
                    wyh.p("The track count cannot be changed after adding track formats.", yr7Var.d.size() == 0);
                    yr7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, et4Var);
            if (!h && l4i.b(et4Var.t) == 2) {
                yr7 yr7Var2 = this.j.n;
                float c = l4i.c(et4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    wyh.p("The additional rotation cannot be changed after adding track formats.", yr7Var2.d.size() == 0 || yr7Var2.r == round);
                    yr7Var2.r = round;
                }
            }
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                wyh.q(h == sparseBooleanArray.get(b));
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
    public final boolean h(int i, et4 et4Var) {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        l1f l1fVar = this.j;
        boolean z4 = l1fVar.u;
        d57 d57Var = l1fVar.d;
        boolean z5 = true;
        boolean z6 = (i & 1) != 0;
        int b = l4i.b(et4Var.t);
        if (!z6) {
            return true;
        }
        d1f d1fVar = this.d;
        int i2 = this.a;
        ht2 ht2Var = this.c;
        if (b == 1) {
            yr7 yr7Var = l1fVar.n;
            fv5 fv5Var = ht2Var.b;
            if (fv5Var.size() > 1 || ((ly3) fv5Var.get(i2)).a.d > 1) {
                return true;
            }
            fv5 fv5Var2 = ht2Var.b;
            int i3 = 0;
            while (true) {
                if (i3 >= fv5Var2.size()) {
                    z3 = false;
                    break;
                }
                if (((ly3) fv5Var2.get(i3)).a()) {
                    z3 = true;
                    break;
                }
                i3++;
            }
            if (z3 || d57Var.f()) {
                return true;
            }
            String str2 = d1fVar.b;
            if (str2 != null && !str2.equals(et4Var.t)) {
                return true;
            }
            if ((d1fVar.b == null && !yr7Var.d(et4Var.t)) || !((ky3) ((ly3) fv5Var.get(i2)).a.get(0)).f.a.isEmpty() || !ht2Var.d.a.isEmpty()) {
                return true;
            }
        } else if (b == 2) {
            yr7 yr7Var2 = l1fVar.n;
            fv5 fv5Var3 = ht2Var.b;
            if (fv5Var3.size() > 1 || ((ly3) fv5Var3.get(i2)).a.d > 1) {
                z = !ht2Var.e;
            } else {
                if (!d57Var.c() && d1fVar.d == 0 && (((str = d1fVar.c) == null || str.equals(et4Var.t) || str.equals(yu6.c(et4Var))) && ((str != null || yr7Var2.d(et4Var.t) || yr7Var2.d(yu6.c(et4Var))) && et4Var.I == 1.0f))) {
                    ky3 ky3Var = (ky3) ((ly3) fv5Var3.get(i2)).a.get(0);
                    dv5 dv5Var = new dv5(4);
                    dv5Var.d(ky3Var.f.b);
                    dv5Var.d(ht2Var.d.b);
                    gj9 g = dv5Var.g();
                    if (g.isEmpty() || l4i.c(et4Var, g) != -1.0f) {
                        z = false;
                    }
                }
                z = true;
            }
            if (!z) {
                u07 u07Var = this.b.a;
                if (!z4) {
                    k07 k07Var = u07Var.e;
                    if (k07Var.a > 0) {
                    }
                }
                z2 = false;
                if (z4 && z2) {
                    z5 = false;
                }
                wyh.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", et4Var);
                return z2;
            }
            z2 = true;
            if (z4) {
                z5 = false;
            }
            wyh.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", et4Var);
            return z2;
        }
        return false;
    }

    @Override // vy
    public final void f(long j) {
    }
}
