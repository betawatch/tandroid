// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5 implements uf9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m5(byte b) {
        this.a = b;
    }

    @Override // uf9
    public final void c(int i, View view) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (view instanceof q30) {
                    ((q30) view).a();
                    break;
                }
                break;
            default:
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (view instanceof wg8) {
                    wg8 wg8Var = (wg8) view;
                    wg8Var.y.d(wg8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
