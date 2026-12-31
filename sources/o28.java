// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class o28 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g38 b;

    public /* synthetic */ o28(g38 g38Var, byte b) {
        this.a = b;
        this.b = g38Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        g38 g38Var = this.b;
        switch (b) {
            case 0:
                g38Var.s0(false);
                break;
            default:
                g38Var.s0(false);
                break;
        }
    }
}
