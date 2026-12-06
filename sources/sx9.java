// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx9 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy9 b;

    public /* synthetic */ sx9(hy9 hy9Var, byte b) {
        this.a = b;
        this.b = hy9Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        hy9 hy9Var = this.b;
        switch (b) {
            case 0:
                hy9Var.K0 = null;
                break;
            default:
                hy9Var.dismiss();
                break;
        }
    }
}
