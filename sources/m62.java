// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m62 implements ak, oe9, ncd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ m62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // ncd
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        i72 i72Var = chatAttachAlertPhotoLayout.e0;
        if (i72Var != null) {
            chatAttachAlertPhotoLayout.N0 = f;
            i72Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.M0(true);
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (!b32Var.c2) {
            if (i == 0 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                v22 v22Var = b32Var.d3;
                if (v22Var != null) {
                    v22Var.D0(0, false, true, 0, 0, 0L, b32Var.w0(), false, 0L);
                }
                return true;
            }
            if (view instanceof of8) {
                dg9 dg9Var = chatAttachAlertPhotoLayout.U;
                boolean z2 = !((of8) view).b();
                chatAttachAlertPhotoLayout.W = z2;
                dg9Var.d(i, view, z2);
            }
        }
        return false;
    }

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                b32Var.C();
                b32Var.d3.D0(7, false, z, i, 0, 0L, b32Var.w0(), false, 0L);
                break;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                b32Var2.C();
                b32Var2.d3.D0(4, true, z, i, 0, 0L, b32Var2.w0(), false, 0L);
                break;
        }
    }
}
