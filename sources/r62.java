// default package

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class r62 implements mw4 {
    public final WeakReference a;

    public r62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override // mw4
    public final void a(jw4 jw4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            nw4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.J1;
        if (chatAttachAlertPhotoLayout.S != null) {
            if (jw4Var == chatAttachAlertPhotoLayout.i1 && chatAttachAlertPhotoLayout.j1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.j1 = jw4Var;
            gl.r(chatAttachAlertPhotoLayout.k1);
            chatAttachAlertPhotoLayout.g0();
        }
    }
}
