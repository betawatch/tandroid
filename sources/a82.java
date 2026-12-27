// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a82 implements fy2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ a82(byte b) {
        this.a = b;
    }

    @Override // fy2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof un8) {
                    un8 un8Var = (un8) view;
                    un8Var.g(un8Var.getPhotoEntry() != null && un8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    un8Var.setHighQuality(un8Var.getPhotoEntry() != null && un8Var.getPhotoEntry().c());
                    un8Var.j(un8Var.getPhotoEntry() != null ? un8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.V1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof mda) {
                    ((mda) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof mda) {
                    ((mda) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
