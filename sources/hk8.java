// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hk8 extends np4 {
    public final /* synthetic */ mk4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk8(PhotoViewer photoViewer, mk4 mk4Var) {
        super(false);
        this.f = photoViewer;
        this.e = mk4Var;
    }

    @Override // y6a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = ki6.G(iArr[0], "Minutes", new Object[0]) + ' ' + ki6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return ki6.a0("AccDescrPlayerDuration", null, 2131754801, str, ki6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + ki6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // np4
    public final float k() {
        return this.f.t3.c();
    }

    @Override // np4
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}
