// default package

import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
