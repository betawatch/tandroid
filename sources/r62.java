// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r62 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ r62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                ImageView imageView = chatAttachAlertPhotoLayout.D0;
                c72 c72Var = chatAttachAlertPhotoLayout.e0;
                imageView.setImageResource((c72Var == null || !c72Var.isFrontface()) ? R.drawable.camera_revert2 : R.drawable.camera_revert1);
                ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 1.0f).setDuration(100L).start();
                break;
            case 1:
                chatAttachAlertPhotoLayout.y0 = null;
                break;
            case 2:
                chatAttachAlertPhotoLayout.u1.e();
                chatAttachAlertPhotoLayout.p0 = false;
                c72 c72Var2 = chatAttachAlertPhotoLayout.e0;
                if (c72Var2 != null) {
                    c72Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.n0) {
                    chatAttachAlertPhotoLayout.d.d3.b0();
                }
                c72 c72Var3 = chatAttachAlertPhotoLayout.e0;
                if (c72Var3 != null) {
                    c72Var3.setSystemUiVisibility(1028);
                }
                s62 s62Var = chatAttachAlertPhotoLayout.Q;
                if (s62Var != null) {
                    s62Var.invalidate();
                    break;
                }
                break;
            default:
                xbd xbdVar = chatAttachAlertPhotoLayout.x0;
                chatAttachAlertPhotoLayout.u1.e();
                chatAttachAlertPhotoLayout.B1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.p0 = false;
                s62 s62Var2 = chatAttachAlertPhotoLayout.Q;
                if (s62Var2 != null) {
                    s62Var2.invalidate();
                }
                c72 c72Var4 = chatAttachAlertPhotoLayout.e0;
                if (c72Var4 != null) {
                    c72Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                chatAttachAlertPhotoLayout.n0 = false;
                hd hdVar = chatAttachAlertPhotoLayout.v0;
                if (hdVar != null) {
                    hdVar.setVisibility(8);
                }
                if (xbdVar != null) {
                    xbdVar.setVisibility(8);
                    xbdVar.setTag(null);
                }
                s62 s62Var3 = chatAttachAlertPhotoLayout.K;
                if (s62Var3 != null) {
                    s62Var3.setVisibility(8);
                }
                c72 c72Var5 = chatAttachAlertPhotoLayout.e0;
                if (c72Var5 != null) {
                    c72Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.e0.setSystemUiVisibility(1024);
                    break;
                }
                break;
        }
    }
}
