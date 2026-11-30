// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class src extends nuc {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public src(ewc ewcVar, Context context, snc sncVar) {
        super(context, sncVar, 0);
        this.F = ewcVar;
    }

    @Override // nuc
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                trc trcVar = (trc) obj;
                trcVar.o = true;
                setPaused(true);
                setVisibility(8);
                trcVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((ewc) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // nuc, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((ewc) this.F).a;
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
    public src(trc trcVar, Context context, prc prcVar) {
        super(context, prcVar, 2);
        this.F = trcVar;
    }
}
