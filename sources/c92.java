// default package

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c92 implements q35 {
    public final WeakReference a;

    public c92(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override // q35
    public final void a(n35 n35Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            r35.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.T1;
        if (chatAttachAlertPhotoLayout.V != null) {
            if (n35Var == chatAttachAlertPhotoLayout.r1 && chatAttachAlertPhotoLayout.s1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.s1 = n35Var;
            an.r(chatAttachAlertPhotoLayout.t1);
            chatAttachAlertPhotoLayout.i0();
        }
    }
}
