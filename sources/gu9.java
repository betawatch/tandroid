// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu9 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu9 b;

    public /* synthetic */ gu9(vu9 vu9Var, byte b) {
        this.a = b;
        this.b = vu9Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        vu9 vu9Var = this.b;
        switch (b) {
            case 0:
                vu9Var.K0 = null;
                break;
            default:
                vu9Var.dismiss();
                break;
        }
    }
}
