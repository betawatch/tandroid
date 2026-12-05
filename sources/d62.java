// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d62 implements lv2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ d62(byte b) {
        this.a = b;
    }

    @Override // lv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof le8) {
                    le8 le8Var = (le8) view;
                    le8Var.d(le8Var.getPhotoEntry() != null && le8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    le8Var.setHighQuality(le8Var.getPhotoEntry() != null && le8Var.getPhotoEntry().c());
                    le8Var.g(le8Var.getPhotoEntry() != null ? le8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.L1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof f3a) {
                    ((f3a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof f3a) {
                    ((f3a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
