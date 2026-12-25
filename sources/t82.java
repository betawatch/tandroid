// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class t82 implements m2b {
    public File a;
    public boolean b;
    public final /* synthetic */ z6c c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public t82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, z6c z6cVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = z6cVar;
        this.d = frameLayout;
    }

    public final void a() {
        g92 g92Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (chatAttachAlertPhotoLayout.H0 || (g92Var = chatAttachAlertPhotoLayout.h0) == null || g92Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == n2b.b) {
            chatAttachAlertPhotoLayout.K0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
            shutterButton.a(n2b.a);
        } else {
            if (!chatAttachAlertPhotoLayout.M0) {
                bxb.v(null, 2131749201, new b61(chatAttachAlertPhotoLayout.h0, this.c), null);
                return;
            }
            e eVar = y42Var.n1;
            File r0 = cn.r0(null, (eVar instanceof wx1) && ((wx1) eVar).B());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.h0.getCameraSession().setFlipFront((y42Var.n1 instanceof wx1) || y42Var.c2 == 2);
            chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new r82(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
        }
    }
}
