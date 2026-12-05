// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m26 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ cua c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m26(cua cuaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = cuaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        cua cuaVar = this.c;
        switch (b) {
            case 0:
                d36 d36Var = (d36) cuaVar;
                if (d36Var.U1 == ((r26) obj)) {
                    d36Var.U1 = null;
                }
                d36Var.s0(false);
                d36Var.G0(i);
                break;
            default:
                j38 j38Var = (j38) cuaVar;
                j38Var.i2 = null;
                if (((boolean[]) obj)[0]) {
                    j38Var.A0(false);
                }
                j38Var.S0(i);
                break;
        }
    }
}
