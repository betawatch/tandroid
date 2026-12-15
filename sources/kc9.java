// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ kc9(tc9 tc9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = tc9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        tc9 tc9Var = this.b;
        switch (b) {
            case 0:
                uv7.f(tc9Var.b).d(new kc9(tc9Var, tLObject, (byte) 1));
                break;
            default:
                tc9Var.b(tLObject);
                break;
        }
    }
}
