// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kd3 {
    public final mh6 a;
    public final cia b;
    public final int[] c;
    public final int d;
    public final ca3 e;
    public final long f;
    public final cp8 g;
    public final id3[] h;
    public da4 i;
    public u83 j;
    public int k;
    public ti0 l;
    public boolean m;

    public kd3(w41 w41Var, mh6 mh6Var, u83 u83Var, cia ciaVar, int i, int[] iArr, da4 da4Var, int i2, ca3 ca3Var, long j, boolean z, li9 li9Var, cp8 cp8Var) {
        yk9 yk9Var;
        id3[] id3VarArr;
        cb4 iv4Var;
        is4 is4Var;
        x41 x41Var;
        this.a = mh6Var;
        this.j = u83Var;
        this.b = ciaVar;
        this.c = iArr;
        this.i = da4Var;
        this.d = i2;
        this.e = ca3Var;
        this.k = i;
        this.f = j;
        cp8 cp8Var2 = cp8Var;
        this.g = cp8Var2;
        long d = u83Var.d(i);
        ArrayList a = a();
        this.h = new id3[da4Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            yk9 yk9Var2 = (yk9) a.get(da4Var.j(i4));
            gi0 b0 = ciaVar.b0(yk9Var2.b);
            id3[] id3VarArr2 = this.h;
            gi0 gi0Var = b0 == null ? (gi0) yk9Var2.b.get(i3) : b0;
            is4 is4Var2 = yk9Var2.a;
            String str = is4Var2.s;
            if (!wm7.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    yk9Var = yk9Var2;
                    is4Var = is4Var2;
                    id3VarArr = id3VarArr2;
                    iv4Var = new qs6((ytf) w41Var.c, !w41Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    iv4Var = new jm5(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    iv4Var = new in0((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    yk9Var = yk9Var2;
                    id3VarArr = id3VarArr2;
                    iv4Var = new iv4((ytf) w41Var.c, (w41Var.b ? i5 : i5 | 32) | iv4.g(3), null, li9Var, cp8Var2);
                    is4Var = is4Var2;
                }
                x41Var = new x41(iv4Var, i2, is4Var);
                x41 x41Var2 = x41Var;
                long j2 = d;
                int i6 = i4;
                id3VarArr[i6] = new id3(j2, yk9Var, gi0Var, x41Var2, 0L, yk9Var.b());
                i4 = i6 + 1;
                cp8Var2 = cp8Var;
                d = j2;
                i3 = 0;
            } else if (w41Var.b) {
                iv4Var = new tob(((ytf) w41Var.c).p(is4Var2), is4Var2);
            } else {
                x41Var = null;
                yk9Var = yk9Var2;
                id3VarArr = id3VarArr2;
                x41 x41Var22 = x41Var;
                long j22 = d;
                int i62 = i4;
                id3VarArr[i62] = new id3(j22, yk9Var, gi0Var, x41Var22, 0L, yk9Var.b());
                i4 = i62 + 1;
                cp8Var2 = cp8Var;
                d = j22;
                i3 = 0;
            }
            yk9Var = yk9Var2;
            is4Var = is4Var2;
            id3VarArr = id3VarArr2;
            x41Var = new x41(iv4Var, i2, is4Var);
            x41 x41Var222 = x41Var;
            long j222 = d;
            int i622 = i4;
            id3VarArr[i622] = new id3(j222, yk9Var, gi0Var, x41Var222, 0L, yk9Var.b());
            i4 = i622 + 1;
            cp8Var2 = cp8Var;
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

    public final id3 b(int i) {
        id3[] id3VarArr = this.h;
        id3 id3Var = id3VarArr[i];
        gi0 b0 = this.b.b0(id3Var.b.b);
        if (b0 == null || b0.equals(id3Var.c)) {
            return id3Var;
        }
        id3 id3Var2 = new id3(id3Var.e, id3Var.b, b0, id3Var.a, id3Var.f, id3Var.d);
        id3VarArr[i] = id3Var2;
        return id3Var2;
    }
}
