// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5 implements ph9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m5(byte b) {
        this.a = b;
    }

    @Override // ph9
    public final void e(int i, View view) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (view instanceof q30) {
                    ((q30) view).a();
                    break;
                }
                break;
            default:
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                if (view instanceof li8) {
                    li8 li8Var = (li8) view;
                    li8Var.y.c(li8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
