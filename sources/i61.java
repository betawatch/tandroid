// default package

import android.content.DialogInterface;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i61 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ i61(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                n61.e = null;
                if (view != null) {
                    view.requestFocus();
                    break;
                }
                break;
            case 1:
                bf4.i = null;
                view.requestFocus();
                break;
            case 2:
                xg9.f = null;
                if (view != null) {
                    view.requestFocus();
                    break;
                }
                break;
            default:
                fda.L = null;
                view.requestFocus();
                break;
        }
    }
}
