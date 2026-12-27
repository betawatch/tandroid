// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b82 implements gy2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ b82(byte b) {
        this.a = b;
    }

    @Override // gy2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof uo8) {
                    uo8 uo8Var = (uo8) view;
                    uo8Var.g(uo8Var.getPhotoEntry() != null && uo8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    uo8Var.setHighQuality(uo8Var.getPhotoEntry() != null && uo8Var.getPhotoEntry().c());
                    uo8Var.j(uo8Var.getPhotoEntry() != null ? uo8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.V1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof lea) {
                    ((lea) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof lea) {
                    ((lea) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
