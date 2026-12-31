// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class cyf extends v0g {
    public final /* synthetic */ byte H = 0;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cyf(l2g l2gVar, Context context, tof tofVar) {
        super(context, tofVar, 0);
        this.I = l2gVar;
    }

    @Override // v0g
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                dyf dyfVar = (dyf) obj;
                dyfVar.o = true;
                setPaused(true);
                setVisibility(8);
                dyfVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((l2g) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // v0g, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((l2g) this.I).a;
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
    public cyf(dyf dyfVar, Context context, zxf zxfVar) {
        super(context, zxfVar, 2);
        this.I = dyfVar;
    }
}
