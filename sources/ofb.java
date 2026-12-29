// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ofb implements vbf {
    public final /* synthetic */ pfb a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ ofb(pfb pfbVar, boolean z, int i, List list) {
        this.a = pfbVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // vbf
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
