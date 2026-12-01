// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                if (view instanceof mc8) {
                    mc8 mc8Var = (mc8) view;
                    mc8Var.d(mc8Var.getPhotoEntry() != null && mc8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    mc8Var.setHighQuality(mc8Var.getPhotoEntry() != null && mc8Var.getPhotoEntry().c());
                    mc8Var.g(mc8Var.getPhotoEntry() != null ? mc8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.L1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof i1a) {
                    ((i1a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof i1a) {
                    ((i1a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
