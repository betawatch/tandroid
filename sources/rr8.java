// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rr8 extends kt4 {
    public final /* synthetic */ qr8 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr8(PhotoViewer photoViewer, qr8 qr8Var) {
        super(false);
        this.f = photoViewer;
        this.e = qr8Var;
    }

    @Override // ufa
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = oo6.G(iArr[0], "Minutes", new Object[0]) + ' ' + oo6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return oo6.a0("AccDescrPlayerDuration", null, 2131754801, str, oo6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + oo6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // kt4
    public final float k() {
        return this.f.t3.c();
    }

    @Override // kt4
    public final void l(float f) {
        this.e.m1(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}
