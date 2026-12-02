// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ah8 extends on4 {
    public final /* synthetic */ co4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah8(PhotoViewer photoViewer, co4 co4Var) {
        super(false);
        this.f = photoViewer;
        this.e = co4Var;
    }

    @Override // d4a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = pf6.G(iArr[0], "Minutes", new Object[0]) + ' ' + pf6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return pf6.a0("AccDescrPlayerDuration", null, 2131754801, str, pf6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + pf6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // on4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // on4
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
