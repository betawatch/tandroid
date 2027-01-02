// default package

import j$.util.Objects;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mk3 extends na {
    public final krb c;
    public final jqc d;
    public final ppb e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final xhd i;
    public final int j;
    public final int k;
    public final String l;
    public final jlb m;
    public final w8d n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk3(ok3 ok3Var, int i, krb krbVar) {
        super(i, true);
        LongSparseIntArray longSparseIntArray = ok3Var.b0;
        this.c = krbVar;
        if (krbVar != null) {
            int i2 = longSparseIntArray.get(krbVar.id, -1);
            if (i2 >= 0) {
                this.k = i2;
            } else {
                int i3 = ok3Var.a0;
                ok3Var.a0 = i3 + 1;
                this.k = i3;
                longSparseIntArray.put(krbVar.id, i3);
            }
        } else if (i == 19) {
            this.k = 5;
        } else {
            int i4 = ok3Var.a0;
            ok3Var.a0 = i4 + 1;
            this.k = i4;
        }
        if (krbVar != null) {
            int i5 = ok3Var.h;
            int i6 = ok3Var.J;
            if (i5 == 7 || i5 == 8) {
                xc7 xc7Var = rd7.w1(i6).Q[ok3Var.h == 8 ? (char) 1 : (char) 0];
                this.g = xc7Var != null && xc7Var.j.indexOfKey(krbVar.id) >= 0;
            } else {
                this.g = krbVar.pinned;
            }
            this.h = krbVar.isFolder;
            this.f = rd7.w1(i6).z2(krbVar.id);
        }
    }

    public final int hashCode() {
        return Objects.hash(this.c, this.m, this.d, this.e, this.l);
    }

    public mk3(ok3 ok3Var, String str) {
        super(22, false);
        HashMap hashMap = ok3Var.c0;
        Integer num = (Integer) hashMap.get(str);
        if (num != null) {
            this.k = num.intValue();
        } else {
            int i = ok3Var.a0;
            ok3Var.a0 = i + 1;
            this.k = i;
            hashMap.put(str, Integer.valueOf(i));
        }
        this.l = str;
    }

    public mk3(ok3 ok3Var, w8d w8dVar) {
        super(23, false);
        this.n = w8dVar;
        long j = w8dVar.id;
        LongSparseIntArray longSparseIntArray = ok3Var.b0;
        int i = longSparseIntArray.get(j, -1);
        if (i >= 0) {
            this.k = i;
            return;
        }
        int i2 = ok3Var.a0;
        ok3Var.a0 = i2 + 1;
        this.k = i2;
        longSparseIntArray.put(w8dVar.id, i2);
    }

    public mk3(ok3 ok3Var, jlb jlbVar) {
        super(23, false);
        this.m = jlbVar;
        long j = jlbVar.id;
        LongSparseIntArray longSparseIntArray = ok3Var.b0;
        int i = longSparseIntArray.get(-j, -1);
        if (i >= 0) {
            this.k = i;
            return;
        }
        int i2 = ok3Var.a0;
        ok3Var.a0 = i2 + 1;
        this.k = i2;
        longSparseIntArray.put(-jlbVar.id, i2);
    }

    public mk3(ok3 ok3Var, xhd xhdVar) {
        super(17, true);
        this.i = xhdVar;
        int i = ok3Var.a0;
        ok3Var.a0 = i + 1;
        this.k = i;
    }

    public mk3(ok3 ok3Var, jqc jqcVar) {
        super(4, true);
        this.d = jqcVar;
        int i = ok3Var.a0;
        ok3Var.a0 = i + 1;
        this.k = i;
    }

    public mk3(ok3 ok3Var, int i) {
        super(i, true);
        this.j = i;
        if (i == 10) {
            this.k = 1;
        } else {
            if (i == 19) {
                this.k = 5;
                return;
            }
            int i2 = ok3Var.a0;
            ok3Var.a0 = i2 + 1;
            this.k = i2;
        }
    }

    public mk3(ok3 ok3Var, int i, int i2) {
        super(5, true);
        this.j = i;
        int i3 = ok3Var.a0;
        ok3Var.a0 = i3 + 1;
        this.k = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk3(ok3 ok3Var, ppb ppbVar) {
        super(6, true);
        LongSparseIntArray longSparseIntArray = ok3Var.b0;
        this.e = ppbVar;
        if (ppbVar != null) {
            int i = longSparseIntArray.get(ppbVar.user_id, -1);
            if (i > 0) {
                this.k = i;
                return;
            }
            int i2 = ok3Var.a0;
            ok3Var.a0 = i2 + 1;
            this.k = i2;
            longSparseIntArray.put(ppbVar.user_id, i2);
            return;
        }
        int i3 = ok3Var.a0;
        ok3Var.a0 = i3 + 1;
        this.k = i3;
    }
}
