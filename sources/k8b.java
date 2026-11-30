// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k8b implements hfc {
    public final /* synthetic */ l8b a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ k8b(l8b l8bVar, boolean z, int i, List list) {
        this.a = l8bVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // hfc
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
