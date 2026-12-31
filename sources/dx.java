// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dx {
    public long a;
    public Bitmap b;

    public static dx a(VideoPlayerHolderBase videoPlayerHolderBase, cx cxVar) {
        dx dxVar = new dx();
        dxVar.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = cxVar.n;
            TextureView textureView2 = cxVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    pm.z0(surface, createBitmap);
                    surface.release();
                    dxVar.b = createBitmap;
                    return dxVar;
                }
                dxVar.b = textureView2.getBitmap();
            }
        }
        return dxVar;
    }
}
