// default package

import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h62 implements lna {
    public File a;
    public boolean b;
    public final /* synthetic */ wqb c;
    public final /* synthetic */ dy0 d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public h62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, wqb wqbVar, dy0 dy0Var) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = wqbVar;
        this.d = dy0Var;
    }

    public final void a() {
        t62 t62Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        o22 o22Var = chatAttachAlertPhotoLayout.b;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.l0;
        if (chatAttachAlertPhotoLayout.t0 || (t62Var = chatAttachAlertPhotoLayout.Q) == null || t62Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == mna.b) {
            chatAttachAlertPhotoLayout.p0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.Q.getCameraSession(), false);
            shutterButton.a(mna.a);
        } else {
            if (!chatAttachAlertPhotoLayout.y0) {
                yqb.x(null, 2131749281, new d41(chatAttachAlertPhotoLayout.Q, this.c), null);
                return;
            }
            e eVar = o22Var.Z1;
            File q0 = hm.q0(null, (eVar instanceof zv1) && ((zv1) eVar).x());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.Q.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.Q.getCameraSession().setFlipFront((o22Var.Z1 instanceof zv1) || o22Var.N2 == 2);
            chatAttachAlertPhotoLayout.t0 = CameraController.getInstance().takePicture(q0, false, chatAttachAlertPhotoLayout.Q.getCameraSessionObject(), new f62(this, q0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.Q.startTakePictureAnimation(true);
        }
    }
}
