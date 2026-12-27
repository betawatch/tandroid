// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class epb implements rhe {
    public final /* synthetic */ fpb a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ epb(fpb fpbVar, boolean z, int i, List list) {
        this.a = fpbVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // rhe
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
