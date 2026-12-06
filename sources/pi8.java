// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pi8 extends zn4 {
    public final /* synthetic */ xu4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi8(PhotoViewer photoViewer, xu4 xu4Var) {
        super(false);
        this.f = photoViewer;
        this.e = xu4Var;
    }

    @Override // v5a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = fg6.G(iArr[0], "Minutes", new Object[0]) + ' ' + fg6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return fg6.a0("AccDescrPlayerDuration", null, 2131754801, str, fg6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + fg6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // zn4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // zn4
    public final void l(float f) {
        this.e.f(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}
