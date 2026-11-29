// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u52 implements uu2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ u52(byte b) {
        this.a = b;
    }

    @Override // uu2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.x1;
                if (view instanceof ma8) {
                    ma8 ma8Var = (ma8) view;
                    ma8Var.c(ma8Var.getPhotoEntry() != null && ma8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    ma8Var.setHighQuality(ma8Var.getPhotoEntry() != null && ma8Var.getPhotoEntry().c());
                    ma8Var.f(ma8Var.getPhotoEntry() != null ? ma8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.z1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof hz9) {
                    ((hz9) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof hz9) {
                    ((hz9) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
