// default package

import android.os.Build;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class i82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ i82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.Q.setVisibility(8);
                break;
            case 1:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.S0(false);
                chatAttachAlertPhotoLayout.C0 = null;
                break;
            case 2:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.S0(false);
                chatAttachAlertPhotoLayout.C0 = null;
                break;
            case 3:
                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.V.f();
                break;
            case 4:
                boolean z5 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.h0();
                break;
            case 5:
                boolean z6 = ChatAttachAlertPhotoLayout.T1;
                v3b v3bVar = chatAttachAlertPhotoLayout.d.k2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = chatAttachAlertPhotoLayout.Q.getPopupLayout();
                e4b menuOverlay = v3bVar.getMenuOverlay();
                if (menuOverlay != null && v3bVar.c.a[0] != null && v3bVar.getTitlesAlpha() > 0.0f) {
                    if (!menuOverlay.g(v3bVar) || !menuOverlay.L) {
                        menuOverlay.h(v3bVar, null, popupLayout);
                        break;
                    } else {
                        menuOverlay.a(true);
                        break;
                    }
                }
                break;
            case 6:
                boolean z7 = ChatAttachAlertPhotoLayout.T1;
                y42 y42Var = chatAttachAlertPhotoLayout.d;
                if (ue.b(y42Var.n1.getParentActivity(), "android.permission.CAMERA") == 0) {
                    chatAttachAlertPhotoLayout.H0();
                    break;
                } else {
                    try {
                        y42Var.n1.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
            default:
                boolean z8 = ChatAttachAlertPhotoLayout.T1;
                try {
                    int i = Build.VERSION.SDK_INT;
                    y42 y42Var2 = chatAttachAlertPhotoLayout.d;
                    if (i >= 33) {
                        y42Var2.n1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                    } else {
                        y42Var2.n1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    }
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
