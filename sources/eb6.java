// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class eb6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ k5b c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eb6(k5b k5bVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = k5bVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        k5b k5bVar = this.c;
        switch (b) {
            case 0:
                wb6 wb6Var = (wb6) k5bVar;
                if (wb6Var.F1 == ((kb6) obj)) {
                    wb6Var.F1 = null;
                }
                wb6Var.l0(false);
                wb6Var.z0(i);
                break;
            default:
                xc8 xc8Var = (xc8) k5bVar;
                xc8Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    xc8Var.s0(false);
                }
                xc8Var.L0(i);
                break;
        }
    }
}
