// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class eh8 extends cn4 {
    public final /* synthetic */ ag8 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh8(PhotoViewer photoViewer, ag8 ag8Var) {
        super(false);
        this.f = photoViewer;
        this.e = ag8Var;
    }

    @Override // t2a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = rf6.G(iArr[0], "Minutes", new Object[0]) + ' ' + rf6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return rf6.a0("AccDescrPlayerDuration", null, 2131754801, str, rf6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + rf6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // cn4
    public final float k() {
        return this.f.t3.c();
    }

    @Override // cn4
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}
