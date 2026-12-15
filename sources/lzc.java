// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class lzc extends h2d {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lzc(z3d z3dVar, Context context, z2d z2dVar) {
        super(context, z2dVar, 0);
        this.F = z3dVar;
    }

    @Override // h2d
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                mzc mzcVar = (mzc) obj;
                mzcVar.o = true;
                setPaused(true);
                setVisibility(8);
                mzcVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((z3d) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // h2d, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((z3d) this.F).a;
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
    public lzc(mzc mzcVar, Context context, izc izcVar) {
        super(context, izcVar, 2);
        this.F = mzcVar;
    }
}
