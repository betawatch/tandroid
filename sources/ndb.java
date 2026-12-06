// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ndb implements nkc {
    public final /* synthetic */ odb a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ ndb(odb odbVar, boolean z, int i, List list) {
        this.a = odbVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // nkc
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
