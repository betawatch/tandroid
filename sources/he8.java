// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class he8 extends am4 {
    public final /* synthetic */ dj4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he8(PhotoViewer photoViewer, dj4 dj4Var) {
        super(false);
        this.f = photoViewer;
        this.e = dj4Var;
    }

    @Override // l1a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = nd6.G(iArr[0], "Minutes", new Object[0]) + ' ' + nd6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return nd6.a0("AccDescrPlayerDuration", null, 2131754801, str, nd6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + nd6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // am4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // am4
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
