// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d72 implements rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d72(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rg9
    public final void b(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((l45) this.b).i++;
                break;
        }
    }

    @Override // rg9
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof tg8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.S.L((tg8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.W0(view, chatAttachAlertPhotoLayout.s0());
                break;
            default:
                ((l45) obj).i++;
                break;
        }
    }

    private final void a(View view) {
    }
}
