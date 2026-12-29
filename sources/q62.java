// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q62 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ q62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                c72 c72Var = chatAttachAlertPhotoLayout.h0;
                imageView.setImageResource((c72Var == null || !c72Var.isFrontface()) ? R.drawable.camera_revert2 : R.drawable.camera_revert1);
                ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 1.0f).setDuration(100L).start();
                break;
            case 1:
                chatAttachAlertPhotoLayout.B0 = null;
                break;
            case 2:
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.s0 = false;
                c72 c72Var2 = chatAttachAlertPhotoLayout.h0;
                if (c72Var2 != null) {
                    c72Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.q0) {
                    chatAttachAlertPhotoLayout.d.g3.B0();
                }
                c72 c72Var3 = chatAttachAlertPhotoLayout.h0;
                if (c72Var3 != null) {
                    c72Var3.setSystemUiVisibility(1028);
                }
                r62 r62Var = chatAttachAlertPhotoLayout.T;
                if (r62Var != null) {
                    r62Var.invalidate();
                    break;
                }
                break;
            default:
                e5g e5gVar = chatAttachAlertPhotoLayout.A0;
                chatAttachAlertPhotoLayout.D1.e();
                chatAttachAlertPhotoLayout.K1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.s0 = false;
                r62 r62Var2 = chatAttachAlertPhotoLayout.T;
                if (r62Var2 != null) {
                    r62Var2.invalidate();
                }
                c72 c72Var4 = chatAttachAlertPhotoLayout.h0;
                if (c72Var4 != null) {
                    c72Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.h0.invalidate();
                }
                chatAttachAlertPhotoLayout.q0 = false;
                ie ieVar = chatAttachAlertPhotoLayout.y0;
                if (ieVar != null) {
                    ieVar.setVisibility(8);
                }
                if (e5gVar != null) {
                    e5gVar.setVisibility(8);
                    e5gVar.setTag(null);
                }
                r62 r62Var3 = chatAttachAlertPhotoLayout.N;
                if (r62Var3 != null) {
                    r62Var3.setVisibility(8);
                }
                c72 c72Var5 = chatAttachAlertPhotoLayout.h0;
                if (c72Var5 != null) {
                    c72Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.h0.setSystemUiVisibility(1024);
                    break;
                }
                break;
        }
    }
}
