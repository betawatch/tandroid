// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dg3 {
    public final zn6 a;
    public final qra b;
    public final int[] c;
    public final int d;
    public final mc3 e;
    public final long f;
    public final gx8 g;
    public final bg3[] h;
    public ne4 i;
    public eb3 j;
    public int k;
    public fk0 l;
    public boolean m;

    public dg3(n61 n61Var, zn6 zn6Var, eb3 eb3Var, qra qraVar, int i, int[] iArr, ne4 ne4Var, int i2, mc3 mc3Var, long j, boolean z, zq9 zq9Var, gx8 gx8Var) {
        nt9 nt9Var;
        bg3[] bg3VarArr;
        tf4 n05Var;
        ix4 ix4Var;
        o61 o61Var;
        this.a = zn6Var;
        this.j = eb3Var;
        this.b = qraVar;
        this.c = iArr;
        this.i = ne4Var;
        this.d = i2;
        this.e = mc3Var;
        this.k = i;
        this.f = j;
        gx8 gx8Var2 = gx8Var;
        this.g = gx8Var2;
        long d = eb3Var.d(i);
        ArrayList a = a();
        this.h = new bg3[ne4Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            nt9 nt9Var2 = (nt9) a.get(ne4Var.j(i4));
            sj0 b0 = qraVar.b0(nt9Var2.b);
            bg3[] bg3VarArr2 = this.h;
            sj0 sj0Var = b0 == null ? (sj0) nt9Var2.b.get(i3) : b0;
            ix4 ix4Var2 = nt9Var2.a;
            String str = ix4Var2.s;
            if (!zt7.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    nt9Var = nt9Var2;
                    ix4Var = ix4Var2;
                    bg3VarArr = bg3VarArr2;
                    n05Var = new wz6((wuf) n61Var.c, !n61Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    n05Var = new is5(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    n05Var = new zo0((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    nt9Var = nt9Var2;
                    bg3VarArr = bg3VarArr2;
                    n05Var = new n05((wuf) n61Var.c, (n61Var.b ? i5 : i5 | 32) | n05.g(3), null, zq9Var, gx8Var2);
                    ix4Var = ix4Var2;
                }
                o61Var = new o61(n05Var, i2, ix4Var);
                o61 o61Var2 = o61Var;
                long j2 = d;
                int i6 = i4;
                bg3VarArr[i6] = new bg3(j2, nt9Var, sj0Var, o61Var2, 0L, nt9Var.b());
                i4 = i6 + 1;
                gx8Var2 = gx8Var;
                d = j2;
                i3 = 0;
            } else if (n61Var.b) {
                n05Var = new uyb(((wuf) n61Var.c).M(ix4Var2), ix4Var2);
            } else {
                o61Var = null;
                nt9Var = nt9Var2;
                bg3VarArr = bg3VarArr2;
                o61 o61Var22 = o61Var;
                long j22 = d;
                int i62 = i4;
                bg3VarArr[i62] = new bg3(j22, nt9Var, sj0Var, o61Var22, 0L, nt9Var.b());
                i4 = i62 + 1;
                gx8Var2 = gx8Var;
                d = j22;
                i3 = 0;
            }
            nt9Var = nt9Var2;
            ix4Var = ix4Var2;
            bg3VarArr = bg3VarArr2;
            o61Var = new o61(n05Var, i2, ix4Var);
            o61 o61Var222 = o61Var;
            long j222 = d;
            int i622 = i4;
            bg3VarArr[i622] = new bg3(j222, nt9Var, sj0Var, o61Var222, 0L, nt9Var.b());
            i4 = i622 + 1;
            gx8Var2 = gx8Var;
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

    public final bg3 b(int i) {
        bg3[] bg3VarArr = this.h;
        bg3 bg3Var = bg3VarArr[i];
        sj0 b0 = this.b.b0(bg3Var.b.b);
        if (b0 == null || b0.equals(bg3Var.c)) {
            return bg3Var;
        }
        bg3 bg3Var2 = new bg3(bg3Var.e, bg3Var.b, b0, bg3Var.a, bg3Var.f, bg3Var.d);
        bg3VarArr[i] = bg3Var2;
        return bg3Var2;
    }
}
