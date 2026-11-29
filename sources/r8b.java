// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r8b implements sfc {
    public final /* synthetic */ s8b a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ r8b(s8b s8bVar, boolean z, int i, List list) {
        this.a = s8bVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // sfc
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
