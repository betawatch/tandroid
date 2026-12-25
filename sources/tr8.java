// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tr8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;
    public final /* synthetic */ PhotoViewer c;

    public /* synthetic */ tr8(PhotoViewer photoViewer, View view, byte b) {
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
                cn.h3(new vk8(this, view, (byte) 9), 100L);
                break;
            default:
                photoViewer.E3 = false;
                view.setOutlineProvider(null);
                ImageView imageView = photoViewer.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                xs8 xs8Var = photoViewer.I2;
                if (xs8Var != null) {
                    xs8Var.setOutlineProvider(null);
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
