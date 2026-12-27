// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class o2a {
    public final m2a a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final p2a e;
    public int f;
    public int g;
    public p2a h;

    public o2a(m2a m2aVar, ArrayList arrayList, int i, int i2, p2a p2aVar, int i3, int i4, p2a p2aVar2) {
        this.a = m2aVar;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = p2aVar;
        this.f = i3;
        this.g = i4;
        this.h = p2aVar2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final p2a b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        m2a m2aVar = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new p2a(richText, identityHashMap, m2aVar.o(richText, 0, identityHashMap).length(), 0);
        }
        p2a p2aVar = this.h;
        if (p2aVar != null) {
            return p2aVar;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        p2a p2aVar2 = new p2a(richText2, identityHashMap2, m2aVar.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = p2aVar2;
        return p2aVar2;
    }
}
