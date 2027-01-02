// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g52 implements m89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g52(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // m89
    public final void a(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((n15) this.b).i++;
                break;
        }
    }

    @Override // m89
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof qa8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.V.L((qa8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.V0(view, chatAttachAlertPhotoLayout.s0());
                break;
            default:
                ((n15) obj).i++;
                break;
        }
    }

    private final void b(View view) {
    }
}
