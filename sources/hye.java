// default package

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hye implements vy {
    public final int a;
    public final jy3 b;
    public final gt2 c;
    public final aye d;
    public final chi e;
    public final ug3 f;
    public final un2 g;
    public final LogSessionId h;
    public long i;
    public final /* synthetic */ iye j;

    public hye(iye iyeVar, int i, gt2 gt2Var, aye ayeVar, chi chiVar, ug3 ug3Var, un2 un2Var, LogSessionId logSessionId) {
        this.j = iyeVar;
        this.a = i;
        this.b = (jy3) ((ky3) gt2Var.b.get(i)).a.get(0);
        this.c = gt2Var;
        this.d = ayeVar;
        this.e = chiVar;
        this.f = ug3Var;
        this.g = un2Var;
        this.h = logSessionId;
    }

    @Override // vy
    public final void a(bb4 bb4Var) {
        this.j.c(bb4Var);
    }

    public final void b(dt4 dt4Var) {
        dt4 dt4Var2;
        long j;
        int i;
        boolean z;
        String str = dt4Var.t;
        int b = t0i.b(str);
        iye iyeVar = this.j;
        w37 w37Var = iyeVar.d;
        ewf ewfVar = iyeVar.l;
        evh.q(((a1a) ((SparseArray) ewfVar.c).get(b)) == null);
        SparseArray sparseArray = ((fye) ((ArrayList) ewfVar.b).get(this.a)).a;
        String str2 = t7f.a;
        evh.q(sparseArray.indexOfKey(b) >= 0);
        dt4 dt4Var3 = (dt4) sparseArray.get(b);
        boolean i2 = sm7.i(str);
        un2 un2Var = this.g;
        gt2 gt2Var = this.c;
        if (i2) {
            ewfVar.A(1, new t50(dt4Var3, dt4Var, this.d, this.b, gt2Var.d.a, this.e, w37Var, iyeVar.n, un2Var, this.h));
            return;
        }
        if (sm7.m(str)) {
            boolean z2 = this.d.d == 1;
            wn2 wn2Var = dt4Var3.L;
            if (wn2Var == null || !wn2Var.f()) {
                wn2Var = wn2.h;
            }
            if (z2 && wn2.h(wn2Var)) {
                wn2Var = wn2.h;
            }
            ct4 a = dt4Var3.a();
            a.K = wn2Var;
            dt4Var2 = new dt4(a);
        } else {
            if (!sm7.k(str)) {
                throw bb4.d(new IllegalArgumentException("assetLoaderOutputFormat has to have a audio, video or image mimetype."));
            }
            ct4 a2 = dt4Var.a();
            wn2 wn2Var2 = dt4Var.L;
            if (wn2Var2 == null || !wn2Var2.f()) {
                wn2Var2 = wn2.h;
            }
            a2.K = wn2Var2;
            dt4Var2 = new dt4(a2);
        }
        Context context = iyeVar.a;
        k4i k4iVar = gt2Var.c;
        dv5 dv5Var = gt2Var.d.b;
        tq7 tq7Var = iyeVar.n;
        uce uceVar = new uce((Object) this, (byte) 11);
        dt4 dt4Var4 = dt4Var2;
        long j2 = iyeVar.g;
        ArrayList arrayList = (ArrayList) ewfVar.b;
        if (arrayList.size() < 2) {
            j = j2;
            i = 2;
        } else {
            int i3 = 0;
            int i4 = 0;
            while (i3 < arrayList.size()) {
                long j3 = j2;
                if (((fye) arrayList.get(i3)).a.indexOfKey(2) >= 0) {
                    i4++;
                }
                i3++;
                j2 = j3;
            }
            j = j2;
            i = 2;
            if (i4 > 1) {
                z = true;
                ewfVar.A(i, new rcf(context, dt4Var4, this.d, k4iVar, dv5Var, this.f, w37Var, tq7Var, uceVar, un2Var, j, z, iyeVar.t, this.h));
            }
        }
        z = false;
        ewfVar.A(i, new rcf(context, dt4Var4, this.d, k4iVar, dv5Var, this.f, w37Var, tq7Var, uceVar, un2Var, j, z, iyeVar.t, this.h));
    }

    @Override // vy
    public final void c(int i) {
        if (i <= 0) {
            a(bb4.a(1001, new IllegalStateException("AssetLoader instances must provide at least 1 track.")));
            return;
        }
        synchronized (this.j.k) {
            ewf ewfVar = this.j.l;
            ((fye) ((ArrayList) ewfVar.b).get(this.a)).b = i;
        }
    }

    @Override // vy
    public final x0a d(dt4 dt4Var) {
        synchronized (this.j.k) {
            if (!this.j.l.t()) {
                return null;
            }
            final int b = t0i.b(dt4Var.t);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            evh.q(sparseBooleanArray.indexOfKey(b) >= 0);
            if (sparseBooleanArray.get(b)) {
                ewf ewfVar = this.j.l;
                ArrayList arrayList = (ArrayList) ewfVar.b;
                evh.p("Primary track can only be queried after all tracks are added.", ewfVar.t());
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        i = -1;
                        break;
                    }
                    if (((fye) arrayList.get(i)).a.indexOfKey(b) >= 0) {
                        break;
                    }
                    i++;
                }
                if (i == this.a) {
                    b(dt4Var);
                }
            } else {
                e(b);
            }
            a1a a1aVar = (a1a) ((SparseArray) this.j.l.c).get(b);
            if (a1aVar == null) {
                return null;
            }
            final hd5 j = a1aVar.j(this.b, dt4Var, this.a);
            u08 u08Var = new u08() { // from class: gye
                @Override // u08
                public final void c(jy3 jy3Var, long j2, dt4 dt4Var2, boolean z) {
                    hye hyeVar = hye.this;
                    int i2 = b;
                    hd5 hd5Var = j;
                    iye iyeVar = hyeVar.j;
                    if (iyeVar.c) {
                        synchronized (iyeVar.k) {
                            if (((fye) ((ArrayList) hyeVar.j.l.b).get(hyeVar.a)).a.size() <= 1 || i2 != 2) {
                                ((ky3) hyeVar.c.b.get(hyeVar.a)).getClass();
                                evh.p("MediaItem duration required for sequence looping could not be extracted.", j2 != -9223372036854775807L);
                                hyeVar.i += j2;
                                synchronized (hyeVar.j.p) {
                                    if (z) {
                                        hyeVar.j.x--;
                                    }
                                    iye iyeVar2 = hyeVar.j;
                                    boolean z2 = iyeVar2.x == 0;
                                    long j3 = hyeVar.i;
                                    long j4 = iyeVar2.w;
                                    if (j3 > j4 || z2) {
                                        iyeVar2.w = Math.max(j3, j4);
                                        for (int i3 = 0; i3 < hyeVar.j.j.size(); i3++) {
                                            ((lga) hyeVar.j.j.get(i3)).getClass();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    hd5Var.c(jy3Var, j2, dt4Var2, z);
                }
            };
            HashMap hashMap = ((lga) this.j.j.get(this.a)).h;
            evh.f(b == 1 || b == 2);
            evh.f(hashMap.get(Integer.valueOf(b)) == null);
            hashMap.put(Integer.valueOf(b), u08Var);
            SparseIntArray sparseIntArray = (SparseIntArray) this.j.l.e;
            String str = t7f.a;
            sparseIntArray.put(b, sparseIntArray.indexOfKey(b) >= 0 ? sparseIntArray.get(b) + 1 : 1);
            ewf ewfVar2 = this.j.l;
            ArrayList arrayList2 = (ArrayList) ewfVar2.b;
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (((fye) arrayList2.get(i3)).a.indexOfKey(b) >= 0) {
                    i2++;
                }
            }
            if (((SparseIntArray) ewfVar2.e).get(b) == i2) {
                this.j.e();
                this.j.i.c(2, a1aVar).b();
            }
            return j;
        }
    }

    public final void e(int i) {
        iye iyeVar = this.j;
        ewf ewfVar = iyeVar.l;
        evh.q(((a1a) ((SparseArray) ewfVar.c).get(i)) == null);
        dv5 dv5Var = this.c.b;
        int i2 = this.a;
        evh.e("Gaps can not be transmuxed.", !((ky3) dv5Var.get(i2)).a());
        SparseArray sparseArray = ((fye) ((ArrayList) ewfVar.b).get(i2)).a;
        String str = t7f.a;
        evh.q(sparseArray.indexOfKey(i) >= 0);
        ewfVar.A(i, new p64((dt4) sparseArray.get(i), this.d, iyeVar.n, this.g, iyeVar.g));
    }

    @Override // vy
    public final boolean g(int i, dt4 dt4Var) {
        boolean h;
        int b = t0i.b(dt4Var.t);
        synchronized (this.j.k) {
            ewf ewfVar = this.j.l;
            int i2 = this.a;
            ewfVar.getClass();
            int b2 = t0i.b(dt4Var.t);
            SparseArray sparseArray = ((fye) ((ArrayList) ewfVar.b).get(i2)).a;
            evh.q(!(sparseArray.indexOfKey(b2) >= 0));
            sparseArray.put(b2, dt4Var);
            if (this.j.l.t()) {
                ArrayList arrayList = (ArrayList) this.j.l.b;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    SparseArray sparseArray2 = ((fye) arrayList.get(i5)).a;
                    if (sparseArray2.indexOfKey(1) >= 0) {
                        i3 = 1;
                    }
                    if (sparseArray2.indexOfKey(2) >= 0) {
                        i4 = 1;
                    }
                }
                int i6 = i3 + i4;
                tq7 tq7Var = this.j.n;
                if (tq7Var.m != 2) {
                    evh.p("The track count cannot be changed after adding track formats.", tq7Var.d.size() == 0);
                    tq7Var.s = i6;
                }
                ((AtomicInteger) this.g.e).set(i6);
            }
            h = h(i, dt4Var);
            if (!h && t0i.b(dt4Var.t) == 2) {
                tq7 tq7Var2 = this.j.n;
                float c = t0i.c(dt4Var, this.b.f.b);
                if (c == 90.0f || c == 180.0f || c == 270.0f) {
                    int round = 360 - Math.round(c);
                    evh.p("The additional rotation cannot be changed after adding track formats.", tq7Var2.d.size() == 0 || tq7Var2.r == round);
                    tq7Var2.r = round;
                }
            }
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.j.l.d;
            if (sparseBooleanArray.indexOfKey(b) >= 0) {
                evh.q(h == sparseBooleanArray.get(b));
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
    public final boolean h(int i, dt4 dt4Var) {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        iye iyeVar = this.j;
        boolean z4 = iyeVar.u;
        w37 w37Var = iyeVar.d;
        boolean z5 = true;
        boolean z6 = (i & 1) != 0;
        int b = t0i.b(dt4Var.t);
        if (!z6) {
            return true;
        }
        aye ayeVar = this.d;
        int i2 = this.a;
        gt2 gt2Var = this.c;
        if (b == 1) {
            tq7 tq7Var = iyeVar.n;
            dv5 dv5Var = gt2Var.b;
            if (dv5Var.size() > 1 || ((ky3) dv5Var.get(i2)).a.d > 1) {
                return true;
            }
            dv5 dv5Var2 = gt2Var.b;
            int i3 = 0;
            while (true) {
                if (i3 >= dv5Var2.size()) {
                    z3 = false;
                    break;
                }
                if (((ky3) dv5Var2.get(i3)).a()) {
                    z3 = true;
                    break;
                }
                i3++;
            }
            if (z3 || w37Var.f()) {
                return true;
            }
            String str2 = ayeVar.b;
            if (str2 != null && !str2.equals(dt4Var.t)) {
                return true;
            }
            if ((ayeVar.b == null && !tq7Var.d(dt4Var.t)) || !((jy3) ((ky3) dv5Var.get(i2)).a.get(0)).f.a.isEmpty() || !gt2Var.d.a.isEmpty()) {
                return true;
            }
        } else if (b == 2) {
            tq7 tq7Var2 = iyeVar.n;
            dv5 dv5Var3 = gt2Var.b;
            if (dv5Var3.size() > 1 || ((ky3) dv5Var3.get(i2)).a.d > 1) {
                z = !gt2Var.e;
            } else {
                if (!w37Var.c() && ayeVar.d == 0 && (((str = ayeVar.c) == null || str.equals(dt4Var.t) || str.equals(rt6.c(dt4Var))) && ((str != null || tq7Var2.d(dt4Var.t) || tq7Var2.d(rt6.c(dt4Var))) && dt4Var.I == 1.0f))) {
                    jy3 jy3Var = (jy3) ((ky3) dv5Var3.get(i2)).a.get(0);
                    bv5 bv5Var = new bv5(4);
                    bv5Var.d(jy3Var.f.b);
                    bv5Var.d(gt2Var.d.b);
                    oh9 g = bv5Var.g();
                    if (g.isEmpty() || t0i.c(dt4Var, g) != -1.0f) {
                        z = false;
                    }
                }
                z = true;
            }
            if (!z) {
                nz6 nz6Var = this.b.a;
                if (!z4) {
                    dz6 dz6Var = nz6Var.e;
                    if (dz6Var.a > 0) {
                    }
                }
                z2 = false;
                if (z4 && z2) {
                    z5 = false;
                }
                evh.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", dt4Var);
                return z2;
            }
            z2 = true;
            if (z4) {
                z5 = false;
            }
            evh.s(z5, "Transcoding is required for track %s but MP4 edit list trimming is enabled. Disable mp4EditListTrimEnabled or ensure this track does not require transcoding.", dt4Var);
            return z2;
        }
        return false;
    }

    @Override // vy
    public final void f(long j) {
    }
}
