// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class o42 implements qk, q79, pcg {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ o42(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // pcg
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        k52 k52Var = chatAttachAlertPhotoLayout.h0;
        if (k52Var != null) {
            chatAttachAlertPhotoLayout.Q0 = f;
            k52Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.S0(true);
    }

    @Override // q79
    public final boolean f(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        if (!f12Var.f2) {
            if (i == 0 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                z02 z02Var = f12Var.g3;
                if (z02Var != null) {
                    z02Var.T1(0, false, true, 0, 0, 0L, f12Var.w0(), false, 0L);
                }
                return true;
            }
            if (view instanceof qa8) {
                d99 d99Var = chatAttachAlertPhotoLayout.a0;
                boolean z2 = !((qa8) view).d();
                chatAttachAlertPhotoLayout.c0 = z2;
                d99Var.d(i, view, z2);
            }
        }
        return false;
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                f12 f12Var = chatAttachAlertPhotoLayout.d;
                f12Var.B();
                f12Var.g3.T1(7, false, z, i, 0, 0L, f12Var.w0(), false, 0L);
                break;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                f12 f12Var2 = chatAttachAlertPhotoLayout.d;
                f12Var2.B();
                f12Var2.g3.T1(4, true, z, i, 0, 0L, f12Var2.w0(), false, 0L);
                break;
        }
    }
}
