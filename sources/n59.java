// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w59 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ n59(w59 w59Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = w59Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        w59 w59Var = this.b;
        switch (b) {
            case 0:
                ep7.f(w59Var.b).d(new n59(w59Var, tLObject, (byte) 1));
                break;
            default:
                w59Var.b(tLObject);
                break;
        }
    }
}
