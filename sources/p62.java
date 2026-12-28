// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p62 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ p62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                b72 b72Var = chatAttachAlertPhotoLayout.h0;
                imageView.setImageResource((b72Var == null || !b72Var.isFrontface()) ? R.drawable.camera_revert2 : R.drawable.camera_revert1);
                ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 1.0f).setDuration(100L).start();
                break;
            case 1:
                chatAttachAlertPhotoLayout.B0 = null;
                break;
            case 2:
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.s0 = false;
                b72 b72Var2 = chatAttachAlertPhotoLayout.h0;
                if (b72Var2 != null) {
                    b72Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.q0) {
                    chatAttachAlertPhotoLayout.d.g3.B0();
                }
                b72 b72Var3 = chatAttachAlertPhotoLayout.h0;
                if (b72Var3 != null) {
                    b72Var3.setSystemUiVisibility(1028);
                }
                q62 q62Var = chatAttachAlertPhotoLayout.T;
                if (q62Var != null) {
                    q62Var.invalidate();
                    break;
                }
                break;
            default:
                k1g k1gVar = chatAttachAlertPhotoLayout.A0;
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.K1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.s0 = false;
                q62 q62Var2 = chatAttachAlertPhotoLayout.T;
                if (q62Var2 != null) {
                    q62Var2.invalidate();
                }
                b72 b72Var4 = chatAttachAlertPhotoLayout.h0;
                if (b72Var4 != null) {
                    b72Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                chatAttachAlertPhotoLayout.q0 = false;
                ie ieVar = chatAttachAlertPhotoLayout.y0;
                if (ieVar != null) {
                    ieVar.setVisibility(8);
                }
                if (k1gVar != null) {
                    k1gVar.setVisibility(8);
                    k1gVar.setTag(null);
                }
                q62 q62Var3 = chatAttachAlertPhotoLayout.N;
                if (q62Var3 != null) {
                    q62Var3.setVisibility(8);
                }
                b72 b72Var5 = chatAttachAlertPhotoLayout.h0;
                if (b72Var5 != null) {
                    b72Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.h0.setSystemUiVisibility(1024);
                    break;
                }
                break;
        }
    }
}
