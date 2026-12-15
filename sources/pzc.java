// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class pzc extends m2d {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pzc(d4d d4dVar, Context context, i2d i2dVar) {
        super(context, i2dVar, 0);
        this.F = d4dVar;
    }

    @Override // m2d
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                qzc qzcVar = (qzc) obj;
                qzcVar.o = true;
                setPaused(true);
                setVisibility(8);
                qzcVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((d4d) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // m2d, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((d4d) this.F).a;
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
    public pzc(qzc qzcVar, Context context, mzc mzcVar) {
        super(context, mzcVar, 2);
        this.F = qzcVar;
    }
}
