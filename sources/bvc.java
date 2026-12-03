// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class bvc extends xxc {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvc(ozc ozcVar, Context context, hqc hqcVar) {
        super(context, hqcVar, 0);
        this.F = ozcVar;
    }

    @Override // xxc
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                cvc cvcVar = (cvc) obj;
                cvcVar.o = true;
                setPaused(true);
                setVisibility(8);
                cvcVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((ozc) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // xxc, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((ozc) this.F).a;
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
    public bvc(cvc cvcVar, Context context, yuc yucVar) {
        super(context, yucVar, 2);
        this.F = cvcVar;
    }
}
