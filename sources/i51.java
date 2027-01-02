// default package

import android.content.DialogInterface;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i51 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ i51(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                n51.f = null;
                if (view != null) {
                    view.requestFocus();
                    break;
                }
                break;
            case 1:
                q84.i = null;
                view.requestFocus();
                break;
            case 2:
                l29.f = null;
                if (view != null) {
                    view.requestFocus();
                    break;
                }
                break;
            default:
                dw9.L = null;
                view.requestFocus();
                break;
        }
    }
}
