// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class b4d implements RequestTimeDelegate {
    public final /* synthetic */ d4d a;
    public final /* synthetic */ c4d b;

    public /* synthetic */ b4d(d4d d4dVar, c4d c4dVar) {
        this.a = d4dVar;
        this.b = c4dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        gl.d3(new kab(this.a, this.b, j, (byte) 15));
    }
}
