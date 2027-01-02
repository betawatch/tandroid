// default package

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m52 implements hv4 {
    public final WeakReference a;

    public m52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override // hv4
    public final void a(ev4 ev4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            iv4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.T1;
        if (chatAttachAlertPhotoLayout.V != null) {
            if (ev4Var == chatAttachAlertPhotoLayout.r1 && chatAttachAlertPhotoLayout.s1 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.s1 = ev4Var;
            pm.r(chatAttachAlertPhotoLayout.t1);
            chatAttachAlertPhotoLayout.i0();
        }
    }
}
