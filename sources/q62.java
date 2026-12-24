// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class q62 implements vva {
    public File a;
    public boolean b;
    public final /* synthetic */ k0c c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ ChatAttachAlertPhotoLayout e;

    public q62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, k0c k0cVar, FrameLayout frameLayout) {
        this.e = chatAttachAlertPhotoLayout;
        this.c = k0cVar;
        this.d = frameLayout;
    }

    public final void a() {
        d72 d72Var;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        u22 u22Var = chatAttachAlertPhotoLayout.d;
        ShutterButton shutterButton = chatAttachAlertPhotoLayout.w0;
        if (chatAttachAlertPhotoLayout.E0 || (d72Var = chatAttachAlertPhotoLayout.e0) == null || d72Var.getCameraSession() == null) {
            return;
        }
        byte b = 0;
        if (shutterButton.getState() == wva.b) {
            chatAttachAlertPhotoLayout.K0();
            CameraController.getInstance().stopVideoRecording(chatAttachAlertPhotoLayout.e0.getCameraSession(), false);
            shutterButton.a(wva.a);
        } else {
            if (!chatAttachAlertPhotoLayout.J0) {
                m0c.x(null, 2131749231, new j41(chatAttachAlertPhotoLayout.e0, this.c), null);
                return;
            }
            e eVar = u22Var.k1;
            File r0 = bm.r0(null, (eVar instanceof zv1) && ((zv1) eVar).z());
            boolean isSameTakePictureOrientation = chatAttachAlertPhotoLayout.e0.getCameraSession().isSameTakePictureOrientation();
            chatAttachAlertPhotoLayout.e0.getCameraSession().setFlipFront((u22Var.k1 instanceof zv1) || u22Var.Z1 == 2);
            chatAttachAlertPhotoLayout.E0 = CameraController.getInstance().takePicture(r0, false, chatAttachAlertPhotoLayout.e0.getCameraSessionObject(), new o62(this, r0, isSameTakePictureOrientation, b));
            chatAttachAlertPhotoLayout.e0.startTakePictureAnimation(true);
        }
    }
}
