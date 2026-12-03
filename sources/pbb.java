// default package

import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pbb implements ric {
    public final /* synthetic */ qbb a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ pbb(qbb qbbVar, boolean z, int i, List list) {
        this.a = qbbVar;
        this.b = z;
        this.c = i;
        this.d = list;
    }

    @Override // ric
    public final Object a(Object obj) {
        return Boolean.valueOf(this.a.q(this.c, this.d, this.b));
    }
}
