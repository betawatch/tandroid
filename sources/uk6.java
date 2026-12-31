// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uk6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk6 b;

    public /* synthetic */ uk6(yk6 yk6Var, byte b) {
        this.a = b;
        this.b = yk6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                yk6Var.y0.finishFragment();
                break;
            case 1:
                yk6Var.y0.finishFragment();
                break;
            case 2:
                yk6Var.y0.finishFragment();
                break;
            default:
                yk6Var.y0.finishFragment();
                break;
        }
    }
}
