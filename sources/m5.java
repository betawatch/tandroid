// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5 implements fa9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m5(byte b) {
        this.a = b;
    }

    @Override // fa9
    public final void d(int i, View view) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (view instanceof j20) {
                    ((j20) view).a();
                    break;
                }
                break;
            default:
                boolean z = ChatAttachAlertPhotoLayout.x1;
                if (view instanceof ib8) {
                    ib8 ib8Var = (ib8) view;
                    ib8Var.y.c(ib8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
