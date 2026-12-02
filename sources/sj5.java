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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class sj5 {
    public final oc3 a;
    public final n83 b;
    public final n83 c;
    public final xm8 d;
    public final qk5[] e;
    public final jq4[] f;
    public final sc3 g;
    public final uj5 h;
    public final y6c i;
    public final List j;
    public final yk8 l;
    public boolean m;
    public uh0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public k84 s;
    public final li4 k = new li4((byte) 3);
    public byte[] n = mhc.b;
    public long t = -9223372036854775807L;

    public sj5(oc3 oc3Var, sc3 sc3Var, qk5[] qk5VarArr, jq4[] jq4VarArr, l25 l25Var, a8c a8cVar, xm8 xm8Var, List list, yk8 yk8Var) {
        this.a = oc3Var;
        this.g = sc3Var;
        this.h = sc3Var.y;
        this.e = qk5VarArr;
        this.f = jq4VarArr;
        this.d = xm8Var;
        this.j = list;
        this.l = yk8Var;
        l83 l83Var = (l83) l25Var.a;
        n83 createDataSource = l83Var.createDataSource();
        this.b = createDataSource;
        if (a8cVar != null) {
            createDataSource.addTransferListener(a8cVar);
        }
        this.c = l83Var.createDataSource();
        this.i = new y6c("", jq4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < qk5VarArr.length; i++) {
            if ((jq4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        y6c y6cVar = this.i;
        int[] e = wve.e(arrayList);
        qj5 qj5Var = new qj5(0, y6cVar, e);
        qj5Var.h = qj5Var.e(y6cVar.d[e[0]]);
        this.s = qj5Var;
    }

    public static rj5 f(fk5 fk5Var, long j, int i) {
        long j2 = fk5Var.k;
        or5 or5Var = fk5Var.s;
        int i2 = (int) (j - j2);
        or5 or5Var2 = fk5Var.r;
        if (i2 == or5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < or5Var.size()) {
                return new rj5((dk5) or5Var.get(i), j, i);
            }
            return null;
        }
        ck5 ck5Var = (ck5) or5Var2.get(i2);
        if (i == -1) {
            return new rj5(ck5Var, j, -1);
        }
        if (i < ck5Var.y.size()) {
            return new rj5((dk5) ck5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < or5Var2.size()) {
            return new rj5((dk5) or5Var2.get(i3), j + 1, -1);
        }
        if (or5Var.isEmpty()) {
            return null;
        }
        return new rj5((dk5) or5Var.get(0), j + 1, 0);
    }

    public final ld6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        sc3 sc3Var = this.g;
        rc3 rc3Var = (rc3) sc3Var.d.get(uri);
        qk5 qk5Var = rc3Var != null ? rc3Var.a : null;
        qk5Var.getClass();
        HashMap hashMap = qk5Var.b;
        int size = hashMap.size();
        afc it = as5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (sc3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        uj5 uj5Var = this.h;
        if (uj5Var != null && uj5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new ld6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final lp6[] b(vj5 vj5Var, long j) {
        List list;
        sj5 sj5Var = this;
        vj5 vj5Var2 = vj5Var;
        int a = vj5Var2 == null ? -1 : sj5Var.i.a(vj5Var2.d);
        int length = sj5Var.s.length();
        lp6[] lp6VarArr = new lp6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = sj5Var.s.j(i);
            Uri b = sj5Var.e[j2].b();
            sc3 sc3Var = sj5Var.g;
            if (sc3Var.g(b)) {
                fk5 b2 = sc3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - sc3Var.M;
                Pair e = sj5Var.e(vj5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                or5 or5Var = b2.s;
                or5 or5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || or5Var2.size() < i2) {
                    mr5 mr5Var = or5.b;
                    list = de9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < or5Var2.size()) {
                        if (intValue != -1) {
                            ck5 ck5Var = (ck5) or5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(ck5Var);
                            } else if (intValue < ck5Var.y.size()) {
                                or5 or5Var3 = ck5Var.y;
                                arrayList.addAll(or5Var3.subList(intValue, or5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(or5Var2.subList(i2, or5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < or5Var.size()) {
                            arrayList.addAll(or5Var.subList(intValue, or5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                lp6VarArr[i] = new pj5(j3, list);
            } else {
                lp6VarArr[i] = lp6.z;
            }
            i++;
            sj5Var = this;
            vj5Var2 = vj5Var;
            z = false;
        }
        return lp6VarArr;
    }

    public final int c(vj5 vj5Var) {
        int i = vj5Var.F;
        if (i == -1) {
            return 1;
        }
        fk5 b = this.g.b(vj5Var.y, false);
        b.getClass();
        or5 or5Var = b.r;
        int i2 = (int) (vj5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        or5 or5Var2 = i2 < or5Var.size() ? ((ck5) or5Var.get(i2)).y : b.s;
        if (i >= or5Var2.size()) {
            return 2;
        }
        ak5 ak5Var = (ak5) or5Var2.get(i);
        if (ak5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(a8f.c(b.a, ak5Var.a)), vj5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        k84 k84Var = this.s;
        int length = k84Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = k84Var.j(i2);
            qk5[] qk5VarArr = this.e;
            sc3 sc3Var = this.g;
            if (z) {
                if (!k84Var.a(i2, j) && !sc3Var.e(j, qk5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!k84Var.a(i2, j) && !sc3Var.f(qk5VarArr[j2], j)) {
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
    public final Pair e(vj5 vj5Var, boolean z, fk5 fk5Var, long j, long j2) {
        or5 or5Var;
        boolean z2 = true;
        if (vj5Var != null) {
            long j3 = vj5Var.s;
            int i = vj5Var.F;
            if (!z) {
                if (!vj5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = vj5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = fk5Var.u;
        long j5 = fk5Var.k;
        or5 or5Var2 = fk5Var.s;
        or5 or5Var3 = fk5Var.r;
        long j6 = j + j4;
        long j7 = (vj5Var == null || this.r) ? j2 : vj5Var.h;
        if (!fk5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + or5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        sc3 sc3Var = this.g;
        int i2 = 0;
        if (sc3Var.L && vj5Var != null) {
            z2 = false;
        }
        int d = mhc.d(or5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!sc3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!or5Var3.isEmpty()) {
                ck5 ck5Var = (ck5) or5Var3.get(d);
                if (j8 < ck5Var.e + ck5Var.c) {
                    or5Var = ck5Var.y;
                    while (true) {
                        if (i2 < or5Var.size()) {
                            break;
                        }
                        ak5 ak5Var = (ak5) or5Var.get(i2);
                        if (j8 >= ak5Var.e + ak5Var.c) {
                            i2++;
                        } else if (ak5Var.x) {
                            j9 += (or5Var != or5Var2 || or5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            or5Var = or5Var2;
            while (true) {
                if (i2 < or5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final oj5 g(Uri uri, int i, boolean z) {
        pt4 pt4Var = (pt4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) pt4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        t83 t83Var = new t83(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        jq4 jq4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        oj5 oj5Var = new oj5(this.c, t83Var, 3, jq4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = mhc.b;
        }
        oj5Var.s = bArr2;
        return oj5Var;
    }
}
