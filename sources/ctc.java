// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ctc extends yvc {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctc(pxc pxcVar, Context context, zoc zocVar) {
        super(context, zocVar, 0);
        this.F = pxcVar;
    }

    @Override // yvc
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                dtc dtcVar = (dtc) obj;
                dtcVar.o = true;
                setPaused(true);
                setVisibility(8);
                dtcVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((pxc) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // yvc, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((pxc) this.F).a;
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
    public ctc(dtc dtcVar, Context context, zsc zscVar) {
        super(context, zscVar, 2);
        this.F = dtcVar;
    }
}
