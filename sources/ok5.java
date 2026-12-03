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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ok5 {
    public final id3 a;
    public final h93 b;
    public final h93 c;
    public final yw4 d;
    public final ml5[] e;
    public final er4[] f;
    public final md3 g;
    public final qk5 h;
    public final r7c i;
    public final List j;
    public final ol8 l;
    public boolean m;
    public ii0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public g94 s;
    public final gj4 k = new gj4((byte) 3);
    public byte[] n = hic.b;
    public long t = -9223372036854775807L;

    public ok5(id3 id3Var, md3 md3Var, ml5[] ml5VarArr, er4[] er4VarArr, vu2 vu2Var, t8c t8cVar, yw4 yw4Var, List list, ol8 ol8Var) {
        this.a = id3Var;
        this.g = md3Var;
        this.h = md3Var.y;
        this.e = ml5VarArr;
        this.f = er4VarArr;
        this.d = yw4Var;
        this.j = list;
        this.l = ol8Var;
        f93 f93Var = (f93) vu2Var.a;
        h93 createDataSource = f93Var.createDataSource();
        this.b = createDataSource;
        if (t8cVar != null) {
            createDataSource.addTransferListener(t8cVar);
        }
        this.c = f93Var.createDataSource();
        this.i = new r7c("", er4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ml5VarArr.length; i++) {
            if ((er4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        r7c r7cVar = this.i;
        int[] e = twe.e(arrayList);
        mk5 mk5Var = new mk5(0, r7cVar, e);
        mk5Var.h = mk5Var.e(r7cVar.d[e[0]]);
        this.s = mk5Var;
    }

    public static nk5 f(bl5 bl5Var, long j, int i) {
        long j2 = bl5Var.k;
        ks5 ks5Var = bl5Var.s;
        int i2 = (int) (j - j2);
        ks5 ks5Var2 = bl5Var.r;
        if (i2 == ks5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < ks5Var.size()) {
                return new nk5((zk5) ks5Var.get(i), j, i);
            }
            return null;
        }
        yk5 yk5Var = (yk5) ks5Var2.get(i2);
        if (i == -1) {
            return new nk5(yk5Var, j, -1);
        }
        if (i < yk5Var.y.size()) {
            return new nk5((zk5) yk5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < ks5Var2.size()) {
            return new nk5((zk5) ks5Var2.get(i3), j + 1, -1);
        }
        if (ks5Var.isEmpty()) {
            return null;
        }
        return new nk5((zk5) ks5Var.get(0), j + 1, 0);
    }

    public final he6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        md3 md3Var = this.g;
        ld3 ld3Var = (ld3) md3Var.d.get(uri);
        ml5 ml5Var = ld3Var != null ? ld3Var.a : null;
        ml5Var.getClass();
        HashMap hashMap = ml5Var.b;
        int size = hashMap.size();
        vfc it = ws5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (md3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        qk5 qk5Var = this.h;
        if (qk5Var != null && qk5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new he6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final gq6[] b(rk5 rk5Var, long j) {
        List list;
        ok5 ok5Var = this;
        rk5 rk5Var2 = rk5Var;
        int a = rk5Var2 == null ? -1 : ok5Var.i.a(rk5Var2.d);
        int length = ok5Var.s.length();
        gq6[] gq6VarArr = new gq6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = ok5Var.s.j(i);
            Uri b = ok5Var.e[j2].b();
            md3 md3Var = ok5Var.g;
            if (md3Var.g(b)) {
                bl5 b2 = md3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - md3Var.M;
                Pair e = ok5Var.e(rk5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                ks5 ks5Var = b2.s;
                ks5 ks5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || ks5Var2.size() < i2) {
                    is5 is5Var = ks5.b;
                    list = te9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < ks5Var2.size()) {
                        if (intValue != -1) {
                            yk5 yk5Var = (yk5) ks5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(yk5Var);
                            } else if (intValue < yk5Var.y.size()) {
                                ks5 ks5Var3 = yk5Var.y;
                                arrayList.addAll(ks5Var3.subList(intValue, ks5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(ks5Var2.subList(i2, ks5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < ks5Var.size()) {
                            arrayList.addAll(ks5Var.subList(intValue, ks5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                gq6VarArr[i] = new lk5(j3, list);
            } else {
                gq6VarArr[i] = gq6.z;
            }
            i++;
            ok5Var = this;
            rk5Var2 = rk5Var;
            z = false;
        }
        return gq6VarArr;
    }

    public final int c(rk5 rk5Var) {
        int i = rk5Var.F;
        if (i == -1) {
            return 1;
        }
        bl5 b = this.g.b(rk5Var.y, false);
        b.getClass();
        ks5 ks5Var = b.r;
        int i2 = (int) (rk5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        ks5 ks5Var2 = i2 < ks5Var.size() ? ((yk5) ks5Var.get(i2)).y : b.s;
        if (i >= ks5Var2.size()) {
            return 2;
        }
        wk5 wk5Var = (wk5) ks5Var2.get(i);
        if (wk5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(z8f.c(b.a, wk5Var.a)), rk5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        g94 g94Var = this.s;
        int length = g94Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = g94Var.j(i2);
            ml5[] ml5VarArr = this.e;
            md3 md3Var = this.g;
            if (z) {
                if (!g94Var.a(i2, j) && !md3Var.e(j, ml5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!g94Var.a(i2, j) && !md3Var.f(ml5VarArr[j2], j)) {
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
    public final Pair e(rk5 rk5Var, boolean z, bl5 bl5Var, long j, long j2) {
        ks5 ks5Var;
        boolean z2 = true;
        if (rk5Var != null) {
            long j3 = rk5Var.s;
            int i = rk5Var.F;
            if (!z) {
                if (!rk5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = rk5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = bl5Var.u;
        long j5 = bl5Var.k;
        ks5 ks5Var2 = bl5Var.s;
        ks5 ks5Var3 = bl5Var.r;
        long j6 = j + j4;
        long j7 = (rk5Var == null || this.r) ? j2 : rk5Var.h;
        if (!bl5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + ks5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        md3 md3Var = this.g;
        int i2 = 0;
        if (md3Var.L && rk5Var != null) {
            z2 = false;
        }
        int d = hic.d(ks5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!md3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!ks5Var3.isEmpty()) {
                yk5 yk5Var = (yk5) ks5Var3.get(d);
                if (j8 < yk5Var.e + yk5Var.c) {
                    ks5Var = yk5Var.y;
                    while (true) {
                        if (i2 < ks5Var.size()) {
                            break;
                        }
                        wk5 wk5Var = (wk5) ks5Var.get(i2);
                        if (j8 >= wk5Var.e + wk5Var.c) {
                            i2++;
                        } else if (wk5Var.x) {
                            j9 += (ks5Var != ks5Var2 || ks5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            ks5Var = ks5Var2;
            while (true) {
                if (i2 < ks5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final kk5 g(Uri uri, int i, boolean z) {
        ku4 ku4Var = (ku4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) ku4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        n93 n93Var = new n93(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        er4 er4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        kk5 kk5Var = new kk5(this.c, n93Var, 3, er4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = hic.b;
        }
        kk5Var.s = bArr2;
        return kk5Var;
    }
}
