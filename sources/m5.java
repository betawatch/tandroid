// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5 implements sf9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m5(byte b) {
        this.a = b;
    }

    @Override // sf9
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
                if (view instanceof ug8) {
                    ug8 ug8Var = (ug8) view;
                    ug8Var.y.d(ug8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
