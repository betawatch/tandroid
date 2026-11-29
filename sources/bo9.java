// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bo9 {
    public final zn9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final co9 e;
    public int f;
    public int g;
    public co9 h;

    public bo9(zn9 zn9Var, ArrayList arrayList, int i, int i2, co9 co9Var, int i3, int i4, co9 co9Var2) {
        this.a = zn9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = co9Var;
        this.f = i3;
        this.g = i4;
        this.h = co9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final co9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        zn9 zn9Var = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new co9(richText, identityHashMap, zn9Var.o(richText, 0, identityHashMap).length(), 0);
        }
        co9 co9Var = this.h;
        if (co9Var != null) {
            return co9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        co9 co9Var2 = new co9(richText2, identityHashMap2, zn9Var.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = co9Var2;
        return co9Var2;
    }
}
