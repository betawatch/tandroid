// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j62 implements fw2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ j62(byte b) {
        this.a = b;
    }

    @Override // fw2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.W1;
                if (view instanceof ug8) {
                    ug8 ug8Var = (ug8) view;
                    ug8Var.f(ug8Var.getPhotoEntry() != null && ug8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    ug8Var.setHighQuality(ug8Var.getPhotoEntry() != null && ug8Var.getPhotoEntry().c());
                    ug8Var.i(ug8Var.getPhotoEntry() != null ? ug8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.Y1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof l5a) {
                    ((l5a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof l5a) {
                    ((l5a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
