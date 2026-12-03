// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5 implements ac9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m5(byte b) {
        this.a = b;
    }

    @Override // ac9
    public final void c(int i, View view) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (view instanceof g30) {
                    ((g30) view).a();
                    break;
                }
                break;
            default:
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof dd8) {
                    dd8 dd8Var = (dd8) view;
                    dd8Var.y.d(dd8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
