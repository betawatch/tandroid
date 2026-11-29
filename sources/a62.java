// default package

import android.os.Build;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ a62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.b.c.removeView(chatAttachAlertPhotoLayout.Q);
                chatAttachAlertPhotoLayout.Q = null;
                break;
            case 1:
                boolean z2 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.x.setVisibility(8);
                break;
            case 2:
                boolean z3 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.x0(false);
                chatAttachAlertPhotoLayout.o0 = null;
                break;
            case 3:
                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.x0(false);
                chatAttachAlertPhotoLayout.o0 = null;
                break;
            case 4:
                boolean z5 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.H.f();
                break;
            case 5:
                boolean z6 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout.S();
                break;
            case 6:
                boolean z7 = ChatAttachAlertPhotoLayout.x1;
                o22 o22Var = chatAttachAlertPhotoLayout.b;
                if (rs.b(o22Var.Z1.getParentActivity(), "android.permission.CAMERA") == 0) {
                    chatAttachAlertPhotoLayout.m0();
                    break;
                } else {
                    try {
                        o22Var.Z1.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
            default:
                boolean z8 = ChatAttachAlertPhotoLayout.x1;
                try {
                    int i = Build.VERSION.SDK_INT;
                    o22 o22Var2 = chatAttachAlertPhotoLayout.b;
                    if (i >= 33) {
                        o22Var2.Z1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                    } else {
                        o22Var2.Z1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    }
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
