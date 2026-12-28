// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b62 implements ov2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ b62(byte b) {
        this.a = b;
    }

    @Override // ov2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof lg8) {
                    lg8 lg8Var = (lg8) view;
                    lg8Var.g(lg8Var.getPhotoEntry() != null && lg8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    lg8Var.setHighQuality(lg8Var.getPhotoEntry() != null && lg8Var.getPhotoEntry().c());
                    lg8Var.j(lg8Var.getPhotoEntry() != null ? lg8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.V1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof q4a) {
                    ((q4a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof q4a) {
                    ((q4a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
