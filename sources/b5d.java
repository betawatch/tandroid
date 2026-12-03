// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        ol.d3(new ebb(this.a, this.b, j, (byte) 15));
    }
}
