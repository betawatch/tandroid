// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rn9 {
    public final pn9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final sn9 e;
    public int f;
    public int g;
    public sn9 h;

    public rn9(pn9 pn9Var, ArrayList arrayList, int i, int i2, sn9 sn9Var, int i3, int i4, sn9 sn9Var2) {
        this.a = pn9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = sn9Var;
        this.f = i3;
        this.g = i4;
        this.h = sn9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final sn9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        pn9 pn9Var = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new sn9(richText, identityHashMap, pn9Var.o(richText, 0, identityHashMap).length(), 0);
        }
        sn9 sn9Var = this.h;
        if (sn9Var != null) {
            return sn9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        sn9 sn9Var2 = new sn9(richText2, identityHashMap2, pn9Var.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = sn9Var2;
        return sn9Var2;
    }
}
