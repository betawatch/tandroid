// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l42 implements dt2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ l42(byte b) {
        this.a = b;
    }

    @Override // dt2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof qa8) {
                    qa8 qa8Var = (qa8) view;
                    qa8Var.g(qa8Var.getPhotoEntry() != null && qa8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    qa8Var.setHighQuality(qa8Var.getPhotoEntry() != null && qa8Var.getPhotoEntry().c());
                    qa8Var.j(qa8Var.getPhotoEntry() != null ? qa8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.V1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof cw9) {
                    ((cw9) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof cw9) {
                    ((cw9) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
