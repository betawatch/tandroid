// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class te7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ te7(mg7 mg7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = mg7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        mg7 mg7Var = this.b;
        switch (b) {
            case 0:
                mg7Var.b(tL_error);
                break;
            default:
                mg7Var.b(tL_error);
                break;
        }
    }
}
