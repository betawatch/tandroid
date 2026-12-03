// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class jsc extends zsb {
    public final /* synthetic */ ksc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jsc(ksc kscVar, Context context) {
        super(context);
        this.M = kscVar;
    }

    @Override // zsb, org.webrtc.RendererCommon.RendererEvents
    public final void onFirstFrameRendered() {
        super.onFirstFrameRendered();
        this.M.b();
    }

    @Override // android.view.TextureView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
