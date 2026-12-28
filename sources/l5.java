// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l5 implements ye9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ l5(byte b) {
        this.a = b;
    }

    @Override // ye9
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
                if (view instanceof lg8) {
                    lg8 lg8Var = (lg8) view;
                    lg8Var.y.h(lg8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
