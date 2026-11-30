// default package

import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l52 implements joa {
    public File a;
    public boolean b;
    public final /* synthetic */ trb c;
    public final /* synthetic */ ex0 d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public l52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, trb trbVar, ex0 ex0Var) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = trbVar;
        this.d = ex0Var;
    }

    public final void a() {
        x52 x52Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        s12 s12Var = chatAttachAlertPhotoLayout.b;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.l0;
        if (chatAttachAlertPhotoLayout.t0 || (x52Var = chatAttachAlertPhotoLayout.Q) == null || x52Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == koa.b) {
            chatAttachAlertPhotoLayout.p0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.Q.getCameraSession(), false);
            shutterButton.a(koa.a);
        } else {
            if (!chatAttachAlertPhotoLayout.y0) {
                irb.y(null, 2131749305, new e31(chatAttachAlertPhotoLayout.Q, this.c), null);
                return;
            }
            e eVar = s12Var.Z1;
            File r0 = hl.r0(null, (eVar instanceof cv1) && ((cv1) eVar).x());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.Q.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.Q.getCameraSession().setFlipFront((s12Var.Z1 instanceof cv1) || s12Var.N2 == 2);
            chatAttachAlertPhotoLayout.t0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.Q.getCameraSessionObject(), new j52(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.Q.startTakePictureAnimation(true);
        }
    }
}
