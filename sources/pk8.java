// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pk8 extends uo4 {
    public final /* synthetic */ yl4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk8(PhotoViewer photoViewer, yl4 yl4Var) {
        super(false);
        this.f = photoViewer;
        this.e = yl4Var;
    }

    @Override // r7a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = ii6.G(iArr[0], "Minutes", new Object[0]) + ' ' + ii6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return ii6.a0("AccDescrPlayerDuration", null, 2131754801, str, ii6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + ii6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // uo4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // uo4
    public final void l(float f) {
        this.e.f(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
