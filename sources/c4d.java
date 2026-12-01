// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
