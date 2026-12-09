// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class sxc extends o0d {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sxc(f2d f2dVar, Context context, e2d e2dVar) {
        super(context, e2dVar, 0);
        this.F = f2dVar;
    }

    @Override // o0d
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                txc txcVar = (txc) obj;
                txcVar.o = true;
                setPaused(true);
                setVisibility(8);
                txcVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((f2d) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // o0d, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((f2d) this.F).a;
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
    public sxc(txc txcVar, Context context, pxc pxcVar) {
        super(context, pxcVar, 2);
        this.F = txcVar;
    }
}
