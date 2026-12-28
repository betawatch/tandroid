// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xq6 b;
    public final /* synthetic */ xzb c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLObject e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ mq6(xq6 xq6Var, xzb xzbVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, byte b) {
        this.a = b;
        this.b = xq6Var;
        this.c = xzbVar;
        this.d = tL_error;
        this.e = tLObject;
        this.f = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.p0(this.c, this.d, this.e, this.f);
                break;
            default:
                xq6 xq6Var = this.b;
                xq6Var.getNotificationCenter().d(new mq6(xq6Var, this.c, this.d, this.e, this.f, (byte) 0));
                break;
        }
    }
}
