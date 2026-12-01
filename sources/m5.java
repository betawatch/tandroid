// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5 implements ib9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m5(byte b) {
        this.a = b;
    }

    @Override // ib9
    public final void c(int i, View view) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (view instanceof t20) {
                    ((t20) view).a();
                    break;
                }
                break;
            default:
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof nc8) {
                    nc8 nc8Var = (nc8) view;
                    nc8Var.y.d(nc8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
