// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ic9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ ic9(rc9 rc9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = rc9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        rc9 rc9Var = this.b;
        switch (b) {
            case 0:
                sv7.f(rc9Var.b).d(new ic9(rc9Var, tLObject, (byte) 1));
                break;
            default:
                rc9Var.b(tLObject);
                break;
        }
    }
}
