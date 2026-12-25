// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bg3 {
    public final wn6 a;
    public final qqa b;
    public final int[] c;
    public final int d;
    public final kc3 e;
    public final long f;
    public final gw8 g;
    public final zf3[] h;
    public le4 i;
    public cb3 j;
    public int k;
    public fk0 l;
    public boolean m;

    public bg3(l61 l61Var, wn6 wn6Var, cb3 cb3Var, qqa qqaVar, int i, int[] iArr, le4 le4Var, int i2, kc3 kc3Var, long j, boolean z, zp9 zp9Var, gw8 gw8Var) {
        ns9 ns9Var;
        zf3[] zf3VarArr;
        rf4 l05Var;
        gx4 gx4Var;
        m61 m61Var;
        this.a = wn6Var;
        this.j = cb3Var;
        this.b = qqaVar;
        this.c = iArr;
        this.i = le4Var;
        this.d = i2;
        this.e = kc3Var;
        this.k = i;
        this.f = j;
        gw8 gw8Var2 = gw8Var;
        this.g = gw8Var2;
        long d = cb3Var.d(i);
        ArrayList a = a();
        this.h = new zf3[le4Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            ns9 ns9Var2 = (ns9) a.get(le4Var.j(i4));
            sj0 b0 = qqaVar.b0(ns9Var2.b);
            zf3[] zf3VarArr2 = this.h;
            sj0 sj0Var = b0 == null ? (sj0) ns9Var2.b.get(i3) : b0;
            gx4 gx4Var2 = ns9Var2.a;
            String str = gx4Var2.s;
            if (!lt7.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    ns9Var = ns9Var2;
                    gx4Var = gx4Var2;
                    zf3VarArr = zf3VarArr2;
                    l05Var = new hz6((ntf) l61Var.c, !l61Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    l05Var = new es5(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    l05Var = new yo0((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    ns9Var = ns9Var2;
                    zf3VarArr = zf3VarArr2;
                    l05Var = new l05((ntf) l61Var.c, (l61Var.b ? i5 : i5 | 32) | l05.g(3), null, zp9Var, gw8Var2);
                    gx4Var = gx4Var2;
                }
                m61Var = new m61(l05Var, i2, gx4Var);
                m61 m61Var2 = m61Var;
                long j2 = d;
                int i6 = i4;
                zf3VarArr[i6] = new zf3(j2, ns9Var, sj0Var, m61Var2, 0L, ns9Var.b());
                i4 = i6 + 1;
                gw8Var2 = gw8Var;
                d = j2;
                i3 = 0;
            } else if (l61Var.b) {
                l05Var = new pxb(((ntf) l61Var.c).M(gx4Var2), gx4Var2);
            } else {
                m61Var = null;
                ns9Var = ns9Var2;
                zf3VarArr = zf3VarArr2;
                m61 m61Var22 = m61Var;
                long j22 = d;
                int i62 = i4;
                zf3VarArr[i62] = new zf3(j22, ns9Var, sj0Var, m61Var22, 0L, ns9Var.b());
                i4 = i62 + 1;
                gw8Var2 = gw8Var;
                d = j22;
                i3 = 0;
            }
            ns9Var = ns9Var2;
            gx4Var = gx4Var2;
            zf3VarArr = zf3VarArr2;
            m61Var = new m61(l05Var, i2, gx4Var);
            m61 m61Var222 = m61Var;
            long j222 = d;
            int i622 = i4;
            zf3VarArr[i622] = new zf3(j222, ns9Var, sj0Var, m61Var222, 0L, ns9Var.b());
            i4 = i622 + 1;
            gw8Var2 = gw8Var;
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

    public final zf3 b(int i) {
        zf3[] zf3VarArr = this.h;
        zf3 zf3Var = zf3VarArr[i];
        sj0 b0 = this.b.b0(zf3Var.b.b);
        if (b0 == null || b0.equals(zf3Var.c)) {
            return zf3Var;
        }
        zf3 zf3Var2 = new zf3(zf3Var.e, zf3Var.b, b0, zf3Var.a, zf3Var.f, zf3Var.d);
        zf3VarArr[i] = zf3Var2;
        return zf3Var2;
    }
}
