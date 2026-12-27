// default package

import android.os.Build;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ c82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                chatAttachAlertPhotoLayout.i0();
                break;
            case 5:
                boolean z6 = ChatAttachAlertPhotoLayout.T1;
                o3b o3bVar = chatAttachAlertPhotoLayout.d.k2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = chatAttachAlertPhotoLayout.Q.getPopupLayout();
                x3b menuOverlay = o3bVar.getMenuOverlay();
                if (menuOverlay != null && o3bVar.c.a[0] != null && o3bVar.getTitlesAlpha() > 0.0f) {
                    if (!menuOverlay.g(o3bVar) || !menuOverlay.L) {
                        menuOverlay.h(o3bVar, null, popupLayout);
                        break;
                    } else {
                        menuOverlay.a(true);
                        break;
                    }
                }
                break;
            case 6:
                boolean z7 = ChatAttachAlertPhotoLayout.T1;
                s42 s42Var = chatAttachAlertPhotoLayout.d;
                if (te.b(s42Var.n1.getParentActivity(), "android.permission.CAMERA") == 0) {
                    chatAttachAlertPhotoLayout.H0();
                    break;
                } else {
                    try {
                        s42Var.n1.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
            default:
                boolean z8 = ChatAttachAlertPhotoLayout.T1;
                try {
                    int i = Build.VERSION.SDK_INT;
                    s42 s42Var2 = chatAttachAlertPhotoLayout.d;
                    if (i >= 33) {
                        s42Var2.n1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                    } else {
                        s42Var2.n1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    }
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
