// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bb3 {
    public final zc6 a;
    public final nca b;
    public final int[] c;
    public final int d;
    public final t73 e;
    public final long f;
    public final pj8 g;
    public final za3[] h;
    public p74 i;
    public l63 j;
    public int k;
    public kh0 l;
    public boolean m;

    public bb3(o31 o31Var, zc6 zc6Var, l63 l63Var, nca ncaVar, int i, int[] iArr, p74 p74Var, int i2, t73 t73Var, long j, boolean z, yc9 yc9Var, pj8 pj8Var) {
        lf9 lf9Var;
        za3[] za3VarArr;
        p84 js4Var;
        np4 np4Var;
        p31 p31Var;
        this.a = zc6Var;
        this.j = l63Var;
        this.b = ncaVar;
        this.c = iArr;
        this.i = p74Var;
        this.d = i2;
        this.e = t73Var;
        this.k = i;
        this.f = j;
        pj8 pj8Var2 = pj8Var;
        this.g = pj8Var2;
        long d = l63Var.d(i);
        ArrayList a = a();
        this.h = new za3[p74Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            lf9 lf9Var2 = (lf9) a.get(p74Var.j(i4));
            xg0 G = ncaVar.G(lf9Var2.b);
            za3[] za3VarArr2 = this.h;
            xg0 xg0Var = G == null ? (xg0) lf9Var2.b.get(i3) : G;
            np4 np4Var2 = lf9Var2.a;
            String str = np4Var2.s;
            if (!oi7.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    lf9Var = lf9Var2;
                    np4Var = np4Var2;
                    za3VarArr = za3VarArr2;
                    js4Var = new do6((jnf) o31Var.c, !o31Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    js4Var = new zh5(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    js4Var = new zl0((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    lf9Var = lf9Var2;
                    za3VarArr = za3VarArr2;
                    js4Var = new js4((jnf) o31Var.c, (o31Var.b ? i5 : i5 | 32) | js4.g(3), null, yc9Var, pj8Var2);
                    np4Var = np4Var2;
                }
                p31Var = new p31(js4Var, i2, np4Var);
                p31 p31Var2 = p31Var;
                long j2 = d;
                int i6 = i4;
                za3VarArr[i6] = new za3(j2, lf9Var, xg0Var, p31Var2, 0L, lf9Var.b());
                i4 = i6 + 1;
                pj8Var2 = pj8Var;
                d = j2;
                i3 = 0;
            } else if (o31Var.b) {
                js4Var = new kib(((jnf) o31Var.c).r(np4Var2), np4Var2);
            } else {
                p31Var = null;
                lf9Var = lf9Var2;
                za3VarArr = za3VarArr2;
                p31 p31Var22 = p31Var;
                long j22 = d;
                int i62 = i4;
                za3VarArr[i62] = new za3(j22, lf9Var, xg0Var, p31Var22, 0L, lf9Var.b());
                i4 = i62 + 1;
                pj8Var2 = pj8Var;
                d = j22;
                i3 = 0;
            }
            lf9Var = lf9Var2;
            np4Var = np4Var2;
            za3VarArr = za3VarArr2;
            p31Var = new p31(js4Var, i2, np4Var);
            p31 p31Var222 = p31Var;
            long j222 = d;
            int i622 = i4;
            za3VarArr[i622] = new za3(j222, lf9Var, xg0Var, p31Var222, 0L, lf9Var.b());
            i4 = i622 + 1;
            pj8Var2 = pj8Var;
            d = j222;
            i3 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((fa) list.get(i)).c);
        }
        return arrayList;
    }

    public final za3 b(int i) {
        za3[] za3VarArr = this.h;
        za3 za3Var = za3VarArr[i];
        xg0 G = this.b.G(za3Var.b.b);
        if (G == null || G.equals(za3Var.c)) {
            return za3Var;
        }
        za3 za3Var2 = new za3(za3Var.e, za3Var.b, G, za3Var.a, za3Var.f, za3Var.d);
        za3VarArr[i] = za3Var2;
        return za3Var2;
    }
}
