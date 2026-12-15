// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o9d implements RequestTimeDelegate {
    public final /* synthetic */ q9d a;
    public final /* synthetic */ p9d b;

    public /* synthetic */ o9d(q9d q9dVar, p9d p9dVar) {
        this.a = q9dVar;
        this.b = p9dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        bm.f3(new jfb((Object) this.a, (Object) this.b, j, (byte) 15));
    }
}
