// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d62 implements dw2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ d62(byte b) {
        this.a = b;
    }

    @Override // dw2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                if (view instanceof li8) {
                    li8 li8Var = (li8) view;
                    li8Var.g(li8Var.getPhotoEntry() != null && li8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    li8Var.setHighQuality(li8Var.getPhotoEntry() != null && li8Var.getPhotoEntry().c());
                    li8Var.j(li8Var.getPhotoEntry() != null ? li8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.S1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof j7a) {
                    ((j7a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof j7a) {
                    ((j7a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
