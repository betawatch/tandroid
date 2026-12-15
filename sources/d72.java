// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class d72 implements sg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d72(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sg9
    public final void b(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((m45) this.b).i++;
                break;
        }
    }

    @Override // sg9
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof ug8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.S.L((ug8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.W1;
                chatAttachAlertPhotoLayout.W0(view, chatAttachAlertPhotoLayout.s0());
                break;
            default:
                ((m45) obj).i++;
                break;
        }
    }

    private final void a(View view) {
    }
}
