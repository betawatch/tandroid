// default package

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class k72 implements oy4 {
    public final WeakReference a;

    public k72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override // oy4
    public final void a(ly4 ly4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            py4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.W1;
        if (chatAttachAlertPhotoLayout.S != null) {
            if (ly4Var == chatAttachAlertPhotoLayout.u1 && chatAttachAlertPhotoLayout.v1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.v1 = ly4Var;
            bm.r(chatAttachAlertPhotoLayout.w1);
            chatAttachAlertPhotoLayout.i0();
        }
    }
}
