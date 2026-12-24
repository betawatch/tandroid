// default package

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class boc implements mz {
    public final int a;
    public final q14 b;
    public final dw2 c;
    public final unc d;
    public final cyf e;
    public final yj3 f;
    public final rq2 g;
    public final LogSessionId h;
    public long i;
    public final /* synthetic */ coc j;

    public boc(coc cocVar, int i, dw2 dw2Var, unc uncVar, cyf cyfVar, yj3 yj3Var, rq2 rq2Var, LogSessionId logSessionId) {
        this.j = cocVar;
        this.a = i;
        this.b = (q14) ((r14) dw2Var.b.get(i)).a.get(0);
        this.c = dw2Var;
        this.d = uncVar;
        this.e = cyfVar;
        this.f = yj3Var;
        this.g = rq2Var;
        this.h = logSessionId;
    }

    @Override // mz
    public final void a(xe4 xe4Var) {
        this.j.c(xe4Var);
    }

    public final void b(ix4 ix4Var) {
        ix4 ix4Var2;
        long j;
        int i;
        boolean z;
        String str = ix4Var.t;
        int b = kqf.b(str);
        coc cocVar = this.j;
        bb7 bb7Var = cocVar.d;
        qra qraVar = cocVar.l;
        alf.q(((xaa) ((SparseArray) qraVar.c).get(b)) == null);
        SparseArray sparseArray = ((znc) ((ArrayList) qraVar.b).get(this.a)).a;
        String str2 = ayc.a;
        alf.q(sparseArray.indexOfKey(b) >= 0);
        ix4 ix4Var3 = (ix4) sparseArray.get(b);
        boolean i2 = zt7.i(str);
        rq2 rq2Var = this.g;
        dw2 dw2Var = this.c;
        if (i2) {
            qraVar.Y(1, new k60(ix4Var3, ix4Var, this.d, this.b, dw2Var.d.a, this.e, bb7Var, cocVar.n, rq2Var, this.h));
            return;
        }
        if (zt7.m(str)) {
            boolean z2 = this.d.d == 1;
            tq2 tq2Var = ix4Var3.L;
            if (tq2Var == null || !tq2Var.f()) {
                tq2Var = tq2.h;
            }
            if (z2 && tq2.h(tq2Var)) {
                tq2Var = tq2.h;
            }
            hx4 a = ix4Var3.a();
            a.K = tq2Var;
            ix4Var2 = new ix4(a);
        } else {
            if (!zt7.k(str)) {
                throw xe4.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
            }
            hx4 a2 = ix4Var.a();
            tq2 tq2Var2 = ix4Var.L;
            if (tq2Var2 == null || !tq2Var2.f()) {
                tq2Var2 = tq2.h;
            }
            a2.K = tq2Var2;
            ix4Var2 = new ix4(a2);
        }
        Context context = cocVar.a;
        wuf wufVar = dw2Var.c;
        b16 b16Var = dw2Var.d.b;
        by7 by7Var = cocVar.n;
        jzb jzbVar = new jzb((Object) this, (byte) 12);
        ix4 ix4Var4 = ix4Var2;
        long j2 = cocVar.g;
        ArrayList arrayList = (ArrayList) qraVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((znc) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z = true;
                qraVar.Y(i, new z2d(context, ix4Var4, this.d, wufVar, b16Var, this.f, bb7Var, by7Var, jzbVar, rq2Var, j, z, cocVar.t, this.h));
            }
        }
        z = false;
        qraVar.Y(i, new z2d(context, ix4Var4, this.d, wufVar, b16Var, this.f, bb7Var, by7Var, jzbVar, rq2Var, j, z, cocVar.t, this.h));
    }

    @Override // mz
    public final void c(int i) {
        if (i <= 0) {
            a(xe4.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            qra qraVar = this.j.l;
            ((znc) ((ArrayList) qraVar.b).get(this.a)).b = i;
        }
    }

    @Override // mz
    public final uaa d(ix4 ix4Var) {
        synchronized (this.j.k) {
            if (!this.j.l.H()) {
                return null;
            }
            final int b = kqf.b(ix4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            alf.q(sparseBooleanArray.indexOfKey(b) >= 0);
            if (sparseBooleanArray.get(b)) {
                qra qraVar = this.j.l;
                ArrayList arrayList = (ArrayList) qraVar.b;
                alf.p("Primary track can only be queried after all tracks are added.", qraVar.H());
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        i = -1;
                        break;
                    }
                    if (((znc) arrayList.get(i)).a.indexOfKey(b) >= 0) {
                        break;
                    }
                    i++;
                }
                if (i == this.a) {
                    b(ix4Var);
                }
            } else {
                e(b);
            }
            xaa xaaVar = (xaa) ((SparseArray) this.j.l.c).get(b);
            if (xaaVar == null) {
                return null;
            }
            final uh5 j = xaaVar.j(this.b, ix4Var, this.a);
            p88 p88Var = new p88() { // from class: aoc
                @Override // p88
                public final void c(q14 q14Var, long j2, ix4 ix4Var2, boolean z) {
                    boc bocVar = boc.this;
                    int i2 = b;
                    uh5 uh5Var = j;
                    coc cocVar = bocVar.j;
                    if (cocVar.c) {
                        synchronized (cocVar.k) {
                            if (((znc) ((ArrayList) bocVar.j.l.b).get(bocVar.a)).a.size() <= 1 || i2 != 2) {
                                ((r14) bocVar.c.b.get(bocVar.a)).getClass();
                                alf.p("MediaItem duration required for sequence looping could not be extracted.", j2 != -9223372036854775807L);
                                bocVar.i += j2;
                                synchronized (bocVar.j.p) {
                                    if (z) {
                                        bocVar.j.x--;
                                    }
                                    coc cocVar2 = bocVar.j;
                                    boolean z2 = cocVar2.x == 0;
                                    long j3 = bocVar.i;
                                    long j4 = cocVar2.w;
                                    if (j3 > j4 || z2) {
                                        cocVar2.w = Math.max(j3, j4);
                                        for (int i3 = 0; i3 < bocVar.j.j.size(); i3++) {
                                            ((wqa) bocVar.j.j.get(i3)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    uh5Var.c(q14Var, j2, ix4Var2, z);
                }
            };
            HashMap hashMap = ((wqa) this.j.j.get(this.a)).h;
            alf.f(b == 1 || b == 2);
            alf.f(hashMap.get(Integer.valueOf(b)) == null);
            hashMap.put(Integer.valueOf(b), p88Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = ayc.a;
            sparseIntArray.put(b, sparseIntArray.indexOfKey(b) >= 0 ? sparseIntArray.get(b) + 1 : 1);
            qra qraVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) qraVar2.b;
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (((znc) arrayList2.get(i3)).a.indexOfKey(b) >= 0) {
                    i2++;
                }
            }
            if (((SparseIntArray) qraVar2.e).get(b) == i2) {
                this.j.e();
                this.j.i.c(2, xaaVar).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        coc cocVar = this.j;
        qra qraVar = cocVar.l;
        alf.q(((xaa) ((SparseArray) qraVar.c).get(i)) == null);
        b16 b16Var = this.c.b;
        int i2 = this.a;
        alf.e("Gaps can not be transmuxed.", !((r14) b16Var.get(i2)).a());
        SparseArray sparseArray = ((znc) ((ArrayList) qraVar.b).get(i2)).a;
        String str = ayc.a;
        alf.q(sparseArray.indexOfKey(i) >= 0);
        qraVar.Y(i, new la4((ix4) sparseArray.get(i), this.d, cocVar.n, this.g, cocVar.g));
    }

    @Override // mz
    public final boolean g(int i, ix4 ix4Var) {
        boolean h;
        int b = kqf.b(ix4Var.t);
        synchronized (this.j.k) {
            qra qraVar = this.j.l;
            int i2 = this.a;
            qraVar.getClass();
            int b2 = kqf.b(ix4Var.t);
            SparseArray sparseArray = ((znc) ((ArrayList) qraVar.b).get(i2)).a;
            alf.q(!(sparseArray.indexOfKey(b2) >= 0));
            sparseArray.put(b2, ix4Var);
            if (this.j.l.H()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((znc) arrayList.get(i5)).a;
                    if (sparseArray2.indexOfKey(1) >= 0) {
                        i3 = 1;
                    }
                    if (sparseArray2.indexOfKey(2) >= 0) {
                        i4 = 1;
                    }
                }
                int i6 = i3 + i4;
                by7 by7Var = this.j.n;
                if (by7Var.m != 2) {
                    alf.p("The track count cannot be changed after adding track formats.", by7Var.d.size() == 0);
                    by7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, ix4Var);
            if (!h && kqf.b(ix4Var.t) == 2) {
                by7 by7Var2 = this.j.n;
                float c = kqf.c(ix4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    alf.p("The additional rotation cannot be changed after adding track formats.", by7Var2.d.size() == 0 || by7Var2.r == round);
                    by7Var2.r = round;
                }
            }
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                alf.q(h == sparseBooleanArray.get(b));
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
    public final boolean h(int i, ix4 ix4Var) {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        coc cocVar = this.j;
        boolean z4 = cocVar.u;
        bb7 bb7Var = cocVar.d;
        boolean z5 = true;
        boolean z6 = (i & 1) != 0;
        int b = kqf.b(ix4Var.t);
        if (!z6) {
            return true;
        }
        unc uncVar = this.d;
        int i2 = this.a;
        dw2 dw2Var = this.c;
        if (b == 1) {
            by7 by7Var = cocVar.n;
            b16 b16Var = dw2Var.b;
            if (b16Var.size() > 1 || ((r14) b16Var.get(i2)).a.d > 1) {
                return true;
            }
            b16 b16Var2 = dw2Var.b;
            int i3 = 0;
            while (true) {
                if (i3 >= b16Var2.size()) {
                    z3 = false;
                    break;
                }
                if (((r14) b16Var2.get(i3)).a()) {
                    z3 = true;
                    break;
                }
                i3++;
            }
            if (z3 || bb7Var.c()) {
                return true;
            }
            String str2 = uncVar.b;
            if (str2 != null && !str2.equals(ix4Var.t)) {
                return true;
            }
            if ((uncVar.b == null && !by7Var.d(ix4Var.t)) || !((q14) ((r14) b16Var.get(i2)).a.get(0)).f.a.isEmpty() || !dw2Var.d.a.isEmpty()) {
                return true;
            }
        } else if (b == 2) {
            by7 by7Var2 = cocVar.n;
            b16 b16Var3 = dw2Var.b;
            if (b16Var3.size() > 1 || ((r14) b16Var3.get(i2)).a.d > 1) {
                z = !dw2Var.e;
            } else {
                if (!bb7Var.b() && uncVar.d == 0 && (((str = uncVar.c) == null || str.equals(ix4Var.t) || str.equals(x07.c(ix4Var))) && ((str != null || by7Var2.d(ix4Var.t) || by7Var2.d(x07.c(ix4Var))) && ix4Var.I == 1.0f))) {
                    q14 q14Var = (q14) ((r14) b16Var3.get(i2)).a.get(0);
                    z06 z06Var = new z06(4);
                    z06Var.d(q14Var.f.b);
                    z06Var.d(dw2Var.d.b);
                    zq9 g = z06Var.g();
                    if (g.isEmpty() || kqf.c(ix4Var, g) != -1.0f) {
                        z = false;
                    }
                }
                z = true;
            }
            if (!z) {
                s67 s67Var = this.b.a;
                if (!z4) {
                    i67 i67Var = s67Var.e;
                    if (i67Var.a > 0) {
                    }
                }
                z2 = false;
                if (z4 && z2) {
                    z5 = false;
                }
                alf.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", ix4Var);
                return z2;
            }
            z2 = true;
            if (z4) {
                z5 = false;
            }
            alf.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", ix4Var);
            return z2;
        }
        return false;
    }

    @Override // mz
    public final void f(long j) {
    }
}
