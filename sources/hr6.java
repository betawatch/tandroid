// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr6 b;
    public final /* synthetic */ o2c c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLObject e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ hr6(sr6 sr6Var, o2c o2cVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, byte b) {
        this.a = b;
        this.b = sr6Var;
        this.c = o2cVar;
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
                sr6 sr6Var = this.b;
                sr6Var.getNotificationCenter().d(new hr6(sr6Var, this.c, this.d, this.e, this.f, (byte) 0));
                break;
        }
    }
}
