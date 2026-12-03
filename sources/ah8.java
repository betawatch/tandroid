// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ah8 extends pn4 {
    public final /* synthetic */ do4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah8(PhotoViewer photoViewer, do4 do4Var) {
        super(false);
        this.f = photoViewer;
        this.e = do4Var;
    }

    @Override // d4a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = qf6.G(iArr[0], "Minutes", new Object[0]) + ' ' + qf6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return qf6.a0("AccDescrPlayerDuration", null, 2131754801, str, qf6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + qf6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // pn4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // pn4
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
