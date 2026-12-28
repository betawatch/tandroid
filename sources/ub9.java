// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ub9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ ub9(dc9 dc9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = dc9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        dc9 dc9Var = this.b;
        switch (b) {
            case 0:
                yv7.f(dc9Var.b).d(new ub9(dc9Var, tLObject, (byte) 1));
                break;
            default:
                dc9Var.b(tLObject);
                break;
        }
    }
}
