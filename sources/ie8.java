// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ie8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ PhotoViewer c;

    public /* synthetic */ ie8(PhotoViewer photoViewer, View view, byte b) {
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
                pm.i3(new j58(this, view, (byte) 14), 100L);
                break;
            default:
                photoViewer.E3 = false;
                view.setOutlineProvider(null);
                ImageView imageView = photoViewer.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                lf8 lf8Var = photoViewer.I2;
                if (lf8Var != null) {
                    lf8Var.setOutlineProvider(null);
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
