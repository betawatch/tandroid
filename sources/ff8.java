// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ff8 extends xl4 {
    public final /* synthetic */ bj4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff8(PhotoViewer photoViewer, bj4 bj4Var) {
        super(false);
        this.f = photoViewer;
        this.e = bj4Var;
    }

    @Override // k2a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = xd6.G(iArr[0], "Minutes", new Object[0]) + ' ' + xd6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return xd6.a0("AccDescrPlayerDuration", null, 2131754801, str, xd6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + xd6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // xl4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // xl4
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
