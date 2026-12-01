// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t52 implements gj, kb9, j9d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ t52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // j9d
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        p62 p62Var = chatAttachAlertPhotoLayout.e0;
        if (p62Var != null) {
            chatAttachAlertPhotoLayout.N0 = f;
            p62Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.M0(true);
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        j22 j22Var = chatAttachAlertPhotoLayout.d;
        if (!j22Var.c2) {
            if (i == 0 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                d22 d22Var = j22Var.d3;
                if (d22Var != null) {
                    d22Var.z0(0, false, true, 0, 0, 0L, j22Var.w0(), false, 0L);
                }
                return true;
            }
            if (view instanceof nc8) {
                dd9 dd9Var = chatAttachAlertPhotoLayout.U;
                boolean z2 = !((nc8) view).b();
                chatAttachAlertPhotoLayout.W = z2;
                dd9Var.d(i, view, z2);
            }
        }
        return false;
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                j22 j22Var = chatAttachAlertPhotoLayout.d;
                j22Var.C();
                j22Var.d3.z0(7, false, z, i, 0, 0L, j22Var.w0(), false, 0L);
                break;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                j22 j22Var2 = chatAttachAlertPhotoLayout.d;
                j22Var2.C();
                j22Var2.d3.z0(4, true, z, i, 0, 0L, j22Var2.w0(), false, 0L);
                break;
        }
    }
}
