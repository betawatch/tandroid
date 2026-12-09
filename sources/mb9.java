// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ mb9(vb9 vb9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = vb9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        vb9 vb9Var = this.b;
        switch (b) {
            case 0:
                dv7.f(vb9Var.b).d(new mb9(vb9Var, tLObject, (byte) 1));
                break;
            default:
                vb9Var.b(tLObject);
                break;
        }
    }
}
