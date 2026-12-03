// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b26 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ psa c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b26(psa psaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = psaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        psa psaVar = this.c;
        switch (b) {
            case 0:
                s26 s26Var = (s26) psaVar;
                if (s26Var.U1 == ((g26) obj)) {
                    s26Var.U1 = null;
                }
                s26Var.s0(false);
                s26Var.G0(i);
                break;
            default:
                b28 b28Var = (b28) psaVar;
                b28Var.i2 = null;
                if (((boolean[]) obj)[0]) {
                    b28Var.A0(false);
                }
                b28Var.S0(i);
                break;
        }
    }
}
