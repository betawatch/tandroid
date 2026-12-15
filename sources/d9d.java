// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class d9d implements RequestTimeDelegate {
    public final /* synthetic */ f9d a;
    public final /* synthetic */ e9d b;

    public /* synthetic */ d9d(f9d f9dVar, e9d e9dVar) {
        this.a = f9dVar;
        this.b = e9dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        bm.f3(new ffb((Object) this.a, (Object) this.b, j, (byte) 15));
    }
}
