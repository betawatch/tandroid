// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d92 implements ip9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d92(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ip9
    public final void b(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((ka5) this.b).i++;
                break;
        }
    }

    @Override // ip9
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof yo8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.V.L((yo8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.V0(view, chatAttachAlertPhotoLayout.r0());
                break;
            default:
                ((ka5) obj).i++;
                break;
        }
    }

    private final void a(View view) {
    }
}
