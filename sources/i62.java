// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class i62 implements pv2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ i62(byte b) {
        this.a = b;
    }

    @Override // pv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof se8) {
                    se8 se8Var = (se8) view;
                    se8Var.d(se8Var.getPhotoEntry() != null && se8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    se8Var.setHighQuality(se8Var.getPhotoEntry() != null && se8Var.getPhotoEntry().c());
                    se8Var.g(se8Var.getPhotoEntry() != null ? se8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.L1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof q3a) {
                    ((q3a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof q3a) {
                    ((q3a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
