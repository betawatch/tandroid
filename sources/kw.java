// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class kw {
    public long a;
    public Bitmap b;

    public static kw a(VideoPlayerHolderBase videoPlayerHolderBase, jw jwVar) {
        kw kwVar = new kw();
        kwVar.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = jwVar.n;
            TextureView textureView2 = jwVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    ol.y0(surface, createBitmap);
                    surface.release();
                    kwVar.b = createBitmap;
                    return kwVar;
                }
                kwVar.b = textureView2.getBitmap();
            }
        }
        return kwVar;
    }
}
