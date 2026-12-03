// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d26 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ qsa c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d26(qsa qsaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = qsaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        qsa qsaVar = this.c;
        switch (b) {
            case 0:
                u26 u26Var = (u26) qsaVar;
                if (u26Var.U1 == ((i26) obj)) {
                    u26Var.U1 = null;
                }
                u26Var.s0(false);
                u26Var.G0(i);
                break;
            default:
                c28 c28Var = (c28) qsaVar;
                c28Var.i2 = null;
                if (((boolean[]) obj)[0]) {
                    c28Var.A0(false);
                }
                c28Var.S0(i);
                break;
        }
    }
}
