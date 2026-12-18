// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hr8 extends ms4 {
    public final /* synthetic */ kf8 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr8(PhotoViewer photoViewer, kf8 kf8Var) {
        super(false);
        this.f = photoViewer;
        this.e = kf8Var;
    }

    @Override // kfa
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = on6.G(iArr[0], "Minutes", new Object[0]) + ' ' + on6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return on6.a0("AccDescrPlayerDuration", null, 2131754801, str, on6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + on6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // ms4
    public final float k() {
        return this.f.t3.c();
    }

    @Override // ms4
    public final void l(float f) {
        this.e.e(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}
