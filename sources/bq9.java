// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bq9 {
    public final zp9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final cq9 e;
    public int f;
    public int g;
    public cq9 h;

    public bq9(zp9 zp9Var, ArrayList arrayList, int i, int i2, cq9 cq9Var, int i3, int i4, cq9 cq9Var2) {
        this.a = zp9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = cq9Var;
        this.f = i3;
        this.g = i4;
        this.h = cq9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final cq9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        zp9 zp9Var = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new cq9(richText, identityHashMap, zp9Var.o(richText, 0, identityHashMap).length(), 0);
        }
        cq9 cq9Var = this.h;
        if (cq9Var != null) {
            return cq9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        cq9 cq9Var2 = new cq9(richText2, identityHashMap2, zp9Var.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = cq9Var2;
        return cq9Var2;
    }
}
