// default package

import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class g1d implements RequestTimeDelegate {
    public final /* synthetic */ i1d a;
    public final /* synthetic */ h1d b;

    public /* synthetic */ g1d(i1d i1dVar, h1d h1dVar) {
        this.a = i1dVar;
        this.b = h1dVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        gl.d3(new z7b((Object) this.a, (Object) this.b, j, (byte) 15));
    }
}
