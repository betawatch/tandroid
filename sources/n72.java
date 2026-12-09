// default package

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class n72 implements ay4 {
    public final WeakReference a;

    public n72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override // ay4
    public final void a(xx4 xx4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            by4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.J1;
        if (chatAttachAlertPhotoLayout.S != null) {
            if (xx4Var == chatAttachAlertPhotoLayout.i1 && chatAttachAlertPhotoLayout.j1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.j1 = xx4Var;
            bm.r(chatAttachAlertPhotoLayout.k1);
            chatAttachAlertPhotoLayout.g0();
        }
    }
}
