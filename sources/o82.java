// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o82 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ o82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                ImageView imageView = chatAttachAlertPhotoLayout.G0;
                a92 a92Var = chatAttachAlertPhotoLayout.h0;
                imageView.setImageResource((a92Var == null || !a92Var.isFrontface()) ? R.drawable.camera_revert2 : R.drawable.camera_revert1);
                ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 1.0f).setDuration(100L).start();
                break;
            case 1:
                chatAttachAlertPhotoLayout.B0 = null;
                break;
            case 2:
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.s0 = false;
                a92 a92Var2 = chatAttachAlertPhotoLayout.h0;
                if (a92Var2 != null) {
                    a92Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.q0) {
                    chatAttachAlertPhotoLayout.d.g3.l0();
                }
                a92 a92Var3 = chatAttachAlertPhotoLayout.h0;
                if (a92Var3 != null) {
                    a92Var3.setSystemUiVisibility(1028);
                }
                p82 p82Var = chatAttachAlertPhotoLayout.T;
                if (p82Var != null) {
                    p82Var.invalidate();
                    break;
                }
                break;
            default:
                l9f l9fVar = chatAttachAlertPhotoLayout.A0;
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.K1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.s0 = false;
                p82 p82Var2 = chatAttachAlertPhotoLayout.T;
                if (p82Var2 != null) {
                    p82Var2.invalidate();
                }
                a92 a92Var4 = chatAttachAlertPhotoLayout.h0;
                if (a92Var4 != null) {
                    a92Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                chatAttachAlertPhotoLayout.q0 = false;
                me meVar = chatAttachAlertPhotoLayout.y0;
                if (meVar != null) {
                    meVar.setVisibility(8);
                }
                if (l9fVar != null) {
                    l9fVar.setVisibility(8);
                    l9fVar.setTag(null);
                }
                p82 p82Var3 = chatAttachAlertPhotoLayout.N;
                if (p82Var3 != null) {
                    p82Var3.setVisibility(8);
                }
                a92 a92Var5 = chatAttachAlertPhotoLayout.h0;
                if (a92Var5 != null) {
                    a92Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.h0.setSystemUiVisibility(1024);
                    break;
                }
                break;
        }
    }
}
