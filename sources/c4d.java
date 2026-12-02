// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c4d implements RequestTimeDelegate {
    public final /* synthetic */ e4d a;
    public final /* synthetic */ d4d b;

    public /* synthetic */ c4d(e4d e4dVar, d4d d4dVar) {
        this.a = e4dVar;
        this.b = d4dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        gl.d3(new lab((Object) this.a, (Object) this.b, j, (byte) 15));
    }
}
