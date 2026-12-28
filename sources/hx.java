// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hx {
    public long a;
    public Bitmap b;

    public static hx a(VideoPlayerHolderBase videoPlayerHolderBase, gx gxVar) {
        hx hxVar = new hx();
        hxVar.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = gxVar.n;
            TextureView textureView2 = gxVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    nm.z0(surface, createBitmap);
                    surface.release();
                    hxVar.b = createBitmap;
                    return hxVar;
                }
                hxVar.b = textureView2.getBitmap();
            }
        }
        return hxVar;
    }
}
