// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d62 implements lv2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ d62(byte b) {
        this.a = b;
    }

    @Override // lv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof cd8) {
                    cd8 cd8Var = (cd8) view;
                    cd8Var.d(cd8Var.getPhotoEntry() != null && cd8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    cd8Var.setHighQuality(cd8Var.getPhotoEntry() != null && cd8Var.getPhotoEntry().c());
                    cd8Var.g(cd8Var.getPhotoEntry() != null ? cd8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.L1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof y1a) {
                    ((y1a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof y1a) {
                    ((y1a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
