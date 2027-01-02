// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fa3 {
    public final ac6 a;
    public final f8a b;
    public final int[] c;
    public final int d;
    public final p63 e;
    public final long f;
    public final vi8 g;
    public final da3[] h;
    public z64 i;
    public g53 j;
    public int k;
    public cj0 l;
    public boolean m;

    public fa3(n41 n41Var, ac6 ac6Var, g53 g53Var, f8a f8aVar, int i, int[] iArr, z64 z64Var, int i2, p63 p63Var, long j, boolean z, da9 da9Var, vi8 vi8Var) {
        pc9 pc9Var;
        da3[] da3VarArr;
        e84 yr4Var;
        wo4 wo4Var;
        o41 o41Var;
        this.a = ac6Var;
        this.j = g53Var;
        this.b = f8aVar;
        this.c = iArr;
        this.i = z64Var;
        this.d = i2;
        this.e = p63Var;
        this.k = i;
        this.f = j;
        vi8 vi8Var2 = vi8Var;
        this.g = vi8Var2;
        long d = g53Var.d(i);
        ArrayList a = a();
        this.h = new da3[z64Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            pc9 pc9Var2 = (pc9) a.get(z64Var.j(i4));
            pi0 u0 = f8aVar.u0(pc9Var2.b);
            da3[] da3VarArr2 = this.h;
            pi0 pi0Var = u0 == null ? (pi0) pc9Var2.b.get(i3) : u0;
            wo4 wo4Var2 = pc9Var2.a;
            String str = wo4Var2.s;
            if (!ch7.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    pc9Var = pc9Var2;
                    wo4Var = wo4Var2;
                    da3VarArr = da3VarArr2;
                    yr4Var = new wn6((cri) n41Var.c, !n41Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    yr4Var = new mh5(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    yr4Var = new qn0((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    pc9Var = pc9Var2;
                    da3VarArr = da3VarArr2;
                    yr4Var = new yr4((cri) n41Var.c, (n41Var.b ? i5 : i5 | 32) | yr4.g(3), null, da9Var, vi8Var2);
                    wo4Var = wo4Var2;
                }
                o41Var = new o41(yr4Var, i2, wo4Var);
                o41 o41Var2 = o41Var;
                long j2 = d;
                int i6 = i4;
                da3VarArr[i6] = new da3(j2, pc9Var, pi0Var, o41Var2, 0L, pc9Var.b());
                i4 = i6 + 1;
                vi8Var2 = vi8Var;
                d = j2;
                i3 = 0;
            } else if (n41Var.b) {
                yr4Var = new hcb(((cri) n41Var.c).r(wo4Var2), wo4Var2);
            } else {
                o41Var = null;
                pc9Var = pc9Var2;
                da3VarArr = da3VarArr2;
                o41 o41Var22 = o41Var;
                long j22 = d;
                int i62 = i4;
                da3VarArr[i62] = new da3(j22, pc9Var, pi0Var, o41Var22, 0L, pc9Var.b());
                i4 = i62 + 1;
                vi8Var2 = vi8Var;
                d = j22;
                i3 = 0;
            }
            pc9Var = pc9Var2;
            wo4Var = wo4Var2;
            da3VarArr = da3VarArr2;
            o41Var = new o41(yr4Var, i2, wo4Var);
            o41 o41Var222 = o41Var;
            long j222 = d;
            int i622 = i4;
            da3VarArr[i622] = new da3(j222, pc9Var, pi0Var, o41Var222, 0L, pc9Var.b());
            i4 = i622 + 1;
            vi8Var2 = vi8Var;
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

    public final da3 b(int i) {
        da3[] da3VarArr = this.h;
        da3 da3Var = da3VarArr[i];
        pi0 u0 = this.b.u0(da3Var.b.b);
        if (u0 == null || u0.equals(da3Var.c)) {
            return da3Var;
        }
        da3 da3Var2 = new da3(da3Var.e, da3Var.b, u0, da3Var.a, da3Var.f, da3Var.d);
        da3VarArr[i] = da3Var2;
        return da3Var2;
    }
}
