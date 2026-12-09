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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gm5 {
    public final sd3 a;
    public final q93 b;
    public final q93 c;
    public final dk9 d;
    public final dn5[] e;
    public final ur4[] f;
    public final wd3 g;
    public final hm5 h;
    public final fac i;
    public final List j;
    public final jo8 l;
    public boolean m;
    public si0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public n94 s;
    public final cv4 k = new cv4((byte) 0);
    public byte[] n = wkc.b;
    public long t = -9223372036854775807L;

    public gm5(sd3 sd3Var, wd3 wd3Var, dn5[] dn5VarArr, ur4[] ur4VarArr, xu9 xu9Var, hbc hbcVar, dk9 dk9Var, List list, jo8 jo8Var) {
        this.a = sd3Var;
        this.g = wd3Var;
        this.h = wd3Var.y;
        this.e = dn5VarArr;
        this.f = ur4VarArr;
        this.d = dk9Var;
        this.j = list;
        this.l = jo8Var;
        o93 o93Var = (o93) xu9Var.b;
        q93 createDataSource = o93Var.createDataSource();
        this.b = createDataSource;
        if (hbcVar != null) {
            createDataSource.addTransferListener(hbcVar);
        }
        this.c = o93Var.createDataSource();
        this.i = new fac("", ur4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < dn5VarArr.length; i++) {
            if ((ur4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        fac facVar = this.i;
        int[] e = jze.e(arrayList);
        em5 em5Var = new em5(0, facVar, e);
        em5Var.h = em5Var.e(facVar.d[e[0]]);
        this.s = em5Var;
    }

    public static fm5 f(sm5 sm5Var, long j, int i) {
        long j2 = sm5Var.k;
        cu5 cu5Var = sm5Var.s;
        int i2 = (int) (j - j2);
        cu5 cu5Var2 = sm5Var.r;
        if (i2 == cu5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < cu5Var.size()) {
                return new fm5((qm5) cu5Var.get(i), j, i);
            }
            return null;
        }
        pm5 pm5Var = (pm5) cu5Var2.get(i2);
        if (i == -1) {
            return new fm5(pm5Var, j, -1);
        }
        if (i < pm5Var.y.size()) {
            return new fm5((qm5) pm5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < cu5Var2.size()) {
            return new fm5((qm5) cu5Var2.get(i3), j + 1, -1);
        }
        if (cu5Var.isEmpty()) {
            return null;
        }
        return new fm5((qm5) cu5Var.get(0), j + 1, 0);
    }

    public final bg6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        wd3 wd3Var = this.g;
        vd3 vd3Var = (vd3) wd3Var.d.get(uri);
        dn5 dn5Var = vd3Var != null ? vd3Var.a : null;
        dn5Var.getClass();
        HashMap hashMap = dn5Var.b;
        int size = hashMap.size();
        lic it = ou5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (wd3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        hm5 hm5Var = this.h;
        if (hm5Var != null && hm5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new bg6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final cs6[] b(im5 im5Var, long j) {
        List list;
        gm5 gm5Var = this;
        im5 im5Var2 = im5Var;
        int a = im5Var2 == null ? -1 : gm5Var.i.a(im5Var2.d);
        int length = gm5Var.s.length();
        cs6[] cs6VarArr = new cs6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = gm5Var.s.j(i);
            Uri b = gm5Var.e[j2].b();
            wd3 wd3Var = gm5Var.g;
            if (wd3Var.g(b)) {
                sm5 b2 = wd3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - wd3Var.M;
                Pair e = gm5Var.e(im5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                cu5 cu5Var = b2.s;
                cu5 cu5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || cu5Var2.size() < i2) {
                    au5 au5Var = cu5.b;
                    list = mh9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < cu5Var2.size()) {
                        if (intValue != -1) {
                            pm5 pm5Var = (pm5) cu5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(pm5Var);
                            } else if (intValue < pm5Var.y.size()) {
                                cu5 cu5Var3 = pm5Var.y;
                                arrayList.addAll(cu5Var3.subList(intValue, cu5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(cu5Var2.subList(i2, cu5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < cu5Var.size()) {
                            arrayList.addAll(cu5Var.subList(intValue, cu5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                cs6VarArr[i] = new dm5(j3, list);
            } else {
                cs6VarArr[i] = cs6.z;
            }
            i++;
            gm5Var = this;
            im5Var2 = im5Var;
            z = false;
        }
        return cs6VarArr;
    }

    public final int c(im5 im5Var) {
        int i = im5Var.F;
        if (i == -1) {
            return 1;
        }
        sm5 b = this.g.b(im5Var.y, false);
        b.getClass();
        cu5 cu5Var = b.r;
        int i2 = (int) (im5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        cu5 cu5Var2 = i2 < cu5Var.size() ? ((pm5) cu5Var.get(i2)).y : b.s;
        if (i >= cu5Var2.size()) {
            return 2;
        }
        nm5 nm5Var = (nm5) cu5Var2.get(i);
        if (nm5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(tbf.c(b.a, nm5Var.a)), im5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        n94 n94Var = this.s;
        int length = n94Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = n94Var.j(i2);
            dn5[] dn5VarArr = this.e;
            wd3 wd3Var = this.g;
            if (z) {
                if (!n94Var.a(i2, j) && !wd3Var.e(j, dn5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!n94Var.a(i2, j) && !wd3Var.f(dn5VarArr[j2], j)) {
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
    public final Pair e(im5 im5Var, boolean z, sm5 sm5Var, long j, long j2) {
        cu5 cu5Var;
        boolean z2 = true;
        if (im5Var != null) {
            long j3 = im5Var.s;
            int i = im5Var.F;
            if (!z) {
                if (!im5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = im5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = sm5Var.u;
        long j5 = sm5Var.k;
        cu5 cu5Var2 = sm5Var.s;
        cu5 cu5Var3 = sm5Var.r;
        long j6 = j + j4;
        long j7 = (im5Var == null || this.r) ? j2 : im5Var.h;
        if (!sm5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + cu5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        wd3 wd3Var = this.g;
        int i2 = 0;
        if (wd3Var.L && im5Var != null) {
            z2 = false;
        }
        int d = wkc.d(cu5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!wd3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!cu5Var3.isEmpty()) {
                pm5 pm5Var = (pm5) cu5Var3.get(d);
                if (j8 < pm5Var.e + pm5Var.c) {
                    cu5Var = pm5Var.y;
                    while (true) {
                        if (i2 < cu5Var.size()) {
                            break;
                        }
                        nm5 nm5Var = (nm5) cu5Var.get(i2);
                        if (j8 >= nm5Var.e + nm5Var.c) {
                            i2++;
                        } else if (nm5Var.x) {
                            j9 += (cu5Var != cu5Var2 || cu5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            cu5Var = cu5Var2;
            while (true) {
                if (i2 < cu5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cm5 g(Uri uri, int i, boolean z) {
        bv4 bv4Var = (bv4) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) bv4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        w93 w93Var = new w93(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        ur4 ur4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        cm5 cm5Var = new cm5(this.c, w93Var, 3, ur4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = wkc.b;
        }
        cm5Var.s = bArr2;
        return cm5Var;
    }
}
