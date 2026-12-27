// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o82 implements e3b {
    public File a;
    public boolean b;
    public final /* synthetic */ krd c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public o82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, krd krdVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = krdVar;
        this.d = frameLayout;
    }

    public final void a() {
        b92 b92Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (chatAttachAlertPhotoLayout.H0 || (b92Var = chatAttachAlertPhotoLayout.h0) == null || b92Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == f3b.b) {
            chatAttachAlertPhotoLayout.K0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
            shutterButton.a(f3b.a);
        } else {
            if (!chatAttachAlertPhotoLayout.M0) {
                ayb.v(null, 2131749201, new x51(chatAttachAlertPhotoLayout.h0, this.c), null);
                return;
            }
            e eVar = t42Var.n1;
            File r0 = an.r0(null, (eVar instanceof rx1) && ((rx1) eVar).B());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.h0.getCameraSession().setFlipFront((t42Var.n1 instanceof rx1) || t42Var.c2 == 2);
            chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new m82(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
        }
    }
}
