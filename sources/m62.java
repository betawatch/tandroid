// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m62 implements vv2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m62(byte b) {
        this.a = b;
    }

    @Override // vv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof xf8) {
                    xf8 xf8Var = (xf8) view;
                    xf8Var.d(xf8Var.getPhotoEntry() != null && xf8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    xf8Var.setHighQuality(xf8Var.getPhotoEntry() != null && xf8Var.getPhotoEntry().c());
                    xf8Var.g(xf8Var.getPhotoEntry() != null ? xf8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.L1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof l4a) {
                    ((l4a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof l4a) {
                    ((l4a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
