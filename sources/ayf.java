// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ayf extends r0g {
    public final /* synthetic */ byte H = 0;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayf(h2g h2gVar, Context context, fpf fpfVar) {
        super(context, fpfVar, 0);
        this.I = h2gVar;
    }

    @Override // r0g
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                byf byfVar = (byf) obj;
                byfVar.o = true;
                setPaused(true);
                setVisibility(8);
                byfVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((h2g) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // r0g, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((h2g) this.I).a;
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
    public ayf(byf byfVar, Context context, xxf xxfVar) {
        super(context, xxfVar, 2);
        this.I = byfVar;
    }
}
