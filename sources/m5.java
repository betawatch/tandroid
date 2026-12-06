// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m5 implements qd9 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m5(byte b) {
        this.a = b;
    }

    @Override // qd9
    public final void d(int i, View view) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (view instanceof m30) {
                    ((m30) view).a();
                    break;
                }
                break;
            default:
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (view instanceof se8) {
                    se8 se8Var = (se8) view;
                    se8Var.y.c(se8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
