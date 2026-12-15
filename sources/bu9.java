// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bu9 {
    public final zt9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final cu9 e;
    public int f;
    public int g;
    public cu9 h;

    public bu9(zt9 zt9Var, ArrayList arrayList, int i, int i2, cu9 cu9Var, int i3, int i4, cu9 cu9Var2) {
        this.a = zt9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = cu9Var;
        this.f = i3;
        this.g = i4;
        this.h = cu9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final cu9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        zt9 zt9Var = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new cu9(richText, identityHashMap, zt9Var.o(richText, 0, identityHashMap).length(), 0);
        }
        cu9 cu9Var = this.h;
        if (cu9Var != null) {
            return cu9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        cu9 cu9Var2 = new cu9(richText2, identityHashMap2, zt9Var.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = cu9Var2;
        return cu9Var2;
    }
}
