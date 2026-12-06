// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qw {
    public long a;
    public Bitmap b;

    public static qw a(VideoPlayerHolderBase videoPlayerHolderBase, pw pwVar) {
        qw qwVar = new qw();
        qwVar.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = pwVar.n;
            TextureView textureView2 = pwVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    ul.y0(surface, createBitmap);
                    surface.release();
                    qwVar.b = createBitmap;
                    return qwVar;
                }
                qwVar.b = textureView2.getBitmap();
            }
        }
        return qwVar;
    }
}
