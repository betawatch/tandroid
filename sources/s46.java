// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s46 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ nwa c;
    public final /* synthetic */ Object d;

    public /* synthetic */ s46(nwa nwaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = nwaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        nwa nwaVar = this.c;
        switch (b) {
            case 0:
                j56 j56Var = (j56) nwaVar;
                if (j56Var.B1 == ((x46) obj)) {
                    j56Var.B1 = null;
                }
                j56Var.k0(false);
                j56Var.y0(i);
                break;
            default:
                r58 r58Var = (r58) nwaVar;
                r58Var.P1 = null;
                if (((boolean[]) obj)[0]) {
                    r58Var.s0(false);
                }
                r58Var.L0(i);
                break;
        }
    }
}
