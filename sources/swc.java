// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class swc extends pzc {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public swc(e1d e1dVar, Context context, nnc nncVar) {
        super(context, nncVar, 0);
        this.F = e1dVar;
    }

    @Override // pzc
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                twc twcVar = (twc) obj;
                twcVar.o = true;
                setPaused(true);
                setVisibility(8);
                twcVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((e1d) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // pzc, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((e1d) this.F).a;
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
    public swc(twc twcVar, Context context, owc owcVar) {
        super(context, owcVar, 2);
        this.F = twcVar;
    }
}
