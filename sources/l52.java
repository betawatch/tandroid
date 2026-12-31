// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l52 implements gna {
    public File a;
    public boolean b;
    public final /* synthetic */ wue c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public l52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, wue wueVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = wueVar;
        this.d = frameLayout;
    }

    public final void a() {
        x52 x52Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.z0;
        if (chatAttachAlertPhotoLayout.H0 || (x52Var = chatAttachAlertPhotoLayout.h0) == null || x52Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == hna.b) {
            chatAttachAlertPhotoLayout.K0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.h0.getCameraSession(), false);
            shutterButton.a(hna.a);
        } else {
            if (!chatAttachAlertPhotoLayout.M0) {
                loa.v(null, 2131749201, new j41(chatAttachAlertPhotoLayout.h0, this.c), null);
                return;
            }
            e eVar = s12Var.n1;
            File r0 = pm.r0(null, (eVar instanceof wu1) && ((wu1) eVar).B());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.h0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.h0.getCameraSession().setFlipFront((s12Var.n1 instanceof wu1) || s12Var.c2 == 2);
            chatAttachAlertPhotoLayout.H0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.h0.getCameraSessionObject(), new j52(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.h0.startTakePictureAnimation(true);
        }
    }
}
