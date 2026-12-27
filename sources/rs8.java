// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rs8 extends lt4 {
    public final /* synthetic */ qs8 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs8(PhotoViewer photoViewer, qs8 qs8Var) {
        super(false);
        this.f = photoViewer;
        this.e = qs8Var;
    }

    @Override // tga
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = qo6.G(iArr[0], "Minutes", new Object[0]) + ' ' + qo6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return qo6.a0("AccDescrPlayerDuration", null, 2131754801, str, qo6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + qo6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // lt4
    public final float k() {
        return this.f.t3.c();
    }

    @Override // lt4
    public final void l(float f) {
        this.e.n1(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}
