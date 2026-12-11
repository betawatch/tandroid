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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fm5 {
    public final qd3 a;
    public final o93 b;
    public final o93 c;
    public final uj9 d;
    public final cn5[] e;
    public final sr4[] f;
    public final ud3 g;
    public final gm5 h;
    public final z9c i;
    public final List j;
    public final zn8 l;
    public boolean m;
    public ti0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public m94 s;
    public final av4 k = new av4((byte) 0);
    public byte[] n = nkc.b;
    public long t = -9223372036854775807L;

    public fm5(qd3 qd3Var, ud3 ud3Var, cn5[] cn5VarArr, sr4[] sr4VarArr, a55 a55Var, bbc bbcVar, uj9 uj9Var, List list, zn8 zn8Var) {
        this.a = qd3Var;
        this.g = ud3Var;
        this.h = ud3Var.y;
        this.e = cn5VarArr;
        this.f = sr4VarArr;
        this.d = uj9Var;
        this.j = list;
        this.l = zn8Var;
        m93 m93Var = (m93) a55Var.a;
        o93 createDataSource = m93Var.createDataSource();
        this.b = createDataSource;
        if (bbcVar != null) {
            createDataSource.addTransferListener(bbcVar);
        }
        this.c = m93Var.createDataSource();
        this.i = new z9c("", sr4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < cn5VarArr.length; i++) {
            if ((sr4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        z9c z9cVar = this.i;
        int[] e = aze.e(arrayList);
        dm5 dm5Var = new dm5(0, z9cVar, e);
        dm5Var.h = dm5Var.e(z9cVar.d[e[0]]);
        this.s = dm5Var;
    }

    public static em5 f(rm5 rm5Var, long j, int i) {
        long j2 = rm5Var.k;
        bu5 bu5Var = rm5Var.s;
        int i2 = (int) (j - j2);
        bu5 bu5Var2 = rm5Var.r;
        if (i2 == bu5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < bu5Var.size()) {
                return new em5((pm5) bu5Var.get(i), j, i);
            }
            return null;
        }
        om5 om5Var = (om5) bu5Var2.get(i2);
        if (i == -1) {
            return new em5(om5Var, j, -1);
        }
        if (i < om5Var.y.size()) {
            return new em5((pm5) om5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < bu5Var2.size()) {
            return new em5((pm5) bu5Var2.get(i3), j + 1, -1);
        }
        if (bu5Var.isEmpty()) {
            return null;
        }
        return new em5((pm5) bu5Var.get(0), j + 1, 0);
    }

    public final ag6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ud3 ud3Var = this.g;
        td3 td3Var = (td3) ud3Var.d.get(uri);
        cn5 cn5Var = td3Var != null ? td3Var.a : null;
        cn5Var.getClass();
        HashMap hashMap = cn5Var.b;
        int size = hashMap.size();
        bic it = nu5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (ud3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        gm5 gm5Var = this.h;
        if (gm5Var != null && gm5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new ag6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final bs6[] b(hm5 hm5Var, long j) {
        List list;
        fm5 fm5Var = this;
        hm5 hm5Var2 = hm5Var;
        int a = hm5Var2 == null ? -1 : fm5Var.i.a(hm5Var2.d);
        int length = fm5Var.s.length();
        bs6[] bs6VarArr = new bs6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = fm5Var.s.j(i);
            Uri b = fm5Var.e[j2].b();
            ud3 ud3Var = fm5Var.g;
            if (ud3Var.g(b)) {
                rm5 b2 = ud3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - ud3Var.M;
                Pair e = fm5Var.e(hm5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                bu5 bu5Var = b2.s;
                bu5 bu5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || bu5Var2.size() < i2) {
                    zt5 zt5Var = bu5.b;
                    list = dh9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < bu5Var2.size()) {
                        if (intValue != -1) {
                            om5 om5Var = (om5) bu5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(om5Var);
                            } else if (intValue < om5Var.y.size()) {
                                bu5 bu5Var3 = om5Var.y;
                                arrayList.addAll(bu5Var3.subList(intValue, bu5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(bu5Var2.subList(i2, bu5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < bu5Var.size()) {
                            arrayList.addAll(bu5Var.subList(intValue, bu5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                bs6VarArr[i] = new cm5(j3, list);
            } else {
                bs6VarArr[i] = bs6.z;
            }
            i++;
            fm5Var = this;
            hm5Var2 = hm5Var;
            z = false;
        }
        return bs6VarArr;
    }

    public final int c(hm5 hm5Var) {
        int i = hm5Var.F;
        if (i == -1) {
            return 1;
        }
        rm5 b = this.g.b(hm5Var.y, false);
        b.getClass();
        bu5 bu5Var = b.r;
        int i2 = (int) (hm5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        bu5 bu5Var2 = i2 < bu5Var.size() ? ((om5) bu5Var.get(i2)).y : b.s;
        if (i >= bu5Var2.size()) {
            return 2;
        }
        mm5 mm5Var = (mm5) bu5Var2.get(i);
        if (mm5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(lbf.c(b.a, mm5Var.a)), hm5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        m94 m94Var = this.s;
        int length = m94Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = m94Var.j(i2);
            cn5[] cn5VarArr = this.e;
            ud3 ud3Var = this.g;
            if (z) {
                if (!m94Var.a(i2, j) && !ud3Var.e(j, cn5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!m94Var.a(i2, j) && !ud3Var.f(cn5VarArr[j2], j)) {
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
    public final Pair e(hm5 hm5Var, boolean z, rm5 rm5Var, long j, long j2) {
        bu5 bu5Var;
        boolean z2 = true;
        if (hm5Var != null) {
            long j3 = hm5Var.s;
            int i = hm5Var.F;
            if (!z) {
                if (!hm5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = hm5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = rm5Var.u;
        long j5 = rm5Var.k;
        bu5 bu5Var2 = rm5Var.s;
        bu5 bu5Var3 = rm5Var.r;
        long j6 = j + j4;
        long j7 = (hm5Var == null || this.r) ? j2 : hm5Var.h;
        if (!rm5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + bu5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        ud3 ud3Var = this.g;
        int i2 = 0;
        if (ud3Var.L && hm5Var != null) {
            z2 = false;
        }
        int d = nkc.d(bu5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!ud3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!bu5Var3.isEmpty()) {
                om5 om5Var = (om5) bu5Var3.get(d);
                if (j8 < om5Var.e + om5Var.c) {
                    bu5Var = om5Var.y;
                    while (true) {
                        if (i2 < bu5Var.size()) {
                            break;
                        }
                        mm5 mm5Var = (mm5) bu5Var.get(i2);
                        if (j8 >= mm5Var.e + mm5Var.c) {
                            i2++;
                        } else if (mm5Var.x) {
                            j9 += (bu5Var != bu5Var2 || bu5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            bu5Var = bu5Var2;
            while (true) {
                if (i2 < bu5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final bm5 g(Uri uri, int i, boolean z) {
        zu4 zu4Var = (zu4) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) zu4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        u93 u93Var = new u93(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        sr4 sr4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        bm5 bm5Var = new bm5(this.c, u93Var, 3, sr4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = nkc.b;
        }
        bm5Var.s = bArr2;
        return bm5Var;
    }
}
