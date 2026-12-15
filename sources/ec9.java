// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ec9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ ec9(nc9 nc9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = nc9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        nc9 nc9Var = this.b;
        switch (b) {
            case 0:
                ov7.f(nc9Var.b).d(new ec9(nc9Var, tLObject, (byte) 1));
                break;
            default:
                nc9Var.b(tLObject);
                break;
        }
    }
}
