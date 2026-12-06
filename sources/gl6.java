// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gl6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ll6 b;

    public /* synthetic */ gl6(ll6 ll6Var, byte b) {
        this.a = b;
        this.b = ll6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ll6 ll6Var = this.b;
        switch (b) {
            case 0:
                ll6Var.v0.finishFragment();
                break;
            default:
                ll6Var.v0.finishFragment();
                break;
        }
    }
}
