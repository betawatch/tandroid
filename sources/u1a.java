// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u1a {
    public final s1a a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final v1a e;
    public int f;
    public int g;
    public v1a h;

    public u1a(s1a s1aVar, ArrayList arrayList, int i, int i2, v1a v1aVar, int i3, int i4, v1a v1aVar2) {
        this.a = s1aVar;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = v1aVar;
        this.f = i3;
        this.g = i4;
        this.h = v1aVar2;
    }

    public final TL_iv.RichText a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (TL_iv.RichText) this.b.get(i) : b(i).b(i2, i3);
    }

    public final v1a b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        s1a s1aVar = this.a;
        if (i != i2) {
            TL_iv.RichText richText = (TL_iv.RichText) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new v1a(richText, identityHashMap, s1aVar.o(richText, 0, identityHashMap).length(), 0);
        }
        v1a v1aVar = this.h;
        if (v1aVar != null) {
            return v1aVar;
        }
        TL_iv.RichText richText2 = (TL_iv.RichText) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        v1a v1aVar2 = new v1a(richText2, identityHashMap2, s1aVar.o(richText2, 0, identityHashMap2).length(), 0);
        this.h = v1aVar2;
        return v1aVar2;
    }
}
