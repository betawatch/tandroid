// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uj8 extends eo4 {
    public final /* synthetic */ so4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj8(PhotoViewer photoViewer, so4 so4Var) {
        super(false);
        this.f = photoViewer;
        this.e = so4Var;
    }

    @Override // p6a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = kh6.G(iArr[0], "Minutes", new Object[0]) + ' ' + kh6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return kh6.a0("AccDescrPlayerDuration", null, 2131754801, str, kh6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + kh6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // eo4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // eo4
    public final void l(float f) {
        this.e.f(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
