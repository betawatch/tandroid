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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dn5 {
    public final ee3 a;
    public final ca3 b;
    public final ca3 c;
    public final lx8 d;
    public final ao5[] e;
    public final is4[] f;
    public final ie3 g;
    public final en5 h;
    public final bcc i;
    public final List j;
    public final dp8 l;
    public boolean m;
    public ti0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public da4 s;
    public final w64 k = new w64((byte) 4);
    public byte[] n = pmc.b;
    public long t = -9223372036854775807L;

    public dn5(ee3 ee3Var, ie3 ie3Var, ao5[] ao5VarArr, is4[] is4VarArr, yi9 yi9Var, ddc ddcVar, lx8 lx8Var, List list, dp8 dp8Var) {
        this.a = ee3Var;
        this.g = ie3Var;
        this.h = ie3Var.y;
        this.e = ao5VarArr;
        this.f = is4VarArr;
        this.d = lx8Var;
        this.j = list;
        this.l = dp8Var;
        aa3 aa3Var = (aa3) yi9Var.a;
        ca3 createDataSource = aa3Var.createDataSource();
        this.b = createDataSource;
        if (ddcVar != null) {
            createDataSource.addTransferListener(ddcVar);
        }
        this.c = aa3Var.createDataSource();
        this.i = new bcc("", is4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ao5VarArr.length; i++) {
            if ((is4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        bcc bccVar = this.i;
        int[] e = h1f.e(arrayList);
        bn5 bn5Var = new bn5(0, bccVar, e);
        bn5Var.h = bn5Var.e(bccVar.d[e[0]]);
        this.s = bn5Var;
    }

    public static cn5 f(pn5 pn5Var, long j, int i) {
        long j2 = pn5Var.k;
        zu5 zu5Var = pn5Var.s;
        int i2 = (int) (j - j2);
        zu5 zu5Var2 = pn5Var.r;
        if (i2 == zu5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < zu5Var.size()) {
                return new cn5((nn5) zu5Var.get(i), j, i);
            }
            return null;
        }
        mn5 mn5Var = (mn5) zu5Var2.get(i2);
        if (i == -1) {
            return new cn5(mn5Var, j, -1);
        }
        if (i < mn5Var.y.size()) {
            return new cn5((nn5) mn5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < zu5Var2.size()) {
            return new cn5((nn5) zu5Var2.get(i3), j + 1, -1);
        }
        if (zu5Var.isEmpty()) {
            return null;
        }
        return new cn5((nn5) zu5Var.get(0), j + 1, 0);
    }

    public final zg6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ie3 ie3Var = this.g;
        he3 he3Var = (he3) ie3Var.d.get(uri);
        ao5 ao5Var = he3Var != null ? he3Var.a : null;
        ao5Var.getClass();
        HashMap hashMap = ao5Var.b;
        int size = hashMap.size();
        dkc it = lv5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (ie3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        en5 en5Var = this.h;
        if (en5Var != null && en5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new zg6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final zs6[] b(fn5 fn5Var, long j) {
        List list;
        dn5 dn5Var = this;
        fn5 fn5Var2 = fn5Var;
        int a = fn5Var2 == null ? -1 : dn5Var.i.a(fn5Var2.d);
        int length = dn5Var.s.length();
        zs6[] zs6VarArr = new zs6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = dn5Var.s.j(i);
            Uri b = dn5Var.e[j2].b();
            ie3 ie3Var = dn5Var.g;
            if (ie3Var.g(b)) {
                pn5 b2 = ie3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - ie3Var.M;
                Pair e = dn5Var.e(fn5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                zu5 zu5Var = b2.s;
                zu5 zu5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || zu5Var2.size() < i2) {
                    xu5 xu5Var = zu5.b;
                    list = ji9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < zu5Var2.size()) {
                        if (intValue != -1) {
                            mn5 mn5Var = (mn5) zu5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(mn5Var);
                            } else if (intValue < mn5Var.y.size()) {
                                zu5 zu5Var3 = mn5Var.y;
                                arrayList.addAll(zu5Var3.subList(intValue, zu5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(zu5Var2.subList(i2, zu5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < zu5Var.size()) {
                            arrayList.addAll(zu5Var.subList(intValue, zu5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                zs6VarArr[i] = new an5(j3, list);
            } else {
                zs6VarArr[i] = zs6.z;
            }
            i++;
            dn5Var = this;
            fn5Var2 = fn5Var;
            z = false;
        }
        return zs6VarArr;
    }

    public final int c(fn5 fn5Var) {
        int i = fn5Var.F;
        if (i == -1) {
            return 1;
        }
        pn5 b = this.g.b(fn5Var.y, false);
        b.getClass();
        zu5 zu5Var = b.r;
        int i2 = (int) (fn5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        zu5 zu5Var2 = i2 < zu5Var.size() ? ((mn5) zu5Var.get(i2)).y : b.s;
        if (i >= zu5Var2.size()) {
            return 2;
        }
        kn5 kn5Var = (kn5) zu5Var2.get(i);
        if (kn5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(qdf.c(b.a, kn5Var.a)), fn5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        da4 da4Var = this.s;
        int length = da4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = da4Var.j(i2);
            ao5[] ao5VarArr = this.e;
            ie3 ie3Var = this.g;
            if (z) {
                if (!da4Var.a(i2, j) && !ie3Var.e(j, ao5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!da4Var.a(i2, j) && !ie3Var.f(ao5VarArr[j2], j)) {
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
    public final Pair e(fn5 fn5Var, boolean z, pn5 pn5Var, long j, long j2) {
        zu5 zu5Var;
        boolean z2 = true;
        if (fn5Var != null) {
            long j3 = fn5Var.s;
            int i = fn5Var.F;
            if (!z) {
                if (!fn5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = fn5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = pn5Var.u;
        long j5 = pn5Var.k;
        zu5 zu5Var2 = pn5Var.s;
        zu5 zu5Var3 = pn5Var.r;
        long j6 = j + j4;
        long j7 = (fn5Var == null || this.r) ? j2 : fn5Var.h;
        if (!pn5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + zu5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        ie3 ie3Var = this.g;
        int i2 = 0;
        if (ie3Var.L && fn5Var != null) {
            z2 = false;
        }
        int d = pmc.d(zu5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!ie3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!zu5Var3.isEmpty()) {
                mn5 mn5Var = (mn5) zu5Var3.get(d);
                if (j8 < mn5Var.e + mn5Var.c) {
                    zu5Var = mn5Var.y;
                    while (true) {
                        if (i2 < zu5Var.size()) {
                            break;
                        }
                        kn5 kn5Var = (kn5) zu5Var.get(i2);
                        if (j8 >= kn5Var.e + kn5Var.c) {
                            i2++;
                        } else if (kn5Var.x) {
                            j9 += (zu5Var != zu5Var2 || zu5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            zu5Var = zu5Var2;
            while (true) {
                if (i2 < zu5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zm5 g(Uri uri, int i, boolean z) {
        qv4 qv4Var = (qv4) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) qv4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        ia3 ia3Var = new ia3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        is4 is4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        zm5 zm5Var = new zm5(this.c, ia3Var, 3, is4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = pmc.b;
        }
        zm5Var.s = bArr2;
        return zm5Var;
    }
}
