// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class c26 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ qsa c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c26(qsa qsaVar, Object obj, int i, byte b) {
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
                t26 t26Var = (t26) qsaVar;
                if (t26Var.U1 == ((h26) obj)) {
                    t26Var.U1 = null;
                }
                t26Var.s0(false);
                t26Var.G0(i);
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
