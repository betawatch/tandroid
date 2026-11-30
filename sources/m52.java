// default package

import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m52 implements cna {
    public File a;
    public boolean b;
    public final /* synthetic */ kqb c;
    public final /* synthetic */ ex0 d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public m52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, kqb kqbVar, ex0 ex0Var) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = kqbVar;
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
        if (shutterButton.getState() == dna.b) {
            chatAttachAlertPhotoLayout.n0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.Q.getCameraSession(), false);
            shutterButton.a(dna.a);
        } else {
            if (!chatAttachAlertPhotoLayout.y0) {
                mqb.x(null, 2131749305, new e31(chatAttachAlertPhotoLayout.Q, this.c), null);
                return;
            }
            e eVar = s12Var.Z1;
            File r0 = gl.r0(null, (eVar instanceof cv1) && ((cv1) eVar).y());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.Q.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.Q.getCameraSession().setFlipFront((s12Var.Z1 instanceof cv1) || s12Var.N2 == 2);
            chatAttachAlertPhotoLayout.t0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.Q.getCameraSessionObject(), new k52(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.Q.startTakePictureAnimation(true);
        }
    }
}
