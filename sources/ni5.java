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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ni5 {
    public final qc3 a;
    public final p83 b;
    public final p83 c;
    public final et8 d;
    public final kj5[] e;
    public final np4[] f;
    public final uc3 g;
    public final oi5 h;
    public final u4c i;
    public final List j;
    public final ti8 l;
    public boolean m;
    public ki0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public h84 s;
    public final a54 k = new a54((byte) 5);
    public byte[] n = ifc.b;
    public long t = -9223372036854775807L;

    public ni5(qc3 qc3Var, uc3 uc3Var, kj5[] kj5VarArr, np4[] np4VarArr, jcd jcdVar, w5c w5cVar, et8 et8Var, List list, ti8 ti8Var) {
        this.a = qc3Var;
        this.g = uc3Var;
        this.h = uc3Var.y;
        this.e = kj5VarArr;
        this.f = np4VarArr;
        this.d = et8Var;
        this.j = list;
        this.l = ti8Var;
        n83 n83Var = (n83) jcdVar.b;
        p83 createDataSource = n83Var.createDataSource();
        this.b = createDataSource;
        if (w5cVar != null) {
            createDataSource.addTransferListener(w5cVar);
        }
        this.c = n83Var.createDataSource();
        this.i = new u4c("", np4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < kj5VarArr.length; i++) {
            if ((np4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        u4c u4cVar = this.i;
        int[] e = ite.e(arrayList);
        li5 li5Var = new li5(0, u4cVar, e);
        li5Var.h = li5Var.e(u4cVar.d[e[0]]);
        this.s = li5Var;
    }

    public static mi5 f(zi5 zi5Var, long j, int i) {
        long j2 = zi5Var.k;
        kq5 kq5Var = zi5Var.s;
        int i2 = (int) (j - j2);
        kq5 kq5Var2 = zi5Var.r;
        if (i2 == kq5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < kq5Var.size()) {
                return new mi5((xi5) kq5Var.get(i), j, i);
            }
            return null;
        }
        wi5 wi5Var = (wi5) kq5Var2.get(i2);
        if (i == -1) {
            return new mi5(wi5Var, j, -1);
        }
        if (i < wi5Var.y.size()) {
            return new mi5((xi5) wi5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < kq5Var2.size()) {
            return new mi5((xi5) kq5Var2.get(i3), j + 1, -1);
        }
        if (kq5Var.isEmpty()) {
            return null;
        }
        return new mi5((xi5) kq5Var.get(0), j + 1, 0);
    }

    public final fc6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        uc3 uc3Var = this.g;
        tc3 tc3Var = (tc3) uc3Var.d.get(uri);
        kj5 kj5Var = tc3Var != null ? tc3Var.a : null;
        kj5Var.getClass();
        HashMap hashMap = kj5Var.b;
        int size = hashMap.size();
        xcc it = wq5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (uc3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        oi5 oi5Var = this.h;
        if (oi5Var != null && oi5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new fc6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final eo6[] b(pi5 pi5Var, long j) {
        List list;
        ni5 ni5Var = this;
        pi5 pi5Var2 = pi5Var;
        int a = pi5Var2 == null ? -1 : ni5Var.i.a(pi5Var2.d);
        int length = ni5Var.s.length();
        eo6[] eo6VarArr = new eo6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = ni5Var.s.j(i);
            Uri b = ni5Var.e[j2].b();
            uc3 uc3Var = ni5Var.g;
            if (uc3Var.g(b)) {
                zi5 b2 = uc3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - uc3Var.M;
                Pair e = ni5Var.e(pi5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                kq5 kq5Var = b2.s;
                kq5 kq5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || kq5Var2.size() < i2) {
                    iq5 iq5Var = kq5.b;
                    list = bc9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < kq5Var2.size()) {
                        if (intValue != -1) {
                            wi5 wi5Var = (wi5) kq5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(wi5Var);
                            } else if (intValue < wi5Var.y.size()) {
                                kq5 kq5Var3 = wi5Var.y;
                                arrayList.addAll(kq5Var3.subList(intValue, kq5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(kq5Var2.subList(i2, kq5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < kq5Var.size()) {
                            arrayList.addAll(kq5Var.subList(intValue, kq5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                eo6VarArr[i] = new ki5(j3, list);
            } else {
                eo6VarArr[i] = eo6.z;
            }
            i++;
            ni5Var = this;
            pi5Var2 = pi5Var;
            z = false;
        }
        return eo6VarArr;
    }

    public final int c(pi5 pi5Var) {
        int i = pi5Var.F;
        if (i == -1) {
            return 1;
        }
        zi5 b = this.g.b(pi5Var.y, false);
        b.getClass();
        kq5 kq5Var = b.r;
        int i2 = (int) (pi5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        kq5 kq5Var2 = i2 < kq5Var.size() ? ((wi5) kq5Var.get(i2)).y : b.s;
        if (i >= kq5Var2.size()) {
            return 2;
        }
        ui5 ui5Var = (ui5) kq5Var2.get(i);
        if (ui5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(n5f.c(b.a, ui5Var.a)), pi5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        h84 h84Var = this.s;
        int length = h84Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = h84Var.j(i2);
            kj5[] kj5VarArr = this.e;
            uc3 uc3Var = this.g;
            if (z) {
                if (!h84Var.a(i2, j) && !uc3Var.e(j, kj5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!h84Var.a(i2, j) && !uc3Var.f(kj5VarArr[j2], j)) {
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
    public final Pair e(pi5 pi5Var, boolean z, zi5 zi5Var, long j, long j2) {
        kq5 kq5Var;
        boolean z2 = true;
        if (pi5Var != null) {
            long j3 = pi5Var.s;
            int i = pi5Var.F;
            if (!z) {
                if (!pi5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = pi5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = zi5Var.u;
        long j5 = zi5Var.k;
        kq5 kq5Var2 = zi5Var.s;
        kq5 kq5Var3 = zi5Var.r;
        long j6 = j + j4;
        long j7 = (pi5Var == null || this.r) ? j2 : pi5Var.h;
        if (!zi5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + kq5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        uc3 uc3Var = this.g;
        int i2 = 0;
        if (uc3Var.L && pi5Var != null) {
            z2 = false;
        }
        int d = ifc.d(kq5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!uc3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!kq5Var3.isEmpty()) {
                wi5 wi5Var = (wi5) kq5Var3.get(d);
                if (j8 < wi5Var.e + wi5Var.c) {
                    kq5Var = wi5Var.y;
                    while (true) {
                        if (i2 < kq5Var.size()) {
                            break;
                        }
                        ui5 ui5Var = (ui5) kq5Var.get(i2);
                        if (j8 >= ui5Var.e + ui5Var.c) {
                            i2++;
                        } else if (ui5Var.x) {
                            j9 += (kq5Var != kq5Var2 || kq5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            kq5Var = kq5Var2;
            while (true) {
                if (i2 < kq5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ji5 g(Uri uri, int i, boolean z) {
        ts4 ts4Var = (ts4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) ts4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        v83 v83Var = new v83(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        np4 np4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        ji5 ji5Var = new ji5(this.c, v83Var, 3, np4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = ifc.b;
        }
        ji5Var.s = bArr2;
        return ji5Var;
    }
}
