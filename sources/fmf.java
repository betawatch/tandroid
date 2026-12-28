// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class fmf extends bpf {
    public final /* synthetic */ byte H = 0;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fmf(uqf uqfVar, Context context, ehf ehfVar) {
        super(context, ehfVar, 0);
        this.I = uqfVar;
    }

    @Override // bpf
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                gmf gmfVar = (gmf) obj;
                gmfVar.o = true;
                setPaused(true);
                setVisibility(8);
                gmfVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((uqf) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // bpf, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((uqf) this.I).a;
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
    public fmf(gmf gmfVar, Context context, cmf cmfVar) {
        super(context, cmfVar, 2);
        this.I = gmfVar;
    }
}
