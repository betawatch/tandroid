// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ts8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ PhotoViewer c;

    public /* synthetic */ ts8(PhotoViewer photoViewer, View view, byte b) {
        this.a = b;
        this.c = photoViewer;
        this.b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        View view = this.b;
        PhotoViewer photoViewer = this.c;
        switch (b) {
            case 0:
                photoViewer.E3 = false;
                photoViewer.l4.run();
                cn.h3(new bj8(this, view, (byte) 12), 100L);
                break;
            default:
                photoViewer.E3 = false;
                view.setOutlineProvider(null);
                ImageView imageView = photoViewer.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                xt8 xt8Var = photoViewer.I2;
                if (xt8Var != null) {
                    xt8Var.setOutlineProvider(null);
                }
                SurfaceView surfaceView = photoViewer.G2;
                if (surfaceView != null) {
                    surfaceView.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
