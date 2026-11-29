// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class csc extends xuc {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csc(owc owcVar, Context context, boc bocVar) {
        super(context, bocVar, 0);
        this.F = owcVar;
    }

    @Override // xuc
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                dsc dscVar = (dsc) obj;
                dscVar.o = true;
                setPaused(true);
                setVisibility(8);
                dscVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((owc) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // xuc, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((owc) this.F).a;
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
    public csc(dsc dscVar, Context context, zrc zrcVar) {
        super(context, zrcVar, 2);
        this.F = dscVar;
    }
}
