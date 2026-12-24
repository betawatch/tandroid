// default package

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class f72 implements vy4 {
    public final WeakReference a;

    public f72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override // vy4
    public final void a(sy4 sy4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            wy4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        if (chatAttachAlertPhotoLayout.S != null) {
            if (sy4Var == chatAttachAlertPhotoLayout.o1 && chatAttachAlertPhotoLayout.p1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.p1 = sy4Var;
            bm.r(chatAttachAlertPhotoLayout.q1);
            chatAttachAlertPhotoLayout.h0();
        }
    }
}
