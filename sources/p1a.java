// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p1a {
    public final n1a a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final q1a e;
    public int f;
    public int g;
    public q1a h;

    public p1a(n1a n1aVar, ArrayList arrayList, int i, int i2, q1a q1aVar, int i3, int i4, q1a q1aVar2) {
        this.a = n1aVar;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = q1aVar;
        this.f = i3;
        this.g = i4;
        this.h = q1aVar2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final q1a b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        n1a n1aVar = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new q1a(richText, identityHashMap, n1aVar.o(richText, 0, identityHashMap).length(), 0);
        }
        q1a q1aVar = this.h;
        if (q1aVar != null) {
            return q1aVar;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        q1a q1aVar2 = new q1a(richText2, identityHashMap2, n1aVar.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = q1aVar2;
        return q1aVar2;
    }
}
