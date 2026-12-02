// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q52 implements su2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ q52(byte b) {
        this.a = b;
    }

    @Override // su2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof nc8) {
                    nc8 nc8Var = (nc8) view;
                    nc8Var.d(nc8Var.getPhotoEntry() != null && nc8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    nc8Var.setHighQuality(nc8Var.getPhotoEntry() != null && nc8Var.getPhotoEntry().c());
                    nc8Var.g(nc8Var.getPhotoEntry() != null ? nc8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.L1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof j1a) {
                    ((j1a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof j1a) {
                    ((j1a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
