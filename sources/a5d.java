// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class a5d implements RequestTimeDelegate {
    public final /* synthetic */ c5d a;
    public final /* synthetic */ b5d b;

    public /* synthetic */ a5d(c5d c5dVar, b5d b5dVar) {
        this.a = c5dVar;
        this.b = b5dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        ol.d3(new dbb(this.a, this.b, j, (byte) 15));
    }
}
