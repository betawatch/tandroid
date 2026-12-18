// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ gj9(pj9 pj9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = pj9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        pj9 pj9Var = this.b;
        switch (b) {
            case 0:
                v18.f(pj9Var.b).d(new gj9(pj9Var, tLObject, (byte) 1));
                break;
            default:
                pj9Var.b(tLObject);
                break;
        }
    }
}
