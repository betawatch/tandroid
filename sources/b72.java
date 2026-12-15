// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class b72 implements CameraView.CameraViewDelegate {
    public final /* synthetic */ ChatAttachAlertPhotoLayout a;

    public b72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = chatAttachAlertPhotoLayout;
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.a;
        ImageView imageView = chatAttachAlertPhotoLayout.D0;
        ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
        i72 i72Var = chatAttachAlertPhotoLayout.e0;
        if (i72Var == null || i72Var.getCameraSession() == null) {
            return;
        }
        String currentFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getCurrentFlashMode();
        String nextFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getNextFlashMode();
        if (currentFlashMode == null || nextFlashMode == null) {
            return;
        }
        if (currentFlashMode.equals(nextFlashMode)) {
            for (int i = 0; i < 2; i++) {
                imageViewArr[i].setVisibility(4);
                imageViewArr[i].setAlpha(0.0f);
                imageViewArr[i].setTranslationY(0.0f);
            }
        } else {
            ChatAttachAlertPhotoLayout.O0(imageViewArr[0], chatAttachAlertPhotoLayout.e0.getCameraSession().getCurrentFlashMode());
            int i2 = 0;
            while (i2 < 2) {
                imageViewArr[i2].setVisibility(i2 == 0 ? 0 : 4);
                imageViewArr[i2].setAlpha((i2 == 0 && chatAttachAlertPhotoLayout.n0) ? 1.0f : 0.0f);
                imageViewArr[i2].setTranslationY(0.0f);
                i2++;
            }
        }
        imageView.setImageResource(chatAttachAlertPhotoLayout.e0.isFrontface() ? R.drawable.camera_revert1 : R.drawable.camera_revert2);
        imageView.setVisibility(chatAttachAlertPhotoLayout.e0.hasFrontFaceCamera() ? 0 : 4);
        if (chatAttachAlertPhotoLayout.n0) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        chatAttachAlertPhotoLayout.d0 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.e0, (Property<i72, Float>) View.ALPHA, 0.0f, 1.0f));
        chatAttachAlertPhotoLayout.d0.setDuration(180L);
        chatAttachAlertPhotoLayout.d0.addListener(new o91(this, (byte) 18));
        chatAttachAlertPhotoLayout.d0.start();
    }
}
