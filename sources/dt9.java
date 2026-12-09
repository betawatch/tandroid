// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dt9 {
    public final bt9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final et9 e;
    public int f;
    public int g;
    public et9 h;

    public dt9(bt9 bt9Var, ArrayList arrayList, int i, int i2, et9 et9Var, int i3, int i4, et9 et9Var2) {
        this.a = bt9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = et9Var;
        this.f = i3;
        this.g = i4;
        this.h = et9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final et9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        bt9 bt9Var = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new et9(richText, identityHashMap, bt9Var.o(richText, 0, identityHashMap).length(), 0);
        }
        et9 et9Var = this.h;
        if (et9Var != null) {
            return et9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        et9 et9Var2 = new et9(richText2, identityHashMap2, bt9Var.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = et9Var2;
        return et9Var2;
    }
}
