// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d82 implements bl, fn9, k9f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ d82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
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
                s42 s42Var = chatAttachAlertPhotoLayout.d;
                s42Var.B();
                s42Var.g3.I0(7, false, z, i, 0, 0L, s42Var.w0(), false, 0L);
                break;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                s42 s42Var2 = chatAttachAlertPhotoLayout.d;
                s42Var2.B();
                s42Var2.g3.I0(4, true, z, i, 0, 0L, s42Var2.w0(), false, 0L);
                break;
        }
    }

    @Override // k9f
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        a92 a92Var = chatAttachAlertPhotoLayout.h0;
        if (a92Var != null) {
            chatAttachAlertPhotoLayout.Q0 = f;
            a92Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.S0(true);
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        if (!s42Var.f2) {
            if (i == 0 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                m42 m42Var = s42Var.g3;
                if (m42Var != null) {
                    m42Var.I0(0, false, true, 0, 0, 0L, s42Var.w0(), false, 0L);
                }
                return true;
            }
            if (view instanceof un8) {
                uo9 uo9Var = chatAttachAlertPhotoLayout.a0;
                boolean z2 = !((un8) view).d();
                chatAttachAlertPhotoLayout.c0 = z2;
                uo9Var.d(i, view, z2);
            }
        }
        return false;
    }
}
