// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class i7d implements RequestTimeDelegate {
    public final /* synthetic */ k7d a;
    public final /* synthetic */ j7d b;

    public /* synthetic */ i7d(k7d k7dVar, j7d j7dVar) {
        this.a = k7dVar;
        this.b = j7dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        am.f3(new tdb((Object) this.a, (Object) this.b, j, (byte) 15));
    }
}
