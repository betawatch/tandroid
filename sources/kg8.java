// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class kg8 extends um4 {
    public final /* synthetic */ th4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg8(PhotoViewer photoViewer, th4 th4Var) {
        super(false);
        this.f = photoViewer;
        this.e = th4Var;
    }

    @Override // n3a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = ue6.G(iArr[0], "Minutes", new Object[0]) + ' ' + ue6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return ue6.a0("AccDescrPlayerDuration", null, 2131754801, str, ue6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + ue6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // um4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // um4
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
