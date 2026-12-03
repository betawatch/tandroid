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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class nk5 {
    public final hd3 a;
    public final g93 b;
    public final g93 c;
    public final xw4 d;
    public final ll5[] e;
    public final dr4[] f;
    public final ld3 g;
    public final pk5 h;
    public final r7c i;
    public final List j;
    public final ol8 l;
    public boolean m;
    public hi0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public f94 s;
    public final gj4 k = new gj4((byte) 3);
    public byte[] n = hic.b;
    public long t = -9223372036854775807L;

    public nk5(hd3 hd3Var, ld3 ld3Var, ll5[] ll5VarArr, dr4[] dr4VarArr, uu2 uu2Var, t8c t8cVar, xw4 xw4Var, List list, ol8 ol8Var) {
        this.a = hd3Var;
        this.g = ld3Var;
        this.h = ld3Var.y;
        this.e = ll5VarArr;
        this.f = dr4VarArr;
        this.d = xw4Var;
        this.j = list;
        this.l = ol8Var;
        e93 e93Var = (e93) uu2Var.a;
        g93 createDataSource = e93Var.createDataSource();
        this.b = createDataSource;
        if (t8cVar != null) {
            createDataSource.addTransferListener(t8cVar);
        }
        this.c = e93Var.createDataSource();
        this.i = new r7c("", dr4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ll5VarArr.length; i++) {
            if ((dr4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        r7c r7cVar = this.i;
        int[] e = uwe.e(arrayList);
        lk5 lk5Var = new lk5(0, r7cVar, e);
        lk5Var.h = lk5Var.e(r7cVar.d[e[0]]);
        this.s = lk5Var;
    }

    public static mk5 f(al5 al5Var, long j, int i) {
        long j2 = al5Var.k;
        js5 js5Var = al5Var.s;
        int i2 = (int) (j - j2);
        js5 js5Var2 = al5Var.r;
        if (i2 == js5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < js5Var.size()) {
                return new mk5((yk5) js5Var.get(i), j, i);
            }
            return null;
        }
        xk5 xk5Var = (xk5) js5Var2.get(i2);
        if (i == -1) {
            return new mk5(xk5Var, j, -1);
        }
        if (i < xk5Var.y.size()) {
            return new mk5((yk5) xk5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < js5Var2.size()) {
            return new mk5((yk5) js5Var2.get(i3), j + 1, -1);
        }
        if (js5Var.isEmpty()) {
            return null;
        }
        return new mk5((yk5) js5Var.get(0), j + 1, 0);
    }

    public final ge6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ld3 ld3Var = this.g;
        kd3 kd3Var = (kd3) ld3Var.d.get(uri);
        ll5 ll5Var = kd3Var != null ? kd3Var.a : null;
        ll5Var.getClass();
        HashMap hashMap = ll5Var.b;
        int size = hashMap.size();
        vfc it = vs5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (ld3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        pk5 pk5Var = this.h;
        if (pk5Var != null && pk5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new ge6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final fq6[] b(qk5 qk5Var, long j) {
        List list;
        nk5 nk5Var = this;
        qk5 qk5Var2 = qk5Var;
        int a = qk5Var2 == null ? -1 : nk5Var.i.a(qk5Var2.d);
        int length = nk5Var.s.length();
        fq6[] fq6VarArr = new fq6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = nk5Var.s.j(i);
            Uri b = nk5Var.e[j2].b();
            ld3 ld3Var = nk5Var.g;
            if (ld3Var.g(b)) {
                al5 b2 = ld3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - ld3Var.M;
                Pair e = nk5Var.e(qk5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                js5 js5Var = b2.s;
                js5 js5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || js5Var2.size() < i2) {
                    hs5 hs5Var = js5.b;
                    list = te9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < js5Var2.size()) {
                        if (intValue != -1) {
                            xk5 xk5Var = (xk5) js5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(xk5Var);
                            } else if (intValue < xk5Var.y.size()) {
                                js5 js5Var3 = xk5Var.y;
                                arrayList.addAll(js5Var3.subList(intValue, js5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(js5Var2.subList(i2, js5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < js5Var.size()) {
                            arrayList.addAll(js5Var.subList(intValue, js5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                fq6VarArr[i] = new kk5(j3, list);
            } else {
                fq6VarArr[i] = fq6.z;
            }
            i++;
            nk5Var = this;
            qk5Var2 = qk5Var;
            z = false;
        }
        return fq6VarArr;
    }

    public final int c(qk5 qk5Var) {
        int i = qk5Var.F;
        if (i == -1) {
            return 1;
        }
        al5 b = this.g.b(qk5Var.y, false);
        b.getClass();
        js5 js5Var = b.r;
        int i2 = (int) (qk5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        js5 js5Var2 = i2 < js5Var.size() ? ((xk5) js5Var.get(i2)).y : b.s;
        if (i >= js5Var2.size()) {
            return 2;
        }
        vk5 vk5Var = (vk5) js5Var2.get(i);
        if (vk5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(a9f.c(b.a, vk5Var.a)), qk5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        f94 f94Var = this.s;
        int length = f94Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = f94Var.j(i2);
            ll5[] ll5VarArr = this.e;
            ld3 ld3Var = this.g;
            if (z) {
                if (!f94Var.a(i2, j) && !ld3Var.e(j, ll5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!f94Var.a(i2, j) && !ld3Var.f(ll5VarArr[j2], j)) {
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
    public final Pair e(qk5 qk5Var, boolean z, al5 al5Var, long j, long j2) {
        js5 js5Var;
        boolean z2 = true;
        if (qk5Var != null) {
            long j3 = qk5Var.s;
            int i = qk5Var.F;
            if (!z) {
                if (!qk5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = qk5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = al5Var.u;
        long j5 = al5Var.k;
        js5 js5Var2 = al5Var.s;
        js5 js5Var3 = al5Var.r;
        long j6 = j + j4;
        long j7 = (qk5Var == null || this.r) ? j2 : qk5Var.h;
        if (!al5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + js5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        ld3 ld3Var = this.g;
        int i2 = 0;
        if (ld3Var.L && qk5Var != null) {
            z2 = false;
        }
        int d = hic.d(js5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!ld3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!js5Var3.isEmpty()) {
                xk5 xk5Var = (xk5) js5Var3.get(d);
                if (j8 < xk5Var.e + xk5Var.c) {
                    js5Var = xk5Var.y;
                    while (true) {
                        if (i2 < js5Var.size()) {
                            break;
                        }
                        vk5 vk5Var = (vk5) js5Var.get(i2);
                        if (j8 >= vk5Var.e + vk5Var.c) {
                            i2++;
                        } else if (vk5Var.x) {
                            j9 += (js5Var != js5Var2 || js5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            js5Var = js5Var2;
            while (true) {
                if (i2 < js5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final jk5 g(Uri uri, int i, boolean z) {
        ju4 ju4Var = (ju4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) ju4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        m93 m93Var = new m93(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        dr4 dr4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        jk5 jk5Var = new jk5(this.c, m93Var, 3, dr4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = hic.b;
        }
        jk5Var.s = bArr2;
        return jk5Var;
    }
}
