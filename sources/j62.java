// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                if (view instanceof tg8) {
                    tg8 tg8Var = (tg8) view;
                    tg8Var.f(tg8Var.getPhotoEntry() != null && tg8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    tg8Var.setHighQuality(tg8Var.getPhotoEntry() != null && tg8Var.getPhotoEntry().c());
                    tg8Var.i(tg8Var.getPhotoEntry() != null ? tg8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.Y1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof k5a) {
                    ((k5a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof k5a) {
                    ((k5a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
