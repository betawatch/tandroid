// default package

import android.os.Build;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ l62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.N.setVisibility(8);
                break;
            case 1:
                boolean z2 = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.T0(false);
                chatAttachAlertPhotoLayout.z0 = null;
                break;
            case 2:
                boolean z3 = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.T0(false);
                chatAttachAlertPhotoLayout.z0 = null;
                break;
            case 3:
                boolean z4 = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.S.f();
                break;
            case 4:
                boolean z5 = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.i0();
                break;
            case 5:
                boolean z6 = ChatAttachAlertPhotoLayout.W1;
                yua yuaVar = chatAttachAlertPhotoLayout.d.h2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = chatAttachAlertPhotoLayout.N.getPopupLayout();
                hva menuOverlay = yuaVar.getMenuOverlay();
                if (menuOverlay != null && yuaVar.c.a[0] != null && yuaVar.getTitlesAlpha() > 0.0f) {
                    if (!menuOverlay.e(yuaVar) || !menuOverlay.I) {
                        menuOverlay.f(yuaVar, null, popupLayout);
                        break;
                    } else {
                        menuOverlay.a(true);
                        break;
                    }
                }
                break;
            case 6:
                boolean z7 = ChatAttachAlertPhotoLayout.W1;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                if (td.b(b32Var.k1.getParentActivity(), "android.permission.CAMERA") == 0) {
                    chatAttachAlertPhotoLayout.I0();
                    break;
                } else {
                    try {
                        b32Var.k1.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
            default:
                boolean z8 = ChatAttachAlertPhotoLayout.W1;
                try {
                    int i = Build.VERSION.SDK_INT;
                    b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                    if (i >= 33) {
                        b32Var2.k1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                    } else {
                        b32Var2.k1.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                    }
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
