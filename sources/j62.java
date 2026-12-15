// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                if (view instanceof wg8) {
                    wg8 wg8Var = (wg8) view;
                    wg8Var.f(wg8Var.getPhotoEntry() != null && wg8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    wg8Var.setHighQuality(wg8Var.getPhotoEntry() != null && wg8Var.getPhotoEntry().c());
                    wg8Var.i(wg8Var.getPhotoEntry() != null ? wg8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.Y1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof n5a) {
                    ((n5a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof n5a) {
                    ((n5a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
