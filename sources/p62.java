// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p62 implements yta {
    public File a;
    public boolean b;
    public final /* synthetic */ ule c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public p62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, ule uleVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = uleVar;
        this.d = frameLayout;
    }

    public final void a() {
        c72 c72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        w22 w22Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (chatAttachAlertPhotoLayout.H0 || (c72Var = chatAttachAlertPhotoLayout.h0) == null || c72Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == zta.b) {
            chatAttachAlertPhotoLayout.K0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
            shutterButton.a(zta.a);
        } else {
            if (!chatAttachAlertPhotoLayout.M0) {
                mob.w(null, 2131749201, new v41(chatAttachAlertPhotoLayout.h0, this.c), null);
                return;
            }
            e eVar = w22Var.n1;
            File r0 = nm.r0(null, (eVar instanceof yv1) && ((yv1) eVar).C());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.h0.getCameraSession().setFlipFront((w22Var.n1 instanceof yv1) || w22Var.c2 == 2);
            chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new n62(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
        }
    }
}
