// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class huc extends cxc {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public huc(uyc uycVar, Context context, lpc lpcVar) {
        super(context, lpcVar, 0);
        this.F = uycVar;
    }

    @Override // cxc
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                iuc iucVar = (iuc) obj;
                iucVar.o = true;
                setPaused(true);
                setVisibility(8);
                iucVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((uyc) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // cxc, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((uyc) this.F).a;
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
    public huc(iuc iucVar, Context context, euc eucVar) {
        super(context, eucVar, 2);
        this.F = iucVar;
    }
}
