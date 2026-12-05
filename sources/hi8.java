// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hi8 extends yn4 {
    public final /* synthetic */ qj4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi8(PhotoViewer photoViewer, qj4 qj4Var) {
        super(false);
        this.f = photoViewer;
        this.e = qj4Var;
    }

    @Override // l5a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = ag6.G(iArr[0], "Minutes", new Object[0]) + ' ' + ag6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return ag6.a0("AccDescrPlayerDuration", null, 2131754801, str, ag6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + ag6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // yn4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // yn4
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
