// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class cvc extends yxc {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvc(pzc pzcVar, Context context, hqc hqcVar) {
        super(context, hqcVar, 0);
        this.F = pzcVar;
    }

    @Override // yxc
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                dvc dvcVar = (dvc) obj;
                dvcVar.o = true;
                setPaused(true);
                setVisibility(8);
                dvcVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((pzc) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // yxc, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((pzc) this.F).a;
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
    public cvc(dvc dvcVar, Context context, zuc zucVar) {
        super(context, zucVar, 2);
        this.F = dvcVar;
    }
}
