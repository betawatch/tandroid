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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qn5 {
    public final yd3 a;
    public final x93 b;
    public final x93 c;
    public final wh8 d;
    public final no5[] e;
    public final is4[] f;
    public final de3 g;
    public final rn5 h;
    public final sec i;
    public final List j;
    public final vq8 l;
    public boolean m;
    public ti0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public aa4 s;
    public final zd3 k = new zd3((byte) 9);
    public byte[] n = spc.b;
    public long t = -9223372036854775807L;

    public qn5(yd3 yd3Var, de3 de3Var, no5[] no5VarArr, is4[] is4VarArr, mnd mndVar, ufc ufcVar, wh8 wh8Var, List list, vq8 vq8Var) {
        this.a = yd3Var;
        this.g = de3Var;
        this.h = de3Var.y;
        this.e = no5VarArr;
        this.f = is4VarArr;
        this.d = wh8Var;
        this.j = list;
        this.l = vq8Var;
        v93 v93Var = (v93) mndVar.b;
        x93 createDataSource = v93Var.createDataSource();
        this.b = createDataSource;
        if (ufcVar != null) {
            createDataSource.addTransferListener(ufcVar);
        }
        this.c = v93Var.createDataSource();
        this.i = new sec("", is4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < no5VarArr.length; i++) {
            if ((is4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        sec secVar = this.i;
        int[] e = p4f.e(arrayList);
        on5 on5Var = new on5(0, secVar, e);
        on5Var.h = on5Var.e(secVar.d[e[0]]);
        this.s = on5Var;
    }

    public static pn5 f(co5 co5Var, long j, int i) {
        long j2 = co5Var.k;
        lv5 lv5Var = co5Var.s;
        int i2 = (int) (j - j2);
        lv5 lv5Var2 = co5Var.r;
        if (i2 == lv5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < lv5Var.size()) {
                return new pn5((ao5) lv5Var.get(i), j, i);
            }
            return null;
        }
        zn5 zn5Var = (zn5) lv5Var2.get(i2);
        if (i == -1) {
            return new pn5(zn5Var, j, -1);
        }
        if (i < zn5Var.y.size()) {
            return new pn5((ao5) zn5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < lv5Var2.size()) {
            return new pn5((ao5) lv5Var2.get(i3), j + 1, -1);
        }
        if (lv5Var.isEmpty()) {
            return null;
        }
        return new pn5((ao5) lv5Var.get(0), j + 1, 0);
    }

    public final nh6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        de3 de3Var = this.g;
        ce3 ce3Var = (ce3) de3Var.d.get(uri);
        no5 no5Var = ce3Var != null ? ce3Var.a : null;
        no5Var.getClass();
        HashMap hashMap = no5Var.b;
        int size = hashMap.size();
        xmc it = xv5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (de3Var.f(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        rn5 rn5Var = this.h;
        if (rn5Var != null && rn5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new nh6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final du6[] b(sn5 sn5Var, long j) {
        List list;
        qn5 qn5Var = this;
        sn5 sn5Var2 = sn5Var;
        int a = sn5Var2 == null ? -1 : qn5Var.i.a(sn5Var2.d);
        int length = qn5Var.s.length();
        du6[] du6VarArr = new du6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = qn5Var.s.j(i);
            Uri b = qn5Var.e[j2].b();
            de3 de3Var = qn5Var.g;
            if (de3Var.h(b)) {
                co5 b2 = de3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - de3Var.M;
                Pair e = qn5Var.e(sn5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                lv5 lv5Var = b2.s;
                lv5 lv5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || lv5Var2.size() < i2) {
                    jv5 jv5Var = lv5.b;
                    list = gk9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < lv5Var2.size()) {
                        if (intValue != -1) {
                            zn5 zn5Var = (zn5) lv5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(zn5Var);
                            } else if (intValue < zn5Var.y.size()) {
                                lv5 lv5Var3 = zn5Var.y;
                                arrayList.addAll(lv5Var3.subList(intValue, lv5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(lv5Var2.subList(i2, lv5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < lv5Var.size()) {
                            arrayList.addAll(lv5Var.subList(intValue, lv5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                du6VarArr[i] = new nn5(j3, list);
            } else {
                du6VarArr[i] = du6.z;
            }
            i++;
            qn5Var = this;
            sn5Var2 = sn5Var;
            z = false;
        }
        return du6VarArr;
    }

    public final int c(sn5 sn5Var) {
        int i = sn5Var.F;
        if (i == -1) {
            return 1;
        }
        co5 b = this.g.b(sn5Var.y, false);
        b.getClass();
        lv5 lv5Var = b.r;
        int i2 = (int) (sn5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        lv5 lv5Var2 = i2 < lv5Var.size() ? ((zn5) lv5Var.get(i2)).y : b.s;
        if (i >= lv5Var2.size()) {
            return 2;
        }
        xn5 xn5Var = (xn5) lv5Var2.get(i);
        if (xn5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(ygf.c(b.a, xn5Var.a)), sn5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        aa4 aa4Var = this.s;
        int length = aa4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = aa4Var.j(i2);
            no5[] no5VarArr = this.e;
            de3 de3Var = this.g;
            if (z) {
                if (!aa4Var.a(i2, j) && !de3Var.f(j, no5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!aa4Var.a(i2, j) && !de3Var.g(no5VarArr[j2], j)) {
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
    public final Pair e(sn5 sn5Var, boolean z, co5 co5Var, long j, long j2) {
        lv5 lv5Var;
        boolean z2 = true;
        if (sn5Var != null) {
            long j3 = sn5Var.s;
            int i = sn5Var.F;
            if (!z) {
                if (!sn5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = sn5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = co5Var.u;
        long j5 = co5Var.k;
        lv5 lv5Var2 = co5Var.s;
        lv5 lv5Var3 = co5Var.r;
        long j6 = j + j4;
        long j7 = (sn5Var == null || this.r) ? j2 : sn5Var.h;
        if (!co5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + lv5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        de3 de3Var = this.g;
        int i2 = 0;
        if (de3Var.L && sn5Var != null) {
            z2 = false;
        }
        int d = spc.d(lv5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!de3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!lv5Var3.isEmpty()) {
                zn5 zn5Var = (zn5) lv5Var3.get(d);
                if (j8 < zn5Var.e + zn5Var.c) {
                    lv5Var = zn5Var.y;
                    while (true) {
                        if (i2 < lv5Var.size()) {
                            break;
                        }
                        xn5 xn5Var = (xn5) lv5Var.get(i2);
                        if (j8 >= xn5Var.e + xn5Var.c) {
                            i2++;
                        } else if (xn5Var.x) {
                            j9 += (lv5Var != lv5Var2 || lv5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            lv5Var = lv5Var2;
            while (true) {
                if (i2 < lv5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final mn5 g(Uri uri, int i, boolean z) {
        xv4 xv4Var = (xv4) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) xv4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        da3 da3Var = new da3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        is4 is4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        mn5 mn5Var = new mn5(this.c, da3Var, 3, is4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = spc.b;
        }
        mn5Var.s = bArr2;
        return mn5Var;
    }
}
