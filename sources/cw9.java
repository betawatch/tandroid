// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cw9 {
    public final aw9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final dw9 e;
    public int f;
    public int g;
    public dw9 h;

    public cw9(aw9 aw9Var, ArrayList arrayList, int i, int i2, dw9 dw9Var, int i3, int i4, dw9 dw9Var2) {
        this.a = aw9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = dw9Var;
        this.f = i3;
        this.g = i4;
        this.h = dw9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final dw9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        aw9 aw9Var = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new dw9(richText, identityHashMap, aw9Var.o(richText, 0, identityHashMap).length(), 0);
        }
        dw9 dw9Var = this.h;
        if (dw9Var != null) {
            return dw9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        dw9 dw9Var2 = new dw9(richText2, identityHashMap2, aw9Var.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = dw9Var2;
        return dw9Var2;
    }
}
