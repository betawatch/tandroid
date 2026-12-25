// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class g82 implements my2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ g82(byte b) {
        this.a = b;
    }

    @Override // my2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof yn8) {
                    yn8 yn8Var = (yn8) view;
                    yn8Var.g(yn8Var.getPhotoEntry() != null && yn8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    yn8Var.setHighQuality(yn8Var.getPhotoEntry() != null && yn8Var.getPhotoEntry().c());
                    yn8Var.j(yn8Var.getPhotoEntry() != null ? yn8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.V1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof tda) {
                    ((tda) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof tda) {
                    ((tda) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
