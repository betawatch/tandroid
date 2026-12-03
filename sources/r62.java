// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class r62 implements hqa {
    public File a;
    public boolean b;
    public final /* synthetic */ stb c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public r62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, stb stbVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = stbVar;
        this.d = frameLayout;
    }

    public final void a() {
        d72 d72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        x22 x22Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
        if (chatAttachAlertPhotoLayout.E0 || (d72Var = chatAttachAlertPhotoLayout.e0) == null || d72Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == iqa.b) {
            chatAttachAlertPhotoLayout.E0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.e0.getCameraSession(), false);
            shutterButton.a(iqa.a);
        } else {
            if (!chatAttachAlertPhotoLayout.J0) {
                zzb.x(null, 2131749305, new c41(chatAttachAlertPhotoLayout.e0, this.c), null);
                return;
            }
            e eVar = x22Var.k1;
            File r0 = pl.r0(null, (eVar instanceof cw1) && ((cw1) eVar).y());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.e0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.e0.getCameraSession().setFlipFront((x22Var.k1 instanceof cw1) || x22Var.Z1 == 2);
            chatAttachAlertPhotoLayout.E0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.e0.getCameraSessionObject(), new p62(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.e0.startTakePictureAnimation(true);
        }
    }
}
