// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class is9 {
    public final gs9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final js9 e;
    public int f;
    public int g;
    public js9 h;

    public is9(gs9 gs9Var, ArrayList arrayList, int i, int i2, js9 js9Var, int i3, int i4, js9 js9Var2) {
        this.a = gs9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = js9Var;
        this.f = i3;
        this.g = i4;
        this.h = js9Var2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final js9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        gs9 gs9Var = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new js9(richText, identityHashMap, gs9Var.o(richText, 0, identityHashMap).length(), 0);
        }
        js9 js9Var = this.h;
        if (js9Var != null) {
            return js9Var;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        js9 js9Var2 = new js9(richText2, identityHashMap2, gs9Var.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = js9Var2;
        return js9Var2;
    }
}
