// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e82 implements bl, eo9, zaf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ e82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                t42 t42Var = chatAttachAlertPhotoLayout.d;
                t42Var.B();
                t42Var.g3.J0(7, false, z, i, 0, 0L, t42Var.w0(), false, 0L);
                break;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                t42 t42Var2 = chatAttachAlertPhotoLayout.d;
                t42Var2.B();
                t42Var2.g3.J0(4, true, z, i, 0, 0L, t42Var2.w0(), false, 0L);
                break;
        }
    }

    @Override // zaf
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b92 b92Var = chatAttachAlertPhotoLayout.h0;
        if (b92Var != null) {
            chatAttachAlertPhotoLayout.Q0 = f;
            b92Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.S0(true);
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        if (!t42Var.f2) {
            if (i == 0 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                n42 n42Var = t42Var.g3;
                if (n42Var != null) {
                    n42Var.J0(0, false, true, 0, 0, 0L, t42Var.w0(), false, 0L);
                }
                return true;
            }
            if (view instanceof uo8) {
                tp9 tp9Var = chatAttachAlertPhotoLayout.a0;
                boolean z2 = !((uo8) view).d();
                chatAttachAlertPhotoLayout.c0 = z2;
                tp9Var.d(i, view, z2);
            }
        }
        return false;
    }
}
