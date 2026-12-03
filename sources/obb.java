// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class obb implements qic {
    public final /* synthetic */ pbb a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ obb(pbb pbbVar, boolean z, int i, List list) {
        this.a = pbbVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // qic
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
