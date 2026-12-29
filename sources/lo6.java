// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po6 b;

    public /* synthetic */ lo6(po6 po6Var, byte b) {
        this.a = b;
        this.b = po6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                po6Var.y0.finishFragment();
                break;
            case 1:
                po6Var.y0.finishFragment();
                break;
            case 2:
                po6Var.y0.finishFragment();
                break;
            default:
                po6Var.y0.finishFragment();
                break;
        }
    }
}
