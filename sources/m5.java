// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5 implements hd9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m5(byte b) {
        this.a = b;
    }

    @Override // hd9
    public final void c(int i, View view) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (view instanceof h30) {
                    ((h30) view).a();
                    break;
                }
                break;
            default:
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof le8) {
                    le8 le8Var = (le8) view;
                    le8Var.y.d(le8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
