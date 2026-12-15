// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m62 implements bk, wf9, ted {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatAttachAlertPhotoLayout b;

    public /* synthetic */ m62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, byte b) {
        this.a = b;
        this.b = chatAttachAlertPhotoLayout;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        switch (b) {
            case 0:
                boolean z2 = ChatAttachAlertPhotoLayout.W1;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                b32Var.C();
                b32Var.d3.C1(7, false, z, i, 0, 0L, b32Var.w0(), false, 0L);
                break;
            default:
                boolean z3 = ChatAttachAlertPhotoLayout.W1;
                b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                b32Var2.C();
                b32Var2.d3.C1(4, true, z, i, 0, 0L, b32Var2.w0(), false, 0L);
                break;
        }
    }

    @Override // ted
    public final void b(float f) {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        i72 i72Var = chatAttachAlertPhotoLayout.e0;
        if (i72Var != null) {
            chatAttachAlertPhotoLayout.N0 = f;
            i72Var.setZoom(f);
        }
        chatAttachAlertPhotoLayout.T0(true);
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        boolean z = ChatAttachAlertPhotoLayout.W1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
        b32 b32Var = chatAttachAlertPhotoLayout.d;
        if (!b32Var.c2) {
            if (i == 0 && chatAttachAlertPhotoLayout.r1 == chatAttachAlertPhotoLayout.s1) {
                v22 v22Var = b32Var.d3;
                if (v22Var != null) {
                    v22Var.C1(0, false, true, 0, 0, 0L, b32Var.w0(), false, 0L);
                }
                return true;
            }
            if (view instanceof wg8) {
                lh9 lh9Var = chatAttachAlertPhotoLayout.U;
                boolean z2 = !((wg8) view).c();
                chatAttachAlertPhotoLayout.W = z2;
                lh9Var.d(i, view, z2);
            }
        }
        return false;
    }
}
