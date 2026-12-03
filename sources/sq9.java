// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sq9 {
    public final qq9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final tq9 e;
    public int f;
    public int g;
    public tq9 h;

    public sq9(qq9 qq9Var, ArrayList arrayList, int i, int i2, tq9 tq9Var, int i3, int i4, tq9 tq9Var2) {
        this.a = qq9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = tq9Var;
        this.f = i3;
        this.g = i4;
        this.h = tq9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final tq9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        qq9 qq9Var = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new tq9(richText, identityHashMap, qq9Var.o(richText, 0, identityHashMap).length(), 0);
        }
        tq9 tq9Var = this.h;
        if (tq9Var != null) {
            return tq9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        tq9 tq9Var2 = new tq9(richText2, identityHashMap2, qq9Var.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = tq9Var2;
        return tq9Var2;
    }
}
