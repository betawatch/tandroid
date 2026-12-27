// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5 implements dn9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m5(byte b) {
        this.a = b;
    }

    @Override // dn9
    public final void e(int i, View view) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (view instanceof z40) {
                    ((z40) view).a();
                    break;
                }
                break;
            default:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof un8) {
                    un8 un8Var = (un8) view;
                    un8Var.y.c(un8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
