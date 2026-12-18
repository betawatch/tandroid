// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g82 implements pn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g82(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pn9
    public final void b(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((b95) this.b).i++;
                break;
        }
    }

    @Override // pn9
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof mn8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.V.L((mn8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.V0(view, chatAttachAlertPhotoLayout.r0());
                break;
            default:
                ((b95) obj).i++;
                break;
        }
    }

    private final void a(View view) {
    }
}
