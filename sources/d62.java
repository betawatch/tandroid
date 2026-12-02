// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class d62 implements rpa {
    public File a;
    public boolean b;
    public final /* synthetic */ atb c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public d62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, atb atbVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = atbVar;
        this.d = frameLayout;
    }

    public final void a() {
        p62 p62Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
        if (chatAttachAlertPhotoLayout.E0 || (p62Var = chatAttachAlertPhotoLayout.e0) == null || p62Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == spa.b) {
            chatAttachAlertPhotoLayout.E0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.e0.getCameraSession(), false);
            shutterButton.a(spa.a);
        } else {
            if (!chatAttachAlertPhotoLayout.J0) {
                psb.y(null, 2131749305, new p31(chatAttachAlertPhotoLayout.e0, this.c), null);
                return;
            }
            e eVar = j22Var.k1;
            File r0 = gl.r0(null, (eVar instanceof ov1) && ((ov1) eVar).y());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.e0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.e0.getCameraSession().setFlipFront((j22Var.k1 instanceof ov1) || j22Var.Z1 == 2);
            chatAttachAlertPhotoLayout.E0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.e0.getCameraSessionObject(), new b62(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.e0.startTakePictureAnimation(true);
        }
    }
}
