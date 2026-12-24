// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g56 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ pya c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g56(pya pyaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = pyaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        pya pyaVar = this.c;
        switch (b) {
            case 0:
                y56 y56Var = (y56) pyaVar;
                if (y56Var.C1 == ((m56) obj)) {
                    y56Var.C1 = null;
                }
                y56Var.l0(false);
                y56Var.z0(i);
                break;
            default:
                l78 l78Var = (l78) pyaVar;
                l78Var.R1 = null;
                if (((boolean[]) obj)[0]) {
                    l78Var.s0(false);
                }
                l78Var.L0(i);
                break;
        }
    }
}
