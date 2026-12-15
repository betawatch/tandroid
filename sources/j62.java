// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                if (view instanceof qg8) {
                    qg8 qg8Var = (qg8) view;
                    qg8Var.f(qg8Var.getPhotoEntry() != null && qg8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    qg8Var.setHighQuality(qg8Var.getPhotoEntry() != null && qg8Var.getPhotoEntry().c());
                    qg8Var.i(qg8Var.getPhotoEntry() != null ? qg8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.Y1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof h5a) {
                    ((h5a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof h5a) {
                    ((h5a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
