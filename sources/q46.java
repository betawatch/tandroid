// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q46 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ kwa c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q46(kwa kwaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = kwaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        kwa kwaVar = this.c;
        switch (b) {
            case 0:
                h56 h56Var = (h56) kwaVar;
                if (h56Var.B1 == ((v46) obj)) {
                    h56Var.B1 = null;
                }
                h56Var.k0(false);
                h56Var.y0(i);
                break;
            default:
                o58 o58Var = (o58) kwaVar;
                o58Var.P1 = null;
                if (((boolean[]) obj)[0]) {
                    o58Var.s0(false);
                }
                o58Var.L0(i);
                break;
        }
    }
}
