// default package

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class k72 implements py4 {
    public final WeakReference a;

    public k72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override // py4
    public final void a(my4 my4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            qy4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.W1;
        if (chatAttachAlertPhotoLayout.S != null) {
            if (my4Var == chatAttachAlertPhotoLayout.u1 && chatAttachAlertPhotoLayout.v1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.v1 = my4Var;
            bm.r(chatAttachAlertPhotoLayout.w1);
            chatAttachAlertPhotoLayout.i0();
        }
    }
}
