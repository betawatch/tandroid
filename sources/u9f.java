// default package

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u9f implements ry {
    public final int a;
    public final tw3 b;
    public final rr2 c;
    public final n9f d;
    public final hsi e;
    public final ef3 f;
    public final hm2 g;
    public final LogSessionId h;
    public long i;
    public final /* synthetic */ v9f j;

    public u9f(v9f v9fVar, int i, rr2 rr2Var, n9f n9fVar, hsi hsiVar, ef3 ef3Var, hm2 hm2Var, LogSessionId logSessionId) {
        this.j = v9fVar;
        this.a = i;
        this.b = (tw3) ((uw3) rr2Var.b.get(i)).a.get(0);
        this.c = rr2Var;
        this.d = n9fVar;
        this.e = hsiVar;
        this.f = ef3Var;
        this.g = hm2Var;
        this.h = logSessionId;
    }

    @Override // ry
    public final void a(b94 b94Var) {
        this.j.c(b94Var);
    }

    public final void b(qq4 qq4Var) {
        qq4 qq4Var2;
        long j;
        int i;
        boolean z;
        String str = qq4Var.t;
        int b = qdi.b(str);
        v9f v9fVar = this.j;
        f17 f17Var = v9fVar.d;
        sca scaVar = v9fVar.l;
        a7i.q(((vw9) ((SparseArray) scaVar.c).get(b)) == null);
        SparseArray sparseArray = ((s9f) ((ArrayList) scaVar.b).get(this.a)).a;
        String str2 = pjf.a;
        a7i.q(sparseArray.indexOfKey(b) >= 0);
        qq4 qq4Var3 = (qq4) sparseArray.get(b);
        boolean i2 = rj7.i(str);
        hm2 hm2Var = this.g;
        rr2 rr2Var = this.c;
        if (i2) {
            scaVar.E(1, new o50(qq4Var3, qq4Var, this.d, this.b, rr2Var.d.a, this.e, f17Var, v9fVar.n, hm2Var, this.h));
            return;
        }
        if (rj7.m(str)) {
            boolean z2 = this.d.d == 1;
            jm2 jm2Var = qq4Var3.L;
            if (jm2Var == null || !jm2Var.f()) {
                jm2Var = jm2.h;
            }
            if (z2 && jm2.h(jm2Var)) {
                jm2Var = jm2.h;
            }
            pq4 a = qq4Var3.a();
            a.K = jm2Var;
            qq4Var2 = new qq4(a);
        } else {
            if (!rj7.k(str)) {
                throw b94.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
            }
            pq4 a2 = qq4Var.a();
            jm2 jm2Var2 = qq4Var.L;
            if (jm2Var2 == null || !jm2Var2.f()) {
                jm2Var2 = jm2.h;
            }
            a2.K = jm2Var2;
            qq4Var2 = new qq4(a2);
        }
        Context context = v9fVar.a;
        rfi rfiVar = rr2Var.c;
        vr5 vr5Var = rr2Var.d.b;
        tn7 tn7Var = v9fVar.n;
        i9b i9bVar = new i9b((Object) this, (byte) 15);
        qq4 qq4Var4 = qq4Var2;
        long j2 = v9fVar.g;
        ArrayList arrayList = (ArrayList) scaVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((s9f) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z = true;
                scaVar.E(i, new pof(context, qq4Var4, this.d, rfiVar, vr5Var, this.f, f17Var, tn7Var, i9bVar, hm2Var, j, z, v9fVar.t, this.h));
            }
        }
        z = false;
        scaVar.E(i, new pof(context, qq4Var4, this.d, rfiVar, vr5Var, this.f, f17Var, tn7Var, i9bVar, hm2Var, j, z, v9fVar.t, this.h));
    }

    @Override // ry
    public final void c(int i) {
        if (i <= 0) {
            a(b94.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            sca scaVar = this.j.l;
            ((s9f) ((ArrayList) scaVar.b).get(this.a)).b = i;
        }
    }

    @Override // ry
    public final sw9 d(qq4 qq4Var) {
        synchronized (this.j.k) {
            if (!this.j.l.r()) {
                return null;
            }
            final int b = qdi.b(qq4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            a7i.q(sparseBooleanArray.indexOfKey(b) >= 0);
            if (sparseBooleanArray.get(b)) {
                sca scaVar = this.j.l;
                ArrayList arrayList = (ArrayList) scaVar.b;
                a7i.p("Primary track can only be queried after all tracks are added.", scaVar.r());
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        i = -1;
                        break;
                    }
                    if (((s9f) arrayList.get(i)).a.indexOfKey(b) >= 0) {
                        break;
                    }
                    i++;
                }
                if (i == this.a) {
                    b(qq4Var);
                }
            } else {
                e(b);
            }
            vw9 vw9Var = (vw9) ((SparseArray) this.j.l.c).get(b);
            if (vw9Var == null) {
                return null;
            }
            final pa5 j = vw9Var.j(this.b, qq4Var, this.a);
            dy7 dy7Var = new dy7() { // from class: t9f
                @Override // dy7
                public final void c(tw3 tw3Var, long j2, qq4 qq4Var2, boolean z) {
                    u9f u9fVar = u9f.this;
                    int i2 = b;
                    pa5 pa5Var = j;
                    v9f v9fVar = u9fVar.j;
                    if (v9fVar.c) {
                        synchronized (v9fVar.k) {
                            if (((s9f) ((ArrayList) u9fVar.j.l.b).get(u9fVar.a)).a.size() <= 1 || i2 != 2) {
                                ((uw3) u9fVar.c.b.get(u9fVar.a)).getClass();
                                a7i.p("MediaItem duration required for sequence looping could not be extracted.", j2 != -9223372036854775807L);
                                u9fVar.i += j2;
                                synchronized (u9fVar.j.p) {
                                    if (z) {
                                        u9fVar.j.x--;
                                    }
                                    v9f v9fVar2 = u9fVar.j;
                                    boolean z2 = v9fVar2.x == 0;
                                    long j3 = u9fVar.i;
                                    long j4 = v9fVar2.w;
                                    if (j3 > j4 || z2) {
                                        v9fVar2.w = Math.max(j3, j4);
                                        for (int i3 = 0; i3 < u9fVar.j.j.size(); i3++) {
                                            ((yba) u9fVar.j.j.get(i3)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    pa5Var.c(tw3Var, j2, qq4Var2, z);
                }
            };
            HashMap hashMap = ((yba) this.j.j.get(this.a)).h;
            a7i.f(b == 1 || b == 2);
            a7i.f(hashMap.get(Integer.valueOf(b)) == null);
            hashMap.put(Integer.valueOf(b), dy7Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = pjf.a;
            sparseIntArray.put(b, sparseIntArray.indexOfKey(b) >= 0 ? sparseIntArray.get(b) + 1 : 1);
            sca scaVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) scaVar2.b;
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (((s9f) arrayList2.get(i3)).a.indexOfKey(b) >= 0) {
                    i2++;
                }
            }
            if (((SparseIntArray) scaVar2.e).get(b) == i2) {
                this.j.e();
                this.j.i.c(2, vw9Var).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        v9f v9fVar = this.j;
        sca scaVar = v9fVar.l;
        a7i.q(((vw9) ((SparseArray) scaVar.c).get(i)) == null);
        vr5 vr5Var = this.c.b;
        int i2 = this.a;
        a7i.e("Gaps can not be transmuxed.", !((uw3) vr5Var.get(i2)).a());
        SparseArray sparseArray = ((s9f) ((ArrayList) scaVar.b).get(i2)).a;
        String str = pjf.a;
        a7i.q(sparseArray.indexOfKey(i) >= 0);
        scaVar.E(i, new s44((qq4) sparseArray.get(i), this.d, v9fVar.n, this.g, v9fVar.g));
    }

    @Override // ry
    public final boolean g(int i, qq4 qq4Var) {
        boolean h;
        int b = qdi.b(qq4Var.t);
        synchronized (this.j.k) {
            sca scaVar = this.j.l;
            int i2 = this.a;
            scaVar.getClass();
            int b2 = qdi.b(qq4Var.t);
            SparseArray sparseArray = ((s9f) ((ArrayList) scaVar.b).get(i2)).a;
            a7i.q(!(sparseArray.indexOfKey(b2) >= 0));
            sparseArray.put(b2, qq4Var);
            if (this.j.l.r()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((s9f) arrayList.get(i5)).a;
                    if (sparseArray2.indexOfKey(1) >= 0) {
                        i3 = 1;
                    }
                    if (sparseArray2.indexOfKey(2) >= 0) {
                        i4 = 1;
                    }
                }
                int i6 = i3 + i4;
                tn7 tn7Var = this.j.n;
                if (tn7Var.m != 2) {
                    a7i.p("The track count cannot be changed after adding track formats.", tn7Var.d.size() == 0);
                    tn7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, qq4Var);
            if (!h && qdi.b(qq4Var.t) == 2) {
                tn7 tn7Var2 = this.j.n;
                float c = qdi.c(qq4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    a7i.p("The additional rotation cannot be changed after adding track formats.", tn7Var2.d.size() == 0 || tn7Var2.r == round);
                    tn7Var2.r = round;
                }
            }
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                a7i.q(h == sparseBooleanArray.get(b));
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
    public final boolean h(int i, qq4 qq4Var) {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        v9f v9fVar = this.j;
        boolean z4 = v9fVar.u;
        f17 f17Var = v9fVar.d;
        boolean z5 = true;
        boolean z6 = (i & 1) != 0;
        int b = qdi.b(qq4Var.t);
        if (!z6) {
            return true;
        }
        n9f n9fVar = this.d;
        int i2 = this.a;
        rr2 rr2Var = this.c;
        if (b == 1) {
            tn7 tn7Var = v9fVar.n;
            vr5 vr5Var = rr2Var.b;
            if (vr5Var.size() > 1 || ((uw3) vr5Var.get(i2)).a.d > 1) {
                return true;
            }
            vr5 vr5Var2 = rr2Var.b;
            int i3 = 0;
            while (true) {
                if (i3 >= vr5Var2.size()) {
                    z3 = false;
                    break;
                }
                if (((uw3) vr5Var2.get(i3)).a()) {
                    z3 = true;
                    break;
                }
                i3++;
            }
            if (z3 || f17Var.f()) {
                return true;
            }
            String str2 = n9fVar.b;
            if (str2 != null && !str2.equals(qq4Var.t)) {
                return true;
            }
            if ((n9fVar.b == null && !tn7Var.d(qq4Var.t)) || !((tw3) ((uw3) vr5Var.get(i2)).a.get(0)).f.a.isEmpty() || !rr2Var.d.a.isEmpty()) {
                return true;
            }
        } else if (b == 2) {
            tn7 tn7Var2 = v9fVar.n;
            vr5 vr5Var3 = rr2Var.b;
            if (vr5Var3.size() > 1 || ((uw3) vr5Var3.get(i2)).a.d > 1) {
                z = !rr2Var.e;
            } else {
                if (!f17Var.d() && n9fVar.d == 0 && (((str = n9fVar.c) == null || str.equals(qq4Var.t) || str.equals(br6.c(qq4Var))) && ((str != null || tn7Var2.d(qq4Var.t) || tn7Var2.d(br6.c(qq4Var))) && qq4Var.I == 1.0f))) {
                    tw3 tw3Var = (tw3) ((uw3) vr5Var3.get(i2)).a.get(0);
                    tr5 tr5Var = new tr5(4);
                    tr5Var.d(tw3Var.f.b);
                    tr5Var.d(rr2Var.d.b);
                    wd9 g = tr5Var.g();
                    if (g.isEmpty() || qdi.c(qq4Var, g) != -1.0f) {
                        z = false;
                    }
                }
                z = true;
            }
            if (!z) {
                ww6 ww6Var = this.b.a;
                if (!z4) {
                    nw6 nw6Var = ww6Var.e;
                    if (nw6Var.a > 0) {
                    }
                }
                z2 = false;
                if (z4 && z2) {
                    z5 = false;
                }
                a7i.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", qq4Var);
                return z2;
            }
            z2 = true;
            if (z4) {
                z5 = false;
            }
            a7i.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", qq4Var);
            return z2;
        }
        return false;
    }

    @Override // ry
    public final void f(long j) {
    }
}
