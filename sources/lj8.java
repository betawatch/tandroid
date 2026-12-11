// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lj8 extends do4 {
    public final /* synthetic */ fj4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj8(PhotoViewer photoViewer, fj4 fj4Var) {
        super(false);
        this.f = photoViewer;
        this.e = fj4Var;
    }

    @Override // j6a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = jh6.G(iArr[0], "Minutes", new Object[0]) + ' ' + jh6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return jh6.a0("AccDescrPlayerDuration", null, 2131754801, str, jh6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + jh6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // do4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // do4
    public final void l(float f) {
        this.e.f(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
