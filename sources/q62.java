// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class q62 implements hqa {
    public File a;
    public boolean b;
    public final /* synthetic */ stb c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public q62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, stb stbVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = stbVar;
        this.d = frameLayout;
    }

    public final void a() {
        c72 c72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
        if (chatAttachAlertPhotoLayout.E0 || (c72Var = chatAttachAlertPhotoLayout.e0) == null || c72Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == iqa.b) {
            chatAttachAlertPhotoLayout.E0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.e0.getCameraSession(), false);
            shutterButton.a(iqa.a);
        } else {
            if (!chatAttachAlertPhotoLayout.J0) {
                utb.x(null, 2131749305, new b41(chatAttachAlertPhotoLayout.e0, this.c), null);
                return;
            }
            e eVar = w22Var.k1;
            File r0 = ol.r0(null, (eVar instanceof bw1) && ((bw1) eVar).y());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.e0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.e0.getCameraSession().setFlipFront((w22Var.k1 instanceof bw1) || w22Var.Z1 == 2);
            chatAttachAlertPhotoLayout.E0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.e0.getCameraSessionObject(), new o62(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.e0.startTakePictureAnimation(true);
        }
    }
}
