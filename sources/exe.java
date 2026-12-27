// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class exe extends j25 {
    public final /* synthetic */ gxe m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exe(gxe gxeVar, Context context) {
        super(context, 1, 4);
        this.m0 = gxeVar;
    }

    @Override // j25
    public final void h() {
        gxe gxeVar = this.m0;
        if (gxeVar.e == this) {
            gxeVar.h();
        }
    }

    @Override // j25, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        int round = Math.round(Math.min(i, i2) * 3.5f);
        surfaceTexture.setDefaultBufferSize(round, round);
        super.onSurfaceTextureAvailable(surfaceTexture, round, round);
    }

    @Override // j25, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        int round = Math.round(Math.min(i, i2) * 3.5f);
        surfaceTexture.setDefaultBufferSize(round, round);
        this.H = round;
        this.y = round;
    }

    @Override // j25, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int round = Math.round(Math.min(getWidth(), getHeight()) * 3.5f);
        if (round > 0) {
            surfaceTexture.setDefaultBufferSize(round, round);
        }
    }

    @Override // j25, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.m0.y && super.onTouchEvent(motionEvent);
    }
}
