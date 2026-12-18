// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class af3 {
    public final qm6 a;
    public final zpa b;
    public final int[] c;
    public final int d;
    public final ib3 e;
    public final long f;
    public final tv8 g;
    public final ye3[] h;
    public id4 i;
    public aa3 j;
    public int k;
    public fj0 l;
    public boolean m;

    public af3(n51 n51Var, qm6 qm6Var, aa3 aa3Var, zpa zpaVar, int i, int[] iArr, id4 id4Var, int i2, ib3 ib3Var, long j, boolean z, hp9 hp9Var, tv8 tv8Var) {
        vr9 vr9Var;
        ye3[] ye3VarArr;
        pe4 iz4Var;
        ew4 ew4Var;
        o51 o51Var;
        this.a = qm6Var;
        this.j = aa3Var;
        this.b = zpaVar;
        this.c = iArr;
        this.i = id4Var;
        this.d = i2;
        this.e = ib3Var;
        this.k = i;
        this.f = j;
        tv8 tv8Var2 = tv8Var;
        this.g = tv8Var2;
        long d = aa3Var.d(i);
        ArrayList a = a();
        this.h = new ye3[id4Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            vr9 vr9Var2 = (vr9) a.get(id4Var.j(i4));
            si0 b0 = zpaVar.b0(vr9Var2.b);
            ye3[] ye3VarArr2 = this.h;
            si0 si0Var = b0 == null ? (si0) vr9Var2.b.get(i3) : b0;
            ew4 ew4Var2 = vr9Var2.a;
            String str = ew4Var2.s;
            if (!ns7.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    vr9Var = vr9Var2;
                    ew4Var = ew4Var2;
                    ye3VarArr = ye3VarArr2;
                    iz4Var = new ly6((jsf) n51Var.c, !n51Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    iz4Var = new br5(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    iz4Var = new zn0((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    vr9Var = vr9Var2;
                    ye3VarArr = ye3VarArr2;
                    iz4Var = new iz4((jsf) n51Var.c, (n51Var.b ? i5 : i5 | 32) | iz4.g(3), null, hp9Var, tv8Var2);
                    ew4Var = ew4Var2;
                }
                o51Var = new o51(iz4Var, i2, ew4Var);
                o51 o51Var2 = o51Var;
                long j2 = d;
                int i6 = i4;
                ye3VarArr[i6] = new ye3(j2, vr9Var, si0Var, o51Var2, 0L, vr9Var.b());
                i4 = i6 + 1;
                tv8Var2 = tv8Var;
                d = j2;
                i3 = 0;
            } else if (n51Var.b) {
                iz4Var = new twb(((jsf) n51Var.c).M(ew4Var2), ew4Var2);
            } else {
                o51Var = null;
                vr9Var = vr9Var2;
                ye3VarArr = ye3VarArr2;
                o51 o51Var22 = o51Var;
                long j22 = d;
                int i62 = i4;
                ye3VarArr[i62] = new ye3(j22, vr9Var, si0Var, o51Var22, 0L, vr9Var.b());
                i4 = i62 + 1;
                tv8Var2 = tv8Var;
                d = j22;
                i3 = 0;
            }
            vr9Var = vr9Var2;
            ew4Var = ew4Var2;
            ye3VarArr = ye3VarArr2;
            o51Var = new o51(iz4Var, i2, ew4Var);
            o51 o51Var222 = o51Var;
            long j222 = d;
            int i622 = i4;
            ye3VarArr[i622] = new ye3(j222, vr9Var, si0Var, o51Var222, 0L, vr9Var.b());
            i4 = i622 + 1;
            tv8Var2 = tv8Var;
            d = j222;
            i3 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((ia) list.get(i)).c);
        }
        return arrayList;
    }

    public final ye3 b(int i) {
        ye3[] ye3VarArr = this.h;
        ye3 ye3Var = ye3VarArr[i];
        si0 b0 = this.b.b0(ye3Var.b.b);
        if (b0 == null || b0.equals(ye3Var.c)) {
            return ye3Var;
        }
        ye3 ye3Var2 = new ye3(ye3Var.e, ye3Var.b, b0, ye3Var.a, ye3Var.f, ye3Var.d);
        ye3VarArr[i] = ye3Var2;
        return ye3Var2;
    }
}
