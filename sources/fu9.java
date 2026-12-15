// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fu9 {
    public final du9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final gu9 e;
    public int f;
    public int g;
    public gu9 h;

    public fu9(du9 du9Var, ArrayList arrayList, int i, int i2, gu9 gu9Var, int i3, int i4, gu9 gu9Var2) {
        this.a = du9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = gu9Var;
        this.f = i3;
        this.g = i4;
        this.h = gu9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final gu9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        du9 du9Var = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new gu9(richText, identityHashMap, du9Var.o(richText, 0, identityHashMap).length(), 0);
        }
        gu9 gu9Var = this.h;
        if (gu9Var != null) {
            return gu9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        gu9 gu9Var2 = new gu9(richText2, identityHashMap2, du9Var.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = gu9Var2;
        return gu9Var2;
    }
}
