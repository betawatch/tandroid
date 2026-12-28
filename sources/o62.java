// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class o62 implements fsa {
    public File a;
    public boolean b;
    public final /* synthetic */ wie c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public o62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, wie wieVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = wieVar;
        this.d = frameLayout;
    }

    public final void a() {
        b72 b72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        v22 v22Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (chatAttachAlertPhotoLayout.H0 || (b72Var = chatAttachAlertPhotoLayout.h0) == null || b72Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == gsa.b) {
            chatAttachAlertPhotoLayout.K0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
            shutterButton.a(gsa.a);
        } else {
            if (!chatAttachAlertPhotoLayout.M0) {
                emb.w(null, 2131749201, new u41(chatAttachAlertPhotoLayout.h0, this.c), null);
                return;
            }
            e eVar = v22Var.n1;
            File r0 = nm.r0(null, (eVar instanceof yv1) && ((yv1) eVar).C());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.h0.getCameraSession().setFlipFront((v22Var.n1 instanceof yv1) || v22Var.c2 == 2);
            chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new m62(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
        }
    }
}
