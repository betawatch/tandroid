// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f1a {
    public final d1a a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final g1a e;
    public int f;
    public int g;
    public g1a h;

    public f1a(d1a d1aVar, ArrayList arrayList, int i, int i2, g1a g1aVar, int i3, int i4, g1a g1aVar2) {
        this.a = d1aVar;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = g1aVar;
        this.f = i3;
        this.g = i4;
        this.h = g1aVar2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final g1a b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        d1a d1aVar = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new g1a(richText, identityHashMap, d1aVar.o(richText, 0, identityHashMap).length(), 0);
        }
        g1a g1aVar = this.h;
        if (g1aVar != null) {
            return g1aVar;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        g1a g1aVar2 = new g1a(richText2, identityHashMap2, d1aVar.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = g1aVar2;
        return g1aVar2;
    }
}
