// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c62 implements pv2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ c62(byte b) {
        this.a = b;
    }

    @Override // pv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof ei8) {
                    ei8 ei8Var = (ei8) view;
                    ei8Var.g(ei8Var.getPhotoEntry() != null && ei8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    ei8Var.setHighQuality(ei8Var.getPhotoEntry() != null && ei8Var.getPhotoEntry().c());
                    ei8Var.j(ei8Var.getPhotoEntry() != null ? ei8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.V1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof l6a) {
                    ((l6a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof l6a) {
                    ((l6a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
