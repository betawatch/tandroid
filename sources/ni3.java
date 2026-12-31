// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl3 b;

    public /* synthetic */ ni3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                jl3Var.f4();
                break;
            case 1:
                if (jl3Var.b4 != null) {
                    jl3Var.getMessagesController().A4(0L, jl3Var.b4);
                    jl3Var.b4 = null;
                    jl3Var.p5();
                    break;
                }
                break;
            case 2:
                jl3Var.H3(true);
                break;
            default:
                jl3Var.H3(true);
                break;
        }
    }
}
