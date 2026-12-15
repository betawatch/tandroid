// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class czc extends y1d {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public czc(p3d p3dVar, Context context, q2d q2dVar) {
        super(context, q2dVar, 0);
        this.F = p3dVar;
    }

    @Override // y1d
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                dzc dzcVar = (dzc) obj;
                dzcVar.o = true;
                setPaused(true);
                setVisibility(8);
                dzcVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((p3d) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // y1d, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((p3d) this.F).a;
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
    public czc(dzc dzcVar, Context context, zyc zycVar) {
        super(context, zycVar, 2);
        this.F = dzcVar;
    }
}
