// default package

import android.content.DialogInterface;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class a61 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ a61(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                f61.f = null;
                if (view != null) {
                    view.requestFocus();
                    break;
                }
                break;
            case 1:
                jc4.i = null;
                view.requestFocus();
                break;
            case 2:
                fb9.f = null;
                if (view != null) {
                    view.requestFocus();
                    break;
                }
                break;
            default:
                m6a.L = null;
                view.requestFocus();
                break;
        }
    }
}
