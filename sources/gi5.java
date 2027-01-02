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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gi5 {
    public final gb3 a;
    public final p63 b;
    public final p63 c;
    public final abb d;
    public final dj5[] e;
    public final wo4[] f;
    public final kb3 g;
    public final hi5 h;
    public final l8f i;
    public final List j;
    public final yi8 l;
    public boolean m;
    public cj0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public z64 s;
    public final se3 k = new se3();
    public byte[] n = ojf.b;
    public long t = -9223372036854775807L;

    public gi5(gb3 gb3Var, kb3 kb3Var, dj5[] dj5VarArr, wo4[] wo4VarArr, o53 o53Var, m9f m9fVar, abb abbVar, List list, yi8 yi8Var) {
        this.a = gb3Var;
        this.g = kb3Var;
        this.h = kb3Var.y;
        this.e = dj5VarArr;
        this.f = wo4VarArr;
        this.d = abbVar;
        this.j = list;
        this.l = yi8Var;
        n63 n63Var = (n63) o53Var.b;
        p63 createDataSource = n63Var.createDataSource();
        this.b = createDataSource;
        if (m9fVar != null) {
            createDataSource.addTransferListener(m9fVar);
        }
        this.c = n63Var.createDataSource();
        this.i = new l8f("", wo4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < dj5VarArr.length; i++) {
            if ((wo4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        l8f l8fVar = this.i;
        int[] f = k1i.f(arrayList);
        ei5 ei5Var = new ei5(0, l8fVar, f);
        ei5Var.h = ei5Var.e(l8fVar.d[f[0]]);
        this.s = ei5Var;
    }

    public static fi5 f(si5 si5Var, long j, int i) {
        long j2 = si5Var.k;
        xp5 xp5Var = si5Var.s;
        int i2 = (int) (j - j2);
        xp5 xp5Var2 = si5Var.r;
        if (i2 == xp5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < xp5Var.size()) {
                return new fi5((qi5) xp5Var.get(i), j, i);
            }
            return null;
        }
        pi5 pi5Var = (pi5) xp5Var2.get(i2);
        if (i == -1) {
            return new fi5(pi5Var, j, -1);
        }
        if (i < pi5Var.y.size()) {
            return new fi5((qi5) pi5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < xp5Var2.size()) {
            return new fi5((qi5) xp5Var2.get(i3), j + 1, -1);
        }
        if (xp5Var.isEmpty()) {
            return null;
        }
        return new fi5((qi5) xp5Var.get(0), j + 1, 0);
    }

    public final pb6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        kb3 kb3Var = this.g;
        jb3 jb3Var = (jb3) kb3Var.d.get(uri);
        dj5 dj5Var = jb3Var != null ? jb3Var.a : null;
        dj5Var.getClass();
        HashMap hashMap = dj5Var.b;
        int size = hashMap.size();
        ugf it = jq5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (kb3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        hi5 hi5Var = this.h;
        if (hi5Var != null && hi5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new pb6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final fo6[] b(ii5 ii5Var, long j) {
        List list;
        gi5 gi5Var = this;
        ii5 ii5Var2 = ii5Var;
        int a = ii5Var2 == null ? -1 : gi5Var.i.a(ii5Var2.d);
        int length = gi5Var.s.length();
        fo6[] fo6VarArr = new fo6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = gi5Var.s.j(i);
            Uri b = gi5Var.e[j2].b();
            kb3 kb3Var = gi5Var.g;
            if (kb3Var.g(b)) {
                si5 b2 = kb3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - kb3Var.P;
                Pair e = gi5Var.e(ii5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                xp5 xp5Var = b2.s;
                xp5 xp5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || xp5Var2.size() < i2) {
                    sn4 sn4Var = xp5.b;
                    list = da9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < xp5Var2.size()) {
                        if (intValue != -1) {
                            pi5 pi5Var = (pi5) xp5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(pi5Var);
                            } else if (intValue < pi5Var.y.size()) {
                                xp5 xp5Var3 = pi5Var.y;
                                arrayList.addAll(xp5Var3.subList(intValue, xp5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(xp5Var2.subList(i2, xp5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < xp5Var.size()) {
                            arrayList.addAll(xp5Var.subList(intValue, xp5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                fo6VarArr[i] = new di5(j3, list);
            } else {
                fo6VarArr[i] = fo6.z;
            }
            i++;
            gi5Var = this;
            ii5Var2 = ii5Var;
            z = false;
        }
        return fo6VarArr;
    }

    public final int c(ii5 ii5Var) {
        int i = ii5Var.I;
        if (i == -1) {
            return 1;
        }
        si5 b = this.g.b(ii5Var.y, false);
        b.getClass();
        xp5 xp5Var = b.r;
        int i2 = (int) (ii5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        xp5 xp5Var2 = i2 < xp5Var.size() ? ((pi5) xp5Var.get(i2)).y : b.s;
        if (i >= xp5Var2.size()) {
            return 2;
        }
        ni5 ni5Var = (ni5) xp5Var2.get(i);
        if (ni5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(yei.c(b.a, ni5Var.a)), ii5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        z64 z64Var = this.s;
        int length = z64Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = z64Var.j(i2);
            dj5[] dj5VarArr = this.e;
            kb3 kb3Var = this.g;
            if (z) {
                if (!z64Var.a(i2, j) && !kb3Var.e(j, dj5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!z64Var.a(i2, j) && !kb3Var.f(dj5VarArr[j2], j)) {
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
    public final Pair e(ii5 ii5Var, boolean z, si5 si5Var, long j, long j2) {
        xp5 xp5Var;
        boolean z2 = true;
        if (ii5Var != null) {
            long j3 = ii5Var.s;
            int i = ii5Var.I;
            if (!z) {
                if (!ii5Var.b0) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = ii5Var.c();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = si5Var.u;
        long j5 = si5Var.k;
        xp5 xp5Var2 = si5Var.s;
        xp5 xp5Var3 = si5Var.r;
        long j6 = j + j4;
        long j7 = (ii5Var == null || this.r) ? j2 : ii5Var.h;
        if (!si5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + xp5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        kb3 kb3Var = this.g;
        int i2 = 0;
        if (kb3Var.O && ii5Var != null) {
            z2 = false;
        }
        int d = ojf.d(xp5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!kb3Var.O) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!xp5Var3.isEmpty()) {
                pi5 pi5Var = (pi5) xp5Var3.get(d);
                if (j8 < pi5Var.e + pi5Var.c) {
                    xp5Var = pi5Var.y;
                    while (true) {
                        if (i2 < xp5Var.size()) {
                            break;
                        }
                        ni5 ni5Var = (ni5) xp5Var.get(i2);
                        if (j8 >= ni5Var.e + ni5Var.c) {
                            i2++;
                        } else if (ni5Var.x) {
                            j9 += (xp5Var != xp5Var2 || xp5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            xp5Var = xp5Var2;
            while (true) {
                if (i2 < xp5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ci5 g(Uri uri, int i, boolean z) {
        ks4 ks4Var = (ks4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) ks4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        v63 v63Var = new v63(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        wo4 wo4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        ci5 ci5Var = new ci5(this.c, v63Var, 3, wo4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = ojf.b;
        }
        ci5Var.s = bArr2;
        return ci5Var;
    }
}
