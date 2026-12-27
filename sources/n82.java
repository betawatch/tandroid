// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n82 implements f2b {
    public File a;
    public boolean b;
    public final /* synthetic */ bqd c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public n82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, bqd bqdVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = bqdVar;
        this.d = frameLayout;
    }

    public final void a() {
        a92 a92Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (chatAttachAlertPhotoLayout.H0 || (a92Var = chatAttachAlertPhotoLayout.h0) == null || a92Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == g2b.b) {
            chatAttachAlertPhotoLayout.K0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
            shutterButton.a(g2b.a);
        } else {
            if (!chatAttachAlertPhotoLayout.M0) {
                uwb.v(null, 2131749201, new w51(chatAttachAlertPhotoLayout.h0, this.c), null);
                return;
            }
            e eVar = s42Var.n1;
            File r0 = an.r0(null, (eVar instanceof qx1) && ((qx1) eVar).B());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.h0.getCameraSession().setFlipFront((s42Var.n1 instanceof qx1) || s42Var.c2 == 2);
            chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new l82(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
        }
    }
}
