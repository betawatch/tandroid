// default package

import android.os.Build;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ e52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z = ChatAttachAlertPhotoLayout.t1;
                chatAttachAlertPhotoLayout.b.c.removeView(chatAttachAlertPhotoLayout.Q);
                chatAttachAlertPhotoLayout.Q = null;
                break;
            case 1:
                boolean z2 = ChatAttachAlertPhotoLayout.t1;
                chatAttachAlertPhotoLayout.x.setVisibility(8);
                break;
            case 2:
                boolean z3 = ChatAttachAlertPhotoLayout.t1;
                chatAttachAlertPhotoLayout.w0(false);
                chatAttachAlertPhotoLayout.o0 = null;
                break;
            case 3:
                boolean z4 = ChatAttachAlertPhotoLayout.t1;
                chatAttachAlertPhotoLayout.w0(false);
                chatAttachAlertPhotoLayout.o0 = null;
                break;
            case 4:
                boolean z5 = ChatAttachAlertPhotoLayout.t1;
                chatAttachAlertPhotoLayout.H.f();
                break;
            case 5:
                boolean z6 = ChatAttachAlertPhotoLayout.t1;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                if (rr.b(s12Var.Z1.getParentActivity(), "android.permission.CAMERA") == 0) {
                    chatAttachAlertPhotoLayout.k0();
                    break;
                } else {
                    try {
                        s12Var.Z1.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
            default:
                boolean z7 = ChatAttachAlertPhotoLayout.t1;
                try {
                    int i = Build.VERSION.SDK_INT;
                    s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                    if (i >= 33) {
                        s12Var2.Z1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                    } else {
                        s12Var2.Z1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    }
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
