// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class bbd extends xdd {
    public final /* synthetic */ byte H = 0;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bbd(rfd rfdVar, Context context, z5d z5dVar) {
        super(context, z5dVar, 0);
        this.I = rfdVar;
    }

    @Override // xdd
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                cbd cbdVar = (cbd) obj;
                cbdVar.o = true;
                setPaused(true);
                setVisibility(8);
                cbdVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((rfd) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // xdd, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((rfd) this.I).a;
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
    public bbd(cbd cbdVar, Context context, yad yadVar) {
        super(context, yadVar, 2);
        this.I = cbdVar;
    }
}
