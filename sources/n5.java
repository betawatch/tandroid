// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n5 implements fb9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ n5(byte b) {
        this.a = b;
    }

    @Override // fb9
    public final void f(int i, View view) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (view instanceof f40) {
                    ((f40) view).a();
                    break;
                }
                break;
            default:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof id8) {
                    id8 id8Var = (id8) view;
                    id8Var.y.C(id8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
