// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class eue extends axe {
    public final /* synthetic */ byte H = 0;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eue(tye tyeVar, Context context, xpe xpeVar) {
        super(context, xpeVar, 0);
        this.I = tyeVar;
    }

    @Override // axe
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                fue fueVar = (fue) obj;
                fueVar.o = true;
                setPaused(true);
                setVisibility(8);
                fueVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((tye) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // axe, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((tye) this.I).a;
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
    public eue(fue fueVar, Context context, bue bueVar) {
        super(context, bueVar, 2);
        this.I = fueVar;
    }
}
