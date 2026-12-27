// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uf3 {
    public final qn6 a;
    public final jqa b;
    public final int[] c;
    public final int d;
    public final dc3 e;
    public final long f;
    public final bw8 g;
    public final sf3[] h;
    public fe4 i;
    public va3 j;
    public int k;
    public ck0 l;
    public boolean m;

    public uf3(g61 g61Var, qn6 qn6Var, va3 va3Var, jqa jqaVar, int i, int[] iArr, fe4 fe4Var, int i2, dc3 dc3Var, long j, boolean z, up9 up9Var, bw8 bw8Var) {
        hs9 hs9Var;
        sf3[] sf3VarArr;
        lf4 g05Var;
        bx4 bx4Var;
        h61 h61Var;
        this.a = qn6Var;
        this.j = va3Var;
        this.b = jqaVar;
        this.c = iArr;
        this.i = fe4Var;
        this.d = i2;
        this.e = dc3Var;
        this.k = i;
        this.f = j;
        bw8 bw8Var2 = bw8Var;
        this.g = bw8Var2;
        long d = va3Var.d(i);
        ArrayList a = a();
        this.h = new sf3[fe4Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            hs9 hs9Var2 = (hs9) a.get(fe4Var.j(i4));
            pj0 F = jqaVar.F(hs9Var2.b);
            sf3[] sf3VarArr2 = this.h;
            pj0 pj0Var = F == null ? (pj0) hs9Var2.b.get(i3) : F;
            bx4 bx4Var2 = hs9Var2.a;
            String str = bx4Var2.s;
            if (!ht7.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    hs9Var = hs9Var2;
                    bx4Var = bx4Var2;
                    sf3VarArr = sf3VarArr2;
                    g05Var = new az6((nch) g61Var.c, !g61Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    g05Var = new xr5(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    g05Var = new vo0((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    hs9Var = hs9Var2;
                    sf3VarArr = sf3VarArr2;
                    g05Var = new g05((nch) g61Var.c, (g61Var.b ? i5 : i5 | 32) | g05.g(3), null, up9Var, bw8Var2);
                    bx4Var = bx4Var2;
                }
                h61Var = new h61(g05Var, i2, bx4Var);
                h61 h61Var2 = h61Var;
                long j2 = d;
                int i6 = i4;
                sf3VarArr[i6] = new sf3(j2, hs9Var, pj0Var, h61Var2, 0L, hs9Var.b());
                i4 = i6 + 1;
                bw8Var2 = bw8Var;
                d = j2;
                i3 = 0;
            } else if (g61Var.b) {
                g05Var = new ixb(((nch) g61Var.c).X(bx4Var2), bx4Var2);
            } else {
                h61Var = null;
                hs9Var = hs9Var2;
                sf3VarArr = sf3VarArr2;
                h61 h61Var22 = h61Var;
                long j22 = d;
                int i62 = i4;
                sf3VarArr[i62] = new sf3(j22, hs9Var, pj0Var, h61Var22, 0L, hs9Var.b());
                i4 = i62 + 1;
                bw8Var2 = bw8Var;
                d = j22;
                i3 = 0;
            }
            hs9Var = hs9Var2;
            bx4Var = bx4Var2;
            sf3VarArr = sf3VarArr2;
            h61Var = new h61(g05Var, i2, bx4Var);
            h61 h61Var222 = h61Var;
            long j222 = d;
            int i622 = i4;
            sf3VarArr[i622] = new sf3(j222, hs9Var, pj0Var, h61Var222, 0L, hs9Var.b());
            i4 = i622 + 1;
            bw8Var2 = bw8Var;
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

    public final sf3 b(int i) {
        sf3[] sf3VarArr = this.h;
        sf3 sf3Var = sf3VarArr[i];
        pj0 F = this.b.F(sf3Var.b.b);
        if (F == null || F.equals(sf3Var.c)) {
            return sf3Var;
        }
        sf3 sf3Var2 = new sf3(sf3Var.e, sf3Var.b, F, sf3Var.a, sf3Var.f, sf3Var.d);
        sf3VarArr[i] = sf3Var2;
        return sf3Var2;
    }
}
