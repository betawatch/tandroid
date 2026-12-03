// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
