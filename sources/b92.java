// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b92 implements io9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b92(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // io9
    public final void b(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((ia5) this.b).i++;
                break;
        }
    }

    @Override // io9
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof yn8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.V.L((yn8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.V0(view, chatAttachAlertPhotoLayout.r0());
                break;
            default:
                ((ia5) obj).i++;
                break;
        }
    }

    private final void a(View view) {
    }
}
