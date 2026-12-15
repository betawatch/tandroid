// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class iu9 {
    public final gu9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final ju9 e;
    public int f;
    public int g;
    public ju9 h;

    public iu9(gu9 gu9Var, ArrayList arrayList, int i, int i2, ju9 ju9Var, int i3, int i4, ju9 ju9Var2) {
        this.a = gu9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = ju9Var;
        this.f = i3;
        this.g = i4;
        this.h = ju9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final ju9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        gu9 gu9Var = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new ju9(richText, identityHashMap, gu9Var.o(richText, 0, identityHashMap).length(), 0);
        }
        ju9 ju9Var = this.h;
        if (ju9Var != null) {
            return ju9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        ju9 ju9Var2 = new ju9(richText2, identityHashMap2, gu9Var.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = ju9Var2;
        return ju9Var2;
    }
}
