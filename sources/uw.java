// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uw {
    public long a;
    public Bitmap b;

    public static uw a(VideoPlayerHolderBase videoPlayerHolderBase, tw twVar) {
        uw uwVar = new uw();
        uwVar.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = twVar.n;
            TextureView textureView2 = twVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    am.y0(surface, createBitmap);
                    surface.release();
                    uwVar.b = createBitmap;
                    return uwVar;
                }
                uwVar.b = textureView2.getBitmap();
            }
        }
        return uwVar;
    }
}
