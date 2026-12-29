// default package

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class e72 implements rz4 {
    public final WeakReference a;

    public e72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override // rz4
    public final void a(oz4 oz4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            sz4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.T1;
        if (chatAttachAlertPhotoLayout.V != null) {
            if (oz4Var == chatAttachAlertPhotoLayout.r1 && chatAttachAlertPhotoLayout.s1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.s1 = oz4Var;
            nm.r(chatAttachAlertPhotoLayout.t1);
            chatAttachAlertPhotoLayout.i0();
        }
    }
}
