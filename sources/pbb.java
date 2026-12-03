// default package

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
