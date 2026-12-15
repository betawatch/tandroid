// default package

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class k72 implements my4 {
    public final WeakReference a;

    public k72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override // my4
    public final void a(jy4 jy4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            ny4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.W1;
        if (chatAttachAlertPhotoLayout.S != null) {
            if (jy4Var == chatAttachAlertPhotoLayout.u1 && chatAttachAlertPhotoLayout.v1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.v1 = jy4Var;
            bm.r(chatAttachAlertPhotoLayout.w1);
            chatAttachAlertPhotoLayout.i0();
        }
    }
}
