// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c56 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ava c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c56(ava avaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = avaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        ava avaVar = this.c;
        switch (b) {
            case 0:
                t56 t56Var = (t56) avaVar;
                if (t56Var.F1 == ((i56) obj)) {
                    t56Var.F1 = null;
                }
                t56Var.k0(false);
                t56Var.y0(i);
                break;
            default:
                y58 y58Var = (y58) avaVar;
                y58Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    y58Var.s0(false);
                }
                y58Var.L0(i);
                break;
        }
    }
}
