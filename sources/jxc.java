// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class jxc extends g0d {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jxc(v1d v1dVar, Context context, jnc jncVar) {
        super(context, jncVar, 0);
        this.F = v1dVar;
    }

    @Override // g0d
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                kxc kxcVar = (kxc) obj;
                kxcVar.o = true;
                setPaused(true);
                setVisibility(8);
                kxcVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((v1d) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // g0d, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((v1d) this.F).a;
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
    public jxc(kxc kxcVar, Context context, gxc gxcVar) {
        super(context, gxcVar, 2);
        this.F = kxcVar;
    }
}
