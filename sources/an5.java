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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class an5 {
    public final ee3 a;
    public final ca3 b;
    public final ca3 c;
    public final hx8 d;
    public final xn5[] e;
    public final fs4[] f;
    public final ie3 g;
    public final bn5 h;
    public final sbc i;
    public final List j;
    public final zo8 l;
    public boolean m;
    public ti0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public aa4 s;
    public final t64 k = new t64((byte) 4);
    public byte[] n = gmc.b;
    public long t = -9223372036854775807L;

    public an5(ee3 ee3Var, ie3 ie3Var, xn5[] xn5VarArr, fs4[] fs4VarArr, ui9 ui9Var, ucc uccVar, hx8 hx8Var, List list, zo8 zo8Var) {
        this.a = ee3Var;
        this.g = ie3Var;
        this.h = ie3Var.y;
        this.e = xn5VarArr;
        this.f = fs4VarArr;
        this.d = hx8Var;
        this.j = list;
        this.l = zo8Var;
        aa3 aa3Var = (aa3) ui9Var.a;
        ca3 createDataSource = aa3Var.createDataSource();
        this.b = createDataSource;
        if (uccVar != null) {
            createDataSource.addTransferListener(uccVar);
        }
        this.c = aa3Var.createDataSource();
        this.i = new sbc("", fs4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < xn5VarArr.length; i++) {
            if ((fs4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        sbc sbcVar = this.i;
        int[] e = v0f.e(arrayList);
        ym5 ym5Var = new ym5(0, sbcVar, e);
        ym5Var.h = ym5Var.e(sbcVar.d[e[0]]);
        this.s = ym5Var;
    }

    public static zm5 f(mn5 mn5Var, long j, int i) {
        long j2 = mn5Var.k;
        wu5 wu5Var = mn5Var.s;
        int i2 = (int) (j - j2);
        wu5 wu5Var2 = mn5Var.r;
        if (i2 == wu5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < wu5Var.size()) {
                return new zm5((kn5) wu5Var.get(i), j, i);
            }
            return null;
        }
        jn5 jn5Var = (jn5) wu5Var2.get(i2);
        if (i == -1) {
            return new zm5(jn5Var, j, -1);
        }
        if (i < jn5Var.y.size()) {
            return new zm5((kn5) jn5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < wu5Var2.size()) {
            return new zm5((kn5) wu5Var2.get(i3), j + 1, -1);
        }
        if (wu5Var.isEmpty()) {
            return null;
        }
        return new zm5((kn5) wu5Var.get(0), j + 1, 0);
    }

    public final wg6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ie3 ie3Var = this.g;
        he3 he3Var = (he3) ie3Var.d.get(uri);
        xn5 xn5Var = he3Var != null ? he3Var.a : null;
        xn5Var.getClass();
        HashMap hashMap = xn5Var.b;
        int size = hashMap.size();
        ujc it = iv5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (ie3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        bn5 bn5Var = this.h;
        if (bn5Var != null && bn5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new wg6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final ws6[] b(cn5 cn5Var, long j) {
        List list;
        an5 an5Var = this;
        cn5 cn5Var2 = cn5Var;
        int a = cn5Var2 == null ? -1 : an5Var.i.a(cn5Var2.d);
        int length = an5Var.s.length();
        ws6[] ws6VarArr = new ws6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = an5Var.s.j(i);
            Uri b = an5Var.e[j2].b();
            ie3 ie3Var = an5Var.g;
            if (ie3Var.g(b)) {
                mn5 b2 = ie3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - ie3Var.M;
                Pair e = an5Var.e(cn5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                wu5 wu5Var = b2.s;
                wu5 wu5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || wu5Var2.size() < i2) {
                    uu5 uu5Var = wu5.b;
                    list = fi9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < wu5Var2.size()) {
                        if (intValue != -1) {
                            jn5 jn5Var = (jn5) wu5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(jn5Var);
                            } else if (intValue < jn5Var.y.size()) {
                                wu5 wu5Var3 = jn5Var.y;
                                arrayList.addAll(wu5Var3.subList(intValue, wu5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(wu5Var2.subList(i2, wu5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < wu5Var.size()) {
                            arrayList.addAll(wu5Var.subList(intValue, wu5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                ws6VarArr[i] = new xm5(j3, list);
            } else {
                ws6VarArr[i] = ws6.z;
            }
            i++;
            an5Var = this;
            cn5Var2 = cn5Var;
            z = false;
        }
        return ws6VarArr;
    }

    public final int c(cn5 cn5Var) {
        int i = cn5Var.F;
        if (i == -1) {
            return 1;
        }
        mn5 b = this.g.b(cn5Var.y, false);
        b.getClass();
        wu5 wu5Var = b.r;
        int i2 = (int) (cn5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        wu5 wu5Var2 = i2 < wu5Var.size() ? ((jn5) wu5Var.get(i2)).y : b.s;
        if (i >= wu5Var2.size()) {
            return 2;
        }
        hn5 hn5Var = (hn5) wu5Var2.get(i);
        if (hn5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(edf.c(b.a, hn5Var.a)), cn5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        aa4 aa4Var = this.s;
        int length = aa4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = aa4Var.j(i2);
            xn5[] xn5VarArr = this.e;
            ie3 ie3Var = this.g;
            if (z) {
                if (!aa4Var.a(i2, j) && !ie3Var.e(j, xn5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!aa4Var.a(i2, j) && !ie3Var.f(xn5VarArr[j2], j)) {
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
    public final Pair e(cn5 cn5Var, boolean z, mn5 mn5Var, long j, long j2) {
        wu5 wu5Var;
        boolean z2 = true;
        if (cn5Var != null) {
            long j3 = cn5Var.s;
            int i = cn5Var.F;
            if (!z) {
                if (!cn5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = cn5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = mn5Var.u;
        long j5 = mn5Var.k;
        wu5 wu5Var2 = mn5Var.s;
        wu5 wu5Var3 = mn5Var.r;
        long j6 = j + j4;
        long j7 = (cn5Var == null || this.r) ? j2 : cn5Var.h;
        if (!mn5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + wu5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        ie3 ie3Var = this.g;
        int i2 = 0;
        if (ie3Var.L && cn5Var != null) {
            z2 = false;
        }
        int d = gmc.d(wu5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!ie3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!wu5Var3.isEmpty()) {
                jn5 jn5Var = (jn5) wu5Var3.get(d);
                if (j8 < jn5Var.e + jn5Var.c) {
                    wu5Var = jn5Var.y;
                    while (true) {
                        if (i2 < wu5Var.size()) {
                            break;
                        }
                        hn5 hn5Var = (hn5) wu5Var.get(i2);
                        if (j8 >= hn5Var.e + hn5Var.c) {
                            i2++;
                        } else if (hn5Var.x) {
                            j9 += (wu5Var != wu5Var2 || wu5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            wu5Var = wu5Var2;
            while (true) {
                if (i2 < wu5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final wm5 g(Uri uri, int i, boolean z) {
        nv4 nv4Var = (nv4) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) nv4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        ia3 ia3Var = new ia3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        fs4 fs4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        wm5 wm5Var = new wm5(this.c, ia3Var, 3, fs4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = gmc.b;
        }
        wm5Var.s = bArr2;
        return wm5Var;
    }
}
