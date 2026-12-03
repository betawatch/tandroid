// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class lw {
    public long a;
    public Bitmap b;

    public static lw a(VideoPlayerHolderBase videoPlayerHolderBase, kw kwVar) {
        lw lwVar = new lw();
        lwVar.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = kwVar.n;
            TextureView textureView2 = kwVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    pl.y0(surface, createBitmap);
                    surface.release();
                    lwVar.b = createBitmap;
                    return lwVar;
                }
                lwVar.b = textureView2.getBitmap();
            }
        }
        return lwVar;
    }
}
