// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class fuc extends bxc {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fuc(tyc tycVar, Context context, kpc kpcVar) {
        super(context, kpcVar, 0);
        this.F = tycVar;
    }

    @Override // bxc
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                guc gucVar = (guc) obj;
                gucVar.o = true;
                setPaused(true);
                setVisibility(8);
                gucVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((tyc) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // bxc, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((tyc) this.F).a;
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
    public fuc(guc gucVar, Context context, cuc cucVar) {
        super(context, cucVar, 2);
        this.F = gucVar;
    }
}
