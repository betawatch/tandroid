// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n5 implements o79 {
    public final /* synthetic */ byte a;

    public /* synthetic */ n5(byte b) {
        this.a = b;
    }

    @Override // o79
    public final void f(int i, View view) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                if (view instanceof e40) {
                    ((e40) view).a();
                    break;
                }
                break;
            default:
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof qa8) {
                    qa8 qa8Var = (qa8) view;
                    qa8Var.y.d(qa8Var);
                    break;
                }
                break;
        }
    }

    private final void a(int i, View view) {
    }
}
