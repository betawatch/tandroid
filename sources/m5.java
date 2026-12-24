// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5 implements io9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m5(byte b) {
        this.a = b;
    }

    @Override // io9
    public final void d(int i, View view) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (view instanceof b50) {
                    ((b50) view).a();
                    break;
                }
                break;
            default:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof yo8) {
                    yo8 yo8Var = (yo8) view;
                    yo8Var.y.c(yo8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
