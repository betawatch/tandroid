// default package

import android.content.DialogInterface;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class o51 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ o51(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                t51.f = null;
                if (view != null) {
                    view.requestFocus();
                    break;
                }
                break;
            case 1:
                ia4.i = null;
                view.requestFocus();
                break;
            case 2:
                y59.f = null;
                if (view != null) {
                    view.requestFocus();
                    break;
                }
                break;
            default:
                n0a.L = null;
                view.requestFocus();
                break;
        }
    }
}
