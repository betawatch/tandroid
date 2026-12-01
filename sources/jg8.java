// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jg8 extends vm4 {
    public final /* synthetic */ uh4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg8(PhotoViewer photoViewer, uh4 uh4Var) {
        super(false);
        this.f = photoViewer;
        this.e = uh4Var;
    }

    @Override // m3a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = ve6.G(iArr[0], "Minutes", new Object[0]) + ' ' + ve6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return ve6.a0("AccDescrPlayerDuration", null, 2131754801, str, ve6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + ve6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // vm4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // vm4
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
