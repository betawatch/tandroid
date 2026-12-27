// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class sve extends pye {
    public final /* synthetic */ byte H = 1;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sve(h0f h0fVar, Context context, mre mreVar) {
        super(context, mreVar, 0);
        this.I = h0fVar;
    }

    @Override // pye
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                tve tveVar = (tve) obj;
                tveVar.o = true;
                setPaused(true);
                setVisibility(8);
                tveVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((h0f) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // pye, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((h0f) this.I).a;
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
    public sve(tve tveVar, Context context, pve pveVar) {
        super(context, pveVar, 2);
        this.I = tveVar;
    }
}
