// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t52 implements ec9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t52(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ec9
    public final void b(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((j35) this.b).i++;
                break;
        }
    }

    @Override // ec9
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof id8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.V.L((id8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.V0(view, chatAttachAlertPhotoLayout.r0());
                break;
            default:
                ((j35) obj).i++;
                break;
        }
    }

    private final void a(View view) {
    }
}
