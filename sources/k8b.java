// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class k8b implements zjf {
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

    @Override // zjf
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
