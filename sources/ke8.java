// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ke8 extends il4 {
    public final /* synthetic */ hd8 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke8(PhotoViewer photoViewer, hd8 hd8Var) {
        super(false);
        this.f = photoViewer;
        this.e = hd8Var;
    }

    @Override // jy9
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = md6.G(iArr[0], "Minutes", new Object[0]) + ' ' + md6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return md6.a0("AccDescrPlayerDuration", null, 2131754801, str, md6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + md6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // il4
    public final float k() {
        return this.f.t3.c();
    }

    @Override // il4
    public final void l(float f) {
        this.e.e(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}
