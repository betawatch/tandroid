// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ku implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ov7 d;

    public /* synthetic */ ku(mj7 mj7Var, long j, int i) {
        this.d = mj7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ov7 ov7Var = this.d;
        switch (b) {
            case 0:
                bm.f3(new he7((o) ov7Var, tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                mj7 mj7Var = (mj7) ov7Var;
                mj7Var.m5.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    mj7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ku(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
