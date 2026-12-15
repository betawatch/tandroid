// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lk8 extends ro4 {
    public final /* synthetic */ vl4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk8(PhotoViewer photoViewer, vl4 vl4Var) {
        super(false);
        this.f = photoViewer;
        this.e = vl4Var;
    }

    @Override // n7a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = fi6.G(iArr[0], "Minutes", new Object[0]) + ' ' + fi6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return fi6.a0("AccDescrPlayerDuration", null, 2131754801, str, fi6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + fi6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // ro4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // ro4
    public final void l(float f) {
        this.e.f(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
