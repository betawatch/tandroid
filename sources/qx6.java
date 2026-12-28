// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qx6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy6 b;
    public final /* synthetic */ byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qx6(sy6 sy6Var, int i, byte b) {
        this.a = b;
        this.b = sy6Var;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 2;
        switch (this.a) {
            case 0:
                sy6 sy6Var = this.b;
                Long[] lArr = sy6Var.J0;
                Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                byte b2 = this.c;
                lArr[b2] = valueOf;
                if (!(tLObject instanceof l3d)) {
                    if (tLObject instanceof k3d) {
                        k3d k3dVar = (k3d) tLObject;
                        sy6Var.H0[b2] = k3dVar.hash;
                        sy6Var.I0[b2] = k3dVar.statuses;
                        sy6Var.getMessagesStorage().a.b(new kg4(sy6Var, b2, k3dVar, (byte) 7));
                        nm.h3(new fy6(sy6Var, b));
                        break;
                    }
                } else {
                    sy6Var.L0[b2] = false;
                    break;
                }
                break;
            case 1:
                this.b.B1(this.c, tLObject instanceof mdd ? ((mdd) tLObject).gifs : null, true, 0, true);
                break;
            default:
                byte b3 = this.c;
                if (b3 == 3 || b3 == 7) {
                    if (tLObject instanceof eed) {
                        r2 = ((eed) tLObject).stickers;
                    }
                } else if (b3 == 2) {
                    if (tLObject instanceof vbd) {
                        r2 = ((vbd) tLObject).stickers;
                    }
                } else if (tLObject instanceof fdd) {
                    r2 = ((fdd) tLObject).stickers;
                }
                this.b.B1(b3, r2, false, 0, true);
                break;
        }
    }
}
