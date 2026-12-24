// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                d72 d72Var = chatAttachAlertPhotoLayout.e0;
                imageView.setImageResource((d72Var == null || !d72Var.isFrontface()) ? R.drawable.camera_revert2 : R.drawable.camera_revert1);
                ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 1.0f).setDuration(100L).start();
                break;
            case 1:
                chatAttachAlertPhotoLayout.y0 = null;
                break;
            case 2:
                chatAttachAlertPhotoLayout.A1.e();
                chatAttachAlertPhotoLayout.p0 = false;
                d72 d72Var2 = chatAttachAlertPhotoLayout.e0;
                if (d72Var2 != null) {
                    d72Var2.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                if (chatAttachAlertPhotoLayout.n0) {
                    chatAttachAlertPhotoLayout.d.d3.T();
                }
                d72 d72Var3 = chatAttachAlertPhotoLayout.e0;
                if (d72Var3 != null) {
                    d72Var3.setSystemUiVisibility(1028);
                }
                s62 s62Var = chatAttachAlertPhotoLayout.Q;
                if (s62Var != null) {
                    s62Var.invalidate();
                    break;
                }
                break;
            default:
                eid eidVar = chatAttachAlertPhotoLayout.x0;
                chatAttachAlertPhotoLayout.A1.e();
                chatAttachAlertPhotoLayout.H1 = false;
                chatAttachAlertPhotoLayout.setAlertKeepScreenOn(false);
                chatAttachAlertPhotoLayout.setCameraOpenProgress(0.0f);
                chatAttachAlertPhotoLayout.p0 = false;
                s62 s62Var2 = chatAttachAlertPhotoLayout.Q;
                if (s62Var2 != null) {
                    s62Var2.invalidate();
                }
                d72 d72Var4 = chatAttachAlertPhotoLayout.e0;
                if (d72Var4 != null) {
                    d72Var4.invalidateOutline();
                    chatAttachAlertPhotoLayout.e0.invalidate();
                }
                chatAttachAlertPhotoLayout.n0 = false;
                kd kdVar = chatAttachAlertPhotoLayout.v0;
                if (kdVar != null) {
                    kdVar.setVisibility(8);
                }
                if (eidVar != null) {
                    eidVar.setVisibility(8);
                    eidVar.setTag(null);
                }
                s62 s62Var3 = chatAttachAlertPhotoLayout.K;
                if (s62Var3 != null) {
                    s62Var3.setVisibility(8);
                }
                d72 d72Var5 = chatAttachAlertPhotoLayout.e0;
                if (d72Var5 != null) {
                    d72Var5.setFpsLimit(30);
                    chatAttachAlertPhotoLayout.e0.setSystemUiVisibility(1024);
                    break;
                }
                break;
        }
    }
}
