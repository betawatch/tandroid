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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rh5 {
    public final rb3 a;
    public final q73 b;
    public final q73 c;
    public final us8 d;
    public final pi5[] e;
    public final ip4[] f;
    public final vb3 g;
    public final th5 h;
    public final k4c i;
    public final List j;
    public final ki8 l;
    public boolean m;
    public kh0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public n74 s;
    public final e44 k = new e44((byte) 4);
    public byte[] n = xec.b;
    public long t = -9223372036854775807L;

    public rh5(rb3 rb3Var, vb3 vb3Var, pi5[] pi5VarArr, ip4[] ip4VarArr, wbd wbdVar, m5c m5cVar, us8 us8Var, List list, ki8 ki8Var) {
        this.a = rb3Var;
        this.g = vb3Var;
        this.h = vb3Var.y;
        this.e = pi5VarArr;
        this.f = ip4VarArr;
        this.d = us8Var;
        this.j = list;
        this.l = ki8Var;
        o73 o73Var = (o73) wbdVar.b;
        q73 createDataSource = o73Var.createDataSource();
        this.b = createDataSource;
        if (m5cVar != null) {
            createDataSource.addTransferListener(m5cVar);
        }
        this.c = o73Var.createDataSource();
        this.i = new k4c("", ip4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < pi5VarArr.length; i++) {
            if ((ip4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        k4c k4cVar = this.i;
        int[] e = vse.e(arrayList);
        ph5 ph5Var = new ph5(0, k4cVar, e);
        ph5Var.h = ph5Var.e(k4cVar.d[e[0]]);
        this.s = ph5Var;
    }

    public static qh5 f(ei5 ei5Var, long j, int i) {
        long j2 = ei5Var.k;
        op5 op5Var = ei5Var.s;
        int i2 = (int) (j - j2);
        op5 op5Var2 = ei5Var.r;
        if (i2 == op5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < op5Var.size()) {
                return new qh5((ci5) op5Var.get(i), j, i);
            }
            return null;
        }
        bi5 bi5Var = (bi5) op5Var2.get(i2);
        if (i == -1) {
            return new qh5(bi5Var, j, -1);
        }
        if (i < bi5Var.y.size()) {
            return new qh5((ci5) bi5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < op5Var2.size()) {
            return new qh5((ci5) op5Var2.get(i3), j + 1, -1);
        }
        if (op5Var.isEmpty()) {
            return null;
        }
        return new qh5((ci5) op5Var.get(0), j + 1, 0);
    }

    public final kb6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        vb3 vb3Var = this.g;
        ub3 ub3Var = (ub3) vb3Var.d.get(uri);
        pi5 pi5Var = ub3Var != null ? ub3Var.a : null;
        pi5Var.getClass();
        HashMap hashMap = pi5Var.b;
        int size = hashMap.size();
        mcc it = aq5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (vb3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        th5 th5Var = this.h;
        if (th5Var != null && th5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new kb6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final ln6[] b(uh5 uh5Var, long j) {
        List list;
        rh5 rh5Var = this;
        uh5 uh5Var2 = uh5Var;
        int a = uh5Var2 == null ? -1 : rh5Var.i.a(uh5Var2.d);
        int length = rh5Var.s.length();
        ln6[] ln6VarArr = new ln6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = rh5Var.s.j(i);
            Uri b = rh5Var.e[j2].b();
            vb3 vb3Var = rh5Var.g;
            if (vb3Var.h(b)) {
                ei5 b2 = vb3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - vb3Var.M;
                Pair e = rh5Var.e(uh5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                op5 op5Var = b2.s;
                op5 op5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || op5Var2.size() < i2) {
                    mp5 mp5Var = op5.b;
                    list = rb9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < op5Var2.size()) {
                        if (intValue != -1) {
                            bi5 bi5Var = (bi5) op5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(bi5Var);
                            } else if (intValue < bi5Var.y.size()) {
                                op5 op5Var3 = bi5Var.y;
                                arrayList.addAll(op5Var3.subList(intValue, op5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(op5Var2.subList(i2, op5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < op5Var.size()) {
                            arrayList.addAll(op5Var.subList(intValue, op5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                ln6VarArr[i] = new oh5(j3, list);
            } else {
                ln6VarArr[i] = ln6.z;
            }
            i++;
            rh5Var = this;
            uh5Var2 = uh5Var;
            z = false;
        }
        return ln6VarArr;
    }

    public final int c(uh5 uh5Var) {
        int i = uh5Var.F;
        if (i == -1) {
            return 1;
        }
        ei5 b = this.g.b(uh5Var.y, false);
        b.getClass();
        op5 op5Var = b.r;
        int i2 = (int) (uh5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        op5 op5Var2 = i2 < op5Var.size() ? ((bi5) op5Var.get(i2)).y : b.s;
        if (i >= op5Var2.size()) {
            return 2;
        }
        zh5 zh5Var = (zh5) op5Var2.get(i);
        if (zh5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(b5f.c(b.a, zh5Var.a)), uh5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        n74 n74Var = this.s;
        int length = n74Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = n74Var.j(i2);
            pi5[] pi5VarArr = this.e;
            vb3 vb3Var = this.g;
            if (z) {
                if (!n74Var.a(i2, j) && !vb3Var.e(j, pi5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!n74Var.a(i2, j) && !vb3Var.g(pi5VarArr[j2], j)) {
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
    public final Pair e(uh5 uh5Var, boolean z, ei5 ei5Var, long j, long j2) {
        op5 op5Var;
        boolean z2 = true;
        if (uh5Var != null) {
            long j3 = uh5Var.s;
            int i = uh5Var.F;
            if (!z) {
                if (!uh5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = uh5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = ei5Var.u;
        long j5 = ei5Var.k;
        op5 op5Var2 = ei5Var.s;
        op5 op5Var3 = ei5Var.r;
        long j6 = j + j4;
        long j7 = (uh5Var == null || this.r) ? j2 : uh5Var.h;
        if (!ei5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + op5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        vb3 vb3Var = this.g;
        int i2 = 0;
        if (vb3Var.L && uh5Var != null) {
            z2 = false;
        }
        int d = xec.d(op5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!vb3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!op5Var3.isEmpty()) {
                bi5 bi5Var = (bi5) op5Var3.get(d);
                if (j8 < bi5Var.e + bi5Var.c) {
                    op5Var = bi5Var.y;
                    while (true) {
                        if (i2 < op5Var.size()) {
                            break;
                        }
                        zh5 zh5Var = (zh5) op5Var.get(i2);
                        if (j8 >= zh5Var.e + zh5Var.c) {
                            i2++;
                        } else if (zh5Var.x) {
                            j9 += (op5Var != op5Var2 || op5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            op5Var = op5Var2;
            while (true) {
                if (i2 < op5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final nh5 g(Uri uri, int i, boolean z) {
        os4 os4Var = (os4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) os4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        w73 w73Var = new w73(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        ip4 ip4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        nh5 nh5Var = new nh5(this.c, w73Var, 3, ip4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = xec.b;
        }
        nh5Var.s = bArr2;
        return nh5Var;
    }
}
