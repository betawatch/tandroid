// default package

import android.os.Build;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class k62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ k62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.N.setVisibility(8);
                break;
            case 1:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.M0(false);
                chatAttachAlertPhotoLayout.z0 = null;
                break;
            case 2:
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.M0(false);
                chatAttachAlertPhotoLayout.z0 = null;
                break;
            case 3:
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.S.f();
                break;
            case 4:
                boolean z5 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.g0();
                break;
            case 5:
                boolean z6 = ChatAttachAlertPhotoLayout.J1;
                ata ataVar = chatAttachAlertPhotoLayout.d.h2;
                ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = chatAttachAlertPhotoLayout.N.getPopupLayout();
                jta menuOverlay = ataVar.getMenuOverlay();
                if (menuOverlay != null && ataVar.c.a[0] != null && ataVar.getTitlesAlpha() > 0.0f) {
                    if (!menuOverlay.e(ataVar) || !menuOverlay.I) {
                        menuOverlay.f(ataVar, null, popupLayout);
                        break;
                    } else {
                        menuOverlay.a(true);
                        break;
                    }
                }
                break;
            case 6:
                boolean z7 = ChatAttachAlertPhotoLayout.J1;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                if (js.b(b32Var.k1.getParentActivity(), "android.permission.CAMERA") == 0) {
                    chatAttachAlertPhotoLayout.B0();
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
                boolean z8 = ChatAttachAlertPhotoLayout.J1;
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
