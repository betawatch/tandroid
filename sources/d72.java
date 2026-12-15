// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d72 implements ug9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d72(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ug9
    public final void b(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((o45) this.b).i++;
                break;
        }
    }

    @Override // ug9
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof wg8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.S.L((wg8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.W0(view, chatAttachAlertPhotoLayout.s0());
                break;
            default:
                ((o45) obj).i++;
                break;
        }
    }

    private final void a(View view) {
    }
}
