// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x89 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ n89(x89 x89Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = x89Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        x89 x89Var = this.b;
        switch (b) {
            case 0:
                ds7.f(x89Var.b).d(new n89(x89Var, tLObject, (byte) 1));
                break;
            default:
                x89Var.b(tLObject);
                break;
        }
    }
}
