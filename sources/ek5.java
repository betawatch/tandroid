// default package

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ek5 {
    public final kc3 a;
    public final t73 b;
    public final t73 c;
    public final m59 d;
    public final bl5[] e;
    public final qq4[] f;
    public final oc3 g;
    public final fk5 h;
    public final i8f i;
    public final List j;
    public final sl8 l;
    public boolean m;
    public dj0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public r84 s;
    public final ej4 k = new ej4((byte) 3);
    public byte[] n = pjf.b;
    public long t = -9223372036854775807L;

    public ek5(kc3 kc3Var, oc3 oc3Var, bl5[] bl5VarArr, qq4[] qq4VarArr, tq9 tq9Var, l9f l9fVar, m59 m59Var, List list, sl8 sl8Var) {
        this.a = kc3Var;
        this.g = oc3Var;
        this.h = oc3Var.y;
        this.e = bl5VarArr;
        this.f = qq4VarArr;
        this.d = m59Var;
        this.j = list;
        this.l = sl8Var;
        r73 r73Var = (r73) tq9Var.b;
        t73 createDataSource = r73Var.createDataSource();
        this.b = createDataSource;
        if (l9fVar != null) {
            createDataSource.addTransferListener(l9fVar);
        }
        this.c = r73Var.createDataSource();
        this.i = new i8f("", qq4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bl5VarArr.length; i++) {
            if ((qq4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        i8f i8fVar = this.i;
        int[] f = h1i.f(arrayList);
        ck5 ck5Var = new ck5(0, i8fVar, f);
        ck5Var.h = ck5Var.e(i8fVar.d[f[0]]);
        this.s = ck5Var;
    }

    public static dk5 f(qk5 qk5Var, long j, int i) {
        long j2 = qk5Var.k;
        vr5 vr5Var = qk5Var.s;
        int i2 = (int) (j - j2);
        vr5 vr5Var2 = qk5Var.r;
        if (i2 == vr5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < vr5Var.size()) {
                return new dk5((ok5) vr5Var.get(i), j, i);
            }
            return null;
        }
        nk5 nk5Var = (nk5) vr5Var2.get(i2);
        if (i == -1) {
            return new dk5(nk5Var, j, -1);
        }
        if (i < nk5Var.y.size()) {
            return new dk5((ok5) nk5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < vr5Var2.size()) {
            return new dk5((ok5) vr5Var2.get(i3), j + 1, -1);
        }
        if (vr5Var.isEmpty()) {
            return null;
        }
        return new dk5((ok5) vr5Var.get(0), j + 1, 0);
    }

    public final rd6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        oc3 oc3Var = this.g;
        nc3 nc3Var = (nc3) oc3Var.d.get(uri);
        bl5 bl5Var = nc3Var != null ? nc3Var.a : null;
        bl5Var.getClass();
        HashMap hashMap = bl5Var.b;
        int size = hashMap.size();
        vgf it = hs5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (oc3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        fk5 fk5Var = this.h;
        if (fk5Var != null && fk5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new rd6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final lq6[] b(gk5 gk5Var, long j) {
        List list;
        ek5 ek5Var = this;
        gk5 gk5Var2 = gk5Var;
        int a = gk5Var2 == null ? -1 : ek5Var.i.a(gk5Var2.d);
        int length = ek5Var.s.length();
        lq6[] lq6VarArr = new lq6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = ek5Var.s.j(i);
            Uri b = ek5Var.e[j2].b();
            oc3 oc3Var = ek5Var.g;
            if (oc3Var.g(b)) {
                qk5 b2 = oc3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - oc3Var.P;
                Pair e = ek5Var.e(gk5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                vr5 vr5Var = b2.s;
                vr5 vr5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || vr5Var2.size() < i2) {
                    mp4 mp4Var = vr5.b;
                    list = wd9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < vr5Var2.size()) {
                        if (intValue != -1) {
                            nk5 nk5Var = (nk5) vr5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(nk5Var);
                            } else if (intValue < nk5Var.y.size()) {
                                vr5 vr5Var3 = nk5Var.y;
                                arrayList.addAll(vr5Var3.subList(intValue, vr5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(vr5Var2.subList(i2, vr5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < vr5Var.size()) {
                            arrayList.addAll(vr5Var.subList(intValue, vr5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                lq6VarArr[i] = new bk5(j3, list);
            } else {
                lq6VarArr[i] = lq6.z;
            }
            i++;
            ek5Var = this;
            gk5Var2 = gk5Var;
            z = false;
        }
        return lq6VarArr;
    }

    public final int c(gk5 gk5Var) {
        int i = gk5Var.I;
        if (i == -1) {
            return 1;
        }
        qk5 b = this.g.b(gk5Var.y, false);
        b.getClass();
        vr5 vr5Var = b.r;
        int i2 = (int) (gk5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        vr5 vr5Var2 = i2 < vr5Var.size() ? ((nk5) vr5Var.get(i2)).y : b.s;
        if (i >= vr5Var2.size()) {
            return 2;
        }
        lk5 lk5Var = (lk5) vr5Var2.get(i);
        if (lk5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(eei.c(b.a, lk5Var.a)), gk5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        r84 r84Var = this.s;
        int length = r84Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = r84Var.j(i2);
            bl5[] bl5VarArr = this.e;
            oc3 oc3Var = this.g;
            if (z) {
                if (!r84Var.a(i2, j) && !oc3Var.e(j, bl5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!r84Var.a(i2, j) && !oc3Var.f(bl5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d6 A[EDGE_INSN: B:58:0x00d6->B:60:0x00d6 BREAK  A[LOOP:0: B:44:0x00aa->B:48:0x00d3], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair e(gk5 gk5Var, boolean z, qk5 qk5Var, long j, long j2) {
        vr5 vr5Var;
        boolean z2 = true;
        if (gk5Var != null) {
            long j3 = gk5Var.s;
            int i = gk5Var.I;
            if (!z) {
                if (!gk5Var.b0) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = gk5Var.c();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = qk5Var.u;
        long j5 = qk5Var.k;
        vr5 vr5Var2 = qk5Var.s;
        vr5 vr5Var3 = qk5Var.r;
        long j6 = j + j4;
        long j7 = (gk5Var == null || this.r) ? j2 : gk5Var.h;
        if (!qk5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + vr5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        oc3 oc3Var = this.g;
        int i2 = 0;
        if (oc3Var.O && gk5Var != null) {
            z2 = false;
        }
        int d = pjf.d(vr5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!oc3Var.O) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!vr5Var3.isEmpty()) {
                nk5 nk5Var = (nk5) vr5Var3.get(d);
                if (j8 < nk5Var.e + nk5Var.c) {
                    vr5Var = nk5Var.y;
                    while (true) {
                        if (i2 < vr5Var.size()) {
                            break;
                        }
                        lk5 lk5Var = (lk5) vr5Var.get(i2);
                        if (j8 >= lk5Var.e + lk5Var.c) {
                            i2++;
                        } else if (lk5Var.x) {
                            j9 += (vr5Var != vr5Var2 || vr5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            vr5Var = vr5Var2;
            while (true) {
                if (i2 < vr5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ak5 g(Uri uri, int i, boolean z) {
        eu4 eu4Var = (eu4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) eu4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        z73 z73Var = new z73(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        qq4 qq4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        ak5 ak5Var = new ak5(this.c, z73Var, 3, qq4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = pjf.b;
        }
        ak5Var.s = bArr2;
        return ak5Var;
    }
}
