// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l72 implements lx2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ l72(byte b) {
        this.a = b;
    }

    @Override // lx2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof mn8) {
                    mn8 mn8Var = (mn8) view;
                    mn8Var.g(mn8Var.getPhotoEntry() != null && mn8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    mn8Var.setHighQuality(mn8Var.getPhotoEntry() != null && mn8Var.getPhotoEntry().c());
                    mn8Var.j(mn8Var.getPhotoEntry() != null ? mn8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.V1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof eda) {
                    ((eda) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof eda) {
                    ((eda) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
