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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class in5 {
    public final ae3 a;
    public final i93 b;
    public final i93 c;
    public final whe d;
    public final fo5[] e;
    public final et4[] f;
    public final fe3 g;
    public final jn5 h;
    public final a0f i;
    public final List j;
    public final mq8 l;
    public boolean m;
    public jj0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public sa4 s;
    public final be3 k = new be3((byte) 8);
    public byte[] n = lbf.b;
    public long t = -9223372036854775807L;

    public in5(ae3 ae3Var, fe3 fe3Var, fo5[] fo5VarArr, et4[] et4VarArr, zd3 zd3Var, b1f b1fVar, whe wheVar, List list, mq8 mq8Var) {
        this.a = ae3Var;
        this.g = fe3Var;
        this.h = fe3Var.y;
        this.e = fo5VarArr;
        this.f = et4VarArr;
        this.d = wheVar;
        this.j = list;
        this.l = mq8Var;
        g93 g93Var = (g93) zd3Var.b;
        i93 createDataSource = g93Var.createDataSource();
        this.b = createDataSource;
        if (b1fVar != null) {
            createDataSource.addTransferListener(b1fVar);
        }
        this.c = g93Var.createDataSource();
        this.i = new a0f("", et4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fo5VarArr.length; i++) {
            if ((et4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        a0f a0fVar = this.i;
        int[] f = xsh.f(arrayList);
        gn5 gn5Var = new gn5(0, a0fVar, f);
        gn5Var.h = gn5Var.e(a0fVar.d[f[0]]);
        this.s = gn5Var;
    }

    public static hn5 f(un5 un5Var, long j, int i) {
        long j2 = un5Var.k;
        fv5 fv5Var = un5Var.s;
        int i2 = (int) (j - j2);
        fv5 fv5Var2 = un5Var.r;
        if (i2 == fv5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < fv5Var.size()) {
                return new hn5((sn5) fv5Var.get(i), j, i);
            }
            return null;
        }
        rn5 rn5Var = (rn5) fv5Var2.get(i2);
        if (i == -1) {
            return new hn5(rn5Var, j, -1);
        }
        if (i < rn5Var.y.size()) {
            return new hn5((sn5) rn5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < fv5Var2.size()) {
            return new hn5((sn5) fv5Var2.get(i3), j + 1, -1);
        }
        if (fv5Var.isEmpty()) {
            return null;
        }
        return new hn5((sn5) fv5Var.get(0), j + 1, 0);
    }

    public final fh6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        fe3 fe3Var = this.g;
        ee3 ee3Var = (ee3) fe3Var.d.get(uri);
        fo5 fo5Var = ee3Var != null ? ee3Var.a : null;
        fo5Var.getClass();
        HashMap hashMap = fo5Var.b;
        int size = hashMap.size();
        s8f it = rv5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (fe3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        jn5 jn5Var = this.h;
        if (jn5Var != null && jn5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new fh6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final iu6[] b(kn5 kn5Var, long j) {
        List list;
        in5 in5Var = this;
        kn5 kn5Var2 = kn5Var;
        int a = kn5Var2 == null ? -1 : in5Var.i.a(kn5Var2.d);
        int length = in5Var.s.length();
        iu6[] iu6VarArr = new iu6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = in5Var.s.j(i);
            Uri b = in5Var.e[j2].b();
            fe3 fe3Var = in5Var.g;
            if (fe3Var.g(b)) {
                un5 b2 = fe3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - fe3Var.P;
                Pair e = in5Var.e(kn5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                fv5 fv5Var = b2.s;
                fv5 fv5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || fv5Var2.size() < i2) {
                    yr4 yr4Var = fv5.b;
                    list = gj9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < fv5Var2.size()) {
                        if (intValue != -1) {
                            rn5 rn5Var = (rn5) fv5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(rn5Var);
                            } else if (intValue < rn5Var.y.size()) {
                                fv5 fv5Var3 = rn5Var.y;
                                arrayList.addAll(fv5Var3.subList(intValue, fv5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(fv5Var2.subList(i2, fv5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < fv5Var.size()) {
                            arrayList.addAll(fv5Var.subList(intValue, fv5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                iu6VarArr[i] = new fn5(j3, list);
            } else {
                iu6VarArr[i] = iu6.z;
            }
            i++;
            in5Var = this;
            kn5Var2 = kn5Var;
            z = false;
        }
        return iu6VarArr;
    }

    public final int c(kn5 kn5Var) {
        int i = kn5Var.I;
        if (i == -1) {
            return 1;
        }
        un5 b = this.g.b(kn5Var.y, false);
        b.getClass();
        fv5 fv5Var = b.r;
        int i2 = (int) (kn5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        fv5 fv5Var2 = i2 < fv5Var.size() ? ((rn5) fv5Var.get(i2)).y : b.s;
        if (i >= fv5Var2.size()) {
            return 2;
        }
        pn5 pn5Var = (pn5) fv5Var2.get(i);
        if (pn5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(b5i.c(b.a, pn5Var.a)), kn5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        sa4 sa4Var = this.s;
        int length = sa4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = sa4Var.j(i2);
            fo5[] fo5VarArr = this.e;
            fe3 fe3Var = this.g;
            if (z) {
                if (!sa4Var.a(i2, j) && !fe3Var.e(j, fo5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!sa4Var.a(i2, j) && !fe3Var.f(fo5VarArr[j2], j)) {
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
    public final Pair e(kn5 kn5Var, boolean z, un5 un5Var, long j, long j2) {
        fv5 fv5Var;
        boolean z2 = true;
        if (kn5Var != null) {
            long j3 = kn5Var.s;
            int i = kn5Var.I;
            if (!z) {
                if (!kn5Var.b0) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = kn5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = un5Var.u;
        long j5 = un5Var.k;
        fv5 fv5Var2 = un5Var.s;
        fv5 fv5Var3 = un5Var.r;
        long j6 = j + j4;
        long j7 = (kn5Var == null || this.r) ? j2 : kn5Var.h;
        if (!un5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + fv5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        fe3 fe3Var = this.g;
        int i2 = 0;
        if (fe3Var.O && kn5Var != null) {
            z2 = false;
        }
        int d = lbf.d(fv5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!fe3Var.O) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!fv5Var3.isEmpty()) {
                rn5 rn5Var = (rn5) fv5Var3.get(d);
                if (j8 < rn5Var.e + rn5Var.c) {
                    fv5Var = rn5Var.y;
                    while (true) {
                        if (i2 < fv5Var.size()) {
                            break;
                        }
                        pn5 pn5Var = (pn5) fv5Var.get(i2);
                        if (j8 >= pn5Var.e + pn5Var.c) {
                            i2++;
                        } else if (pn5Var.x) {
                            j9 += (fv5Var != fv5Var2 || fv5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            fv5Var = fv5Var2;
            while (true) {
                if (i2 < fv5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final en5 g(Uri uri, int i, boolean z) {
        uw4 uw4Var = (uw4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) uw4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        o93 o93Var = new o93(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        et4 et4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        en5 en5Var = new en5(this.c, o93Var, 3, et4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = lbf.b;
        }
        en5Var.s = bArr2;
        return en5Var;
    }
}
