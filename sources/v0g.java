// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class v0g extends bu4 {
    public final /* synthetic */ x0g m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0g(x0g x0gVar, Context context) {
        super(context, 1, 4);
        this.m0 = x0gVar;
    }

    @Override // bu4
    public final void h() {
        x0g x0gVar = this.m0;
        if (x0gVar.e == this) {
            x0gVar.h();
        }
    }

    @Override // bu4, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        int round = Math.round(Math.min(i, i2) * 3.5f);
        surfaceTexture.setDefaultBufferSize(round, round);
        super.onSurfaceTextureAvailable(surfaceTexture, round, round);
    }

    @Override // bu4, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        int round = Math.round(Math.min(i, i2) * 3.5f);
        surfaceTexture.setDefaultBufferSize(round, round);
        this.H = round;
        this.y = round;
    }

    @Override // bu4, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int round = Math.round(Math.min(getWidth(), getHeight()) * 3.5f);
        if (round > 0) {
            surfaceTexture.setDefaultBufferSize(round, round);
        }
    }

    @Override // bu4, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.m0.y && super.onTouchEvent(motionEvent);
    }
}
