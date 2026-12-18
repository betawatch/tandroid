// default package

import android.os.Build;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ n72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                z2b z2bVar = chatAttachAlertPhotoLayout.d.k2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = chatAttachAlertPhotoLayout.Q.getPopupLayout();
                i3b menuOverlay = z2bVar.getMenuOverlay();
                if (menuOverlay != null && z2bVar.c.a[0] != null && z2bVar.getTitlesAlpha() > 0.0f) {
                    if (!menuOverlay.e(z2bVar) || !menuOverlay.L) {
                        menuOverlay.f(z2bVar, null, popupLayout);
                        break;
                    } else {
                        menuOverlay.a(true);
                        break;
                    }
                }
                break;
            case 6:
                boolean z7 = ChatAttachAlertPhotoLayout.T1;
                d42 d42Var = chatAttachAlertPhotoLayout.d;
                if (ud.b(d42Var.n1.getParentActivity(), "android.permission.CAMERA") == 0) {
                    chatAttachAlertPhotoLayout.H0();
                    break;
                } else {
                    try {
                        d42Var.n1.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
            default:
                boolean z8 = ChatAttachAlertPhotoLayout.T1;
                try {
                    int i = Build.VERSION.SDK_INT;
                    d42 d42Var2 = chatAttachAlertPhotoLayout.d;
                    if (i >= 33) {
                        d42Var2.n1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                    } else {
                        d42Var2.n1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    }
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
