// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jqc extends zqb {
    public final /* synthetic */ kqc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jqc(kqc kqcVar, Context context) {
        super(context);
        this.M = kqcVar;
    }

    @Override // zqb, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
