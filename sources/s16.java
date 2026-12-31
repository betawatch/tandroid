// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s16 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dqa c;
    public final /* synthetic */ Object d;

    public /* synthetic */ s16(dqa dqaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = dqaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        dqa dqaVar = this.c;
        switch (b) {
            case 0:
                j26 j26Var = (j26) dqaVar;
                if (j26Var.F1 == ((y16) obj)) {
                    j26Var.F1 = null;
                }
                j26Var.k0(false);
                j26Var.y0(i);
                break;
            default:
                g38 g38Var = (g38) dqaVar;
                g38Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    g38Var.s0(false);
                }
                g38Var.L0(i);
                break;
        }
    }
}
