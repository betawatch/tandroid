// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                if (view instanceof dd8) {
                    dd8 dd8Var = (dd8) view;
                    dd8Var.d(dd8Var.getPhotoEntry() != null && dd8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    dd8Var.setHighQuality(dd8Var.getPhotoEntry() != null && dd8Var.getPhotoEntry().c());
                    dd8Var.g(dd8Var.getPhotoEntry() != null ? dd8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.L1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof z1a) {
                    ((z1a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof z1a) {
                    ((z1a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
