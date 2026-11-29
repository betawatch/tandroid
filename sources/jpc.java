// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jpc extends cqb {
    public final /* synthetic */ kpc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jpc(kpc kpcVar, Context context) {
        super(context);
        this.M = kpcVar;
    }

    @Override // cqb, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
