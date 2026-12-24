// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i82 implements oy2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ i82(byte b) {
        this.a = b;
    }

    @Override // oy2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof yo8) {
                    yo8 yo8Var = (yo8) view;
                    yo8Var.g(yo8Var.getPhotoEntry() != null && yo8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    yo8Var.setHighQuality(yo8Var.getPhotoEntry() != null && yo8Var.getPhotoEntry().c());
                    yo8Var.j(yo8Var.getPhotoEntry() != null ? yo8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.V1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof tea) {
                    ((tea) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof tea) {
                    ((tea) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
