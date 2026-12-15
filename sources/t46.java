// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t46 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ owa c;
    public final /* synthetic */ Object d;

    public /* synthetic */ t46(owa owaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = owaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        owa owaVar = this.c;
        switch (b) {
            case 0:
                k56 k56Var = (k56) owaVar;
                if (k56Var.B1 == ((y46) obj)) {
                    k56Var.B1 = null;
                }
                k56Var.k0(false);
                k56Var.y0(i);
                break;
            default:
                s58 s58Var = (s58) owaVar;
                s58Var.P1 = null;
                if (((boolean[]) obj)[0]) {
                    s58Var.s0(false);
                }
                s58Var.L0(i);
                break;
        }
    }
}
