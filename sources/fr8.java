// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fr8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ PhotoViewer c;

    public /* synthetic */ fr8(PhotoViewer photoViewer, View view, byte b) {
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
                cm.g3(new ik8(this, view, (byte) 9), 100L);
                break;
            default:
                photoViewer.E3 = false;
                view.setOutlineProvider(null);
                ImageView imageView = photoViewer.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                ks8 ks8Var = photoViewer.I2;
                if (ks8Var != null) {
                    ks8Var.setOutlineProvider(null);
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
