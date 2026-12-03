// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class b5d implements RequestTimeDelegate {
    public final /* synthetic */ d5d a;
    public final /* synthetic */ c5d b;

    public /* synthetic */ b5d(d5d d5dVar, c5d c5dVar) {
        this.a = d5dVar;
        this.b = c5dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        pl.e3(new ebb(this.a, this.b, j, (byte) 15));
    }
}
