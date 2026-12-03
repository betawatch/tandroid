// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y89 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ o89(y89 y89Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = y89Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        y89 y89Var = this.b;
        switch (b) {
            case 0:
                es7.f(y89Var.b).d(new o89(y89Var, tLObject, (byte) 1));
                break;
            default:
                y89Var.b(tLObject);
                break;
        }
    }
}
