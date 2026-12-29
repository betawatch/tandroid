// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class l5 implements qg9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ l5(byte b) {
        this.a = b;
    }

    @Override // qg9
    public final void f(int i, View view) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (view instanceof k40) {
                    ((k40) view).a();
                    break;
                }
                break;
            default:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof ei8) {
                    ei8 ei8Var = (ei8) view;
                    ei8Var.y.h(ei8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
