// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class nzc extends j2d {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nzc(b4d b4dVar, Context context, b3d b3dVar) {
        super(context, b3dVar, 0);
        this.F = b4dVar;
    }

    @Override // j2d
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                ozc ozcVar = (ozc) obj;
                ozcVar.o = true;
                setPaused(true);
                setVisibility(8);
                ozcVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((b4d) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // j2d, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((b4d) this.F).a;
                super.onSurfaceTextureUpdated(surfaceTexture);
                if (this.n && imageView.getVisibility() == 0) {
                    imageView.setVisibility(4);
                    break;
                }
                break;
            default:
                super.onSurfaceTextureUpdated(surfaceTexture);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nzc(ozc ozcVar, Context context, kzc kzcVar) {
        super(context, kzcVar, 2);
        this.F = ozcVar;
    }
}
