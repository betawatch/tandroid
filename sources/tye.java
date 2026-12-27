// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class tye extends k25 {
    public final /* synthetic */ vye m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tye(vye vyeVar, Context context) {
        super(context, 1, 4);
        this.m0 = vyeVar;
    }

    @Override // k25
    public final void h() {
        vye vyeVar = this.m0;
        if (vyeVar.e == this) {
            vyeVar.h();
        }
    }

    @Override // k25, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        int round = Math.round(Math.min(i, i2) * 3.5f);
        surfaceTexture.setDefaultBufferSize(round, round);
        super.onSurfaceTextureAvailable(surfaceTexture, round, round);
    }

    @Override // k25, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        int round = Math.round(Math.min(i, i2) * 3.5f);
        surfaceTexture.setDefaultBufferSize(round, round);
        this.H = round;
        this.y = round;
    }

    @Override // k25, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int round = Math.round(Math.min(getWidth(), getHeight()) * 3.5f);
        if (round > 0) {
            surfaceTexture.setDefaultBufferSize(round, round);
        }
    }

    @Override // k25, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.m0.y && super.onTouchEvent(motionEvent);
    }
}
