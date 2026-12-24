// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class lcd extends ifd {
    public final /* synthetic */ byte H = 0;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lcd(ygd ygdVar, Context context, g8d g8dVar) {
        super(context, g8dVar, 0);
        this.I = ygdVar;
    }

    @Override // ifd
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                mcd mcdVar = (mcd) obj;
                mcdVar.o = true;
                setPaused(true);
                setVisibility(8);
                mcdVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((ygd) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // ifd, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((ygd) this.I).a;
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
    public lcd(mcd mcdVar, Context context, icd icdVar) {
        super(context, icdVar, 2);
        this.I = mcdVar;
    }
}
