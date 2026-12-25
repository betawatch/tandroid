// default package

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class tmc implements mz {
    public final int a;
    public final o14 b;
    public final bw2 c;
    public final mmc d;
    public final twf e;
    public final wj3 f;
    public final pq2 g;
    public final LogSessionId h;
    public long i;
    public final /* synthetic */ umc j;

    public tmc(umc umcVar, int i, bw2 bw2Var, mmc mmcVar, twf twfVar, wj3 wj3Var, pq2 pq2Var, LogSessionId logSessionId) {
        this.j = umcVar;
        this.a = i;
        this.b = (o14) ((p14) bw2Var.b.get(i)).a.get(0);
        this.c = bw2Var;
        this.d = mmcVar;
        this.e = twfVar;
        this.f = wj3Var;
        this.g = pq2Var;
        this.h = logSessionId;
    }

    @Override // mz
    public final void a(ve4 ve4Var) {
        this.j.c(ve4Var);
    }

    public final void b(gx4 gx4Var) {
        gx4 gx4Var2;
        long j;
        int i;
        boolean z;
        String str = gx4Var.t;
        int b = cpf.b(str);
        umc umcVar = this.j;
        ma7 ma7Var = umcVar.d;
        qqa qqaVar = umcVar.l;
        tjf.q(((x9a) ((SparseArray) qqaVar.c).get(b)) == null);
        SparseArray sparseArray = ((rmc) ((ArrayList) qqaVar.b).get(this.a)).a;
        String str2 = swc.a;
        tjf.q(sparseArray.indexOfKey(b) >= 0);
        gx4 gx4Var3 = (gx4) sparseArray.get(b);
        boolean i2 = lt7.i(str);
        pq2 pq2Var = this.g;
        bw2 bw2Var = this.c;
        if (i2) {
            qqaVar.Y(1, new k60(gx4Var3, gx4Var, this.d, this.b, bw2Var.d.a, this.e, ma7Var, umcVar.n, pq2Var, this.h));
            return;
        }
        if (lt7.m(str)) {
            boolean z2 = this.d.d == 1;
            rq2 rq2Var = gx4Var3.L;
            if (rq2Var == null || !rq2Var.f()) {
                rq2Var = rq2.h;
            }
            if (z2 && rq2.h(rq2Var)) {
                rq2Var = rq2.h;
            }
            fx4 a = gx4Var3.a();
            a.K = rq2Var;
            gx4Var2 = new gx4(a);
        } else {
            if (!lt7.k(str)) {
                throw ve4.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
            }
            fx4 a2 = gx4Var.a();
            rq2 rq2Var2 = gx4Var.L;
            if (rq2Var2 == null || !rq2Var2.f()) {
                rq2Var2 = rq2.h;
            }
            a2.K = rq2Var2;
            gx4Var2 = new gx4(a2);
        }
        Context context = umcVar.a;
        ntf ntfVar = bw2Var.c;
        x06 x06Var = bw2Var.d.b;
        nx7 nx7Var = umcVar.n;
        p0c p0cVar = new p0c((Object) this, (byte) 11);
        gx4 gx4Var4 = gx4Var2;
        long j2 = umcVar.g;
        ArrayList arrayList = (ArrayList) qqaVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((rmc) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z = true;
                qqaVar.Y(i, new o1d(context, gx4Var4, this.d, ntfVar, x06Var, this.f, ma7Var, nx7Var, p0cVar, pq2Var, j, z, umcVar.t, this.h));
            }
        }
        z = false;
        qqaVar.Y(i, new o1d(context, gx4Var4, this.d, ntfVar, x06Var, this.f, ma7Var, nx7Var, p0cVar, pq2Var, j, z, umcVar.t, this.h));
    }

    @Override // mz
    public final void c(int i) {
        if (i <= 0) {
            a(ve4.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            qqa qqaVar = this.j.l;
            ((rmc) ((ArrayList) qqaVar.b).get(this.a)).b = i;
        }
    }

    @Override // mz
    public final u9a d(gx4 gx4Var) {
        synchronized (this.j.k) {
            if (!this.j.l.H()) {
                return null;
            }
            final int b = cpf.b(gx4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            tjf.q(sparseBooleanArray.indexOfKey(b) >= 0);
            if (sparseBooleanArray.get(b)) {
                qqa qqaVar = this.j.l;
                ArrayList arrayList = (ArrayList) qqaVar.b;
                tjf.p("Primary track can only be queried after all tracks are added.", qqaVar.H());
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        i = -1;
                        break;
                    }
                    if (((rmc) arrayList.get(i)).a.indexOfKey(b) >= 0) {
                        break;
                    }
                    i++;
                }
                if (i == this.a) {
                    b(gx4Var);
                }
            } else {
                e(b);
            }
            x9a x9aVar = (x9a) ((SparseArray) this.j.l.c).get(b);
            if (x9aVar == null) {
                return null;
            }
            final qh5 j = x9aVar.j(this.b, gx4Var, this.a);
            s78 s78Var = new s78() { // from class: smc
                @Override // s78
                public final void c(o14 o14Var, long j2, gx4 gx4Var2, boolean z) {
                    tmc tmcVar = tmc.this;
                    int i2 = b;
                    qh5 qh5Var = j;
                    umc umcVar = tmcVar.j;
                    if (umcVar.c) {
                        synchronized (umcVar.k) {
                            if (((rmc) ((ArrayList) tmcVar.j.l.b).get(tmcVar.a)).a.size() <= 1 || i2 != 2) {
                                ((p14) tmcVar.c.b.get(tmcVar.a)).getClass();
                                tjf.p("MediaItem duration required for sequence looping could not be extracted.", j2 != -9223372036854775807L);
                                tmcVar.i += j2;
                                synchronized (tmcVar.j.p) {
                                    if (z) {
                                        tmcVar.j.x--;
                                    }
                                    umc umcVar2 = tmcVar.j;
                                    boolean z2 = umcVar2.x == 0;
                                    long j3 = tmcVar.i;
                                    long j4 = umcVar2.w;
                                    if (j3 > j4 || z2) {
                                        umcVar2.w = Math.max(j3, j4);
                                        for (int i3 = 0; i3 < tmcVar.j.j.size(); i3++) {
                                            ((wpa) tmcVar.j.j.get(i3)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    qh5Var.c(o14Var, j2, gx4Var2, z);
                }
            };
            HashMap hashMap = ((wpa) this.j.j.get(this.a)).h;
            tjf.f(b == 1 || b == 2);
            tjf.f(hashMap.get(Integer.valueOf(b)) == null);
            hashMap.put(Integer.valueOf(b), s78Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = swc.a;
            sparseIntArray.put(b, sparseIntArray.indexOfKey(b) >= 0 ? sparseIntArray.get(b) + 1 : 1);
            qqa qqaVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) qqaVar2.b;
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (((rmc) arrayList2.get(i3)).a.indexOfKey(b) >= 0) {
                    i2++;
                }
            }
            if (((SparseIntArray) qqaVar2.e).get(b) == i2) {
                this.j.e();
                this.j.i.c(2, x9aVar).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        umc umcVar = this.j;
        qqa qqaVar = umcVar.l;
        tjf.q(((x9a) ((SparseArray) qqaVar.c).get(i)) == null);
        x06 x06Var = this.c.b;
        int i2 = this.a;
        tjf.e("Gaps can not be transmuxed.", !((p14) x06Var.get(i2)).a());
        SparseArray sparseArray = ((rmc) ((ArrayList) qqaVar.b).get(i2)).a;
        String str = swc.a;
        tjf.q(sparseArray.indexOfKey(i) >= 0);
        qqaVar.Y(i, new ja4((gx4) sparseArray.get(i), this.d, umcVar.n, this.g, umcVar.g));
    }

    @Override // mz
    public final boolean g(int i, gx4 gx4Var) {
        boolean h;
        int b = cpf.b(gx4Var.t);
        synchronized (this.j.k) {
            qqa qqaVar = this.j.l;
            int i2 = this.a;
            qqaVar.getClass();
            int b2 = cpf.b(gx4Var.t);
            SparseArray sparseArray = ((rmc) ((ArrayList) qqaVar.b).get(i2)).a;
            tjf.q(!(sparseArray.indexOfKey(b2) >= 0));
            sparseArray.put(b2, gx4Var);
            if (this.j.l.H()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((rmc) arrayList.get(i5)).a;
                    if (sparseArray2.indexOfKey(1) >= 0) {
                        i3 = 1;
                    }
                    if (sparseArray2.indexOfKey(2) >= 0) {
                        i4 = 1;
                    }
                }
                int i6 = i3 + i4;
                nx7 nx7Var = this.j.n;
                if (nx7Var.m != 2) {
                    tjf.p("The track count cannot be changed after adding track formats.", nx7Var.d.size() == 0);
                    nx7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, gx4Var);
            if (!h && cpf.b(gx4Var.t) == 2) {
                nx7 nx7Var2 = this.j.n;
                float c = cpf.c(gx4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    tjf.p("The additional rotation cannot be changed after adding track formats.", nx7Var2.d.size() == 0 || nx7Var2.r == round);
                    nx7Var2.r = round;
                }
            }
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                tjf.q(h == sparseBooleanArray.get(b));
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
    public final boolean h(int i, gx4 gx4Var) {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        umc umcVar = this.j;
        boolean z4 = umcVar.u;
        ma7 ma7Var = umcVar.d;
        boolean z5 = true;
        boolean z6 = (i & 1) != 0;
        int b = cpf.b(gx4Var.t);
        if (!z6) {
            return true;
        }
        mmc mmcVar = this.d;
        int i2 = this.a;
        bw2 bw2Var = this.c;
        if (b == 1) {
            nx7 nx7Var = umcVar.n;
            x06 x06Var = bw2Var.b;
            if (x06Var.size() > 1 || ((p14) x06Var.get(i2)).a.d > 1) {
                return true;
            }
            x06 x06Var2 = bw2Var.b;
            int i3 = 0;
            while (true) {
                if (i3 >= x06Var2.size()) {
                    z3 = false;
                    break;
                }
                if (((p14) x06Var2.get(i3)).a()) {
                    z3 = true;
                    break;
                }
                i3++;
            }
            if (z3 || ma7Var.c()) {
                return true;
            }
            String str2 = mmcVar.b;
            if (str2 != null && !str2.equals(gx4Var.t)) {
                return true;
            }
            if ((mmcVar.b == null && !nx7Var.d(gx4Var.t)) || !((o14) ((p14) x06Var.get(i2)).a.get(0)).f.a.isEmpty() || !bw2Var.d.a.isEmpty()) {
                return true;
            }
        } else if (b == 2) {
            nx7 nx7Var2 = umcVar.n;
            x06 x06Var3 = bw2Var.b;
            if (x06Var3.size() > 1 || ((p14) x06Var3.get(i2)).a.d > 1) {
                z = !bw2Var.e;
            } else {
                if (!ma7Var.b() && mmcVar.d == 0 && (((str = mmcVar.c) == null || str.equals(gx4Var.t) || str.equals(i07.c(gx4Var))) && ((str != null || nx7Var2.d(gx4Var.t) || nx7Var2.d(i07.c(gx4Var))) && gx4Var.I == 1.0f))) {
                    o14 o14Var = (o14) ((p14) x06Var3.get(i2)).a.get(0);
                    v06 v06Var = new v06(4);
                    v06Var.d(o14Var.f.b);
                    v06Var.d(bw2Var.d.b);
                    zp9 g = v06Var.g();
                    if (g.isEmpty() || cpf.c(gx4Var, g) != -1.0f) {
                        z = false;
                    }
                }
                z = true;
            }
            if (!z) {
                d67 d67Var = this.b.a;
                if (!z4) {
                    t57 t57Var = d67Var.e;
                    if (t57Var.a > 0) {
                    }
                }
                z2 = false;
                if (z4 && z2) {
                    z5 = false;
                }
                tjf.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", gx4Var);
                return z2;
            }
            z2 = true;
            if (z4) {
                z5 = false;
            }
            tjf.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", gx4Var);
            return z2;
        }
        return false;
    }

    @Override // mz
    public final void f(long j) {
    }
}
