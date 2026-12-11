// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j62 implements tv2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ j62(byte b) {
        this.a = b;
    }

    @Override // tv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof of8) {
                    of8 of8Var = (of8) view;
                    of8Var.d(of8Var.getPhotoEntry() != null && of8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    of8Var.setHighQuality(of8Var.getPhotoEntry() != null && of8Var.getPhotoEntry().c());
                    of8Var.g(of8Var.getPhotoEntry() != null ? of8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.L1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof c4a) {
                    ((c4a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof c4a) {
                    ((c4a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
