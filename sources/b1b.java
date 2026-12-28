// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class b1b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;

    public /* synthetic */ b1b(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final c3b c3bVar = this.b;
        switch (b) {
            case 0:
                c3bVar.getClass();
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: wza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        c3b c3bVar2 = c3bVar;
                        switch (b3) {
                            case 0:
                                c3bVar2.v3 = false;
                                if (!(tLObject2 instanceof yed)) {
                                    n41 Z = c3bVar2.i().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    yed yedVar = (yed) tLObject2;
                                    gj7.w1(c3bVar2.a).q4(yedVar.users, false);
                                    c3bVar2.w3 = yedVar;
                                    c3bVar2.e2();
                                    break;
                                }
                            default:
                                lza lzaVar = c3bVar2.y3;
                                c3bVar2.v3 = false;
                                if (!(tLObject2 instanceof yed)) {
                                    n41 Z2 = c3bVar2.i().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    yed yedVar2 = (yed) tLObject2;
                                    gj7.w1(c3bVar2.a).q4(yedVar2.users, false);
                                    c3bVar2.w3 = yedVar2;
                                    nm.r(lzaVar);
                                    nm.h3(lzaVar);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: wza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        c3b c3bVar2 = c3bVar;
                        switch (b32) {
                            case 0:
                                c3bVar2.v3 = false;
                                if (!(tLObject2 instanceof yed)) {
                                    n41 Z = c3bVar2.i().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    yed yedVar = (yed) tLObject2;
                                    gj7.w1(c3bVar2.a).q4(yedVar.users, false);
                                    c3bVar2.w3 = yedVar;
                                    c3bVar2.e2();
                                    break;
                                }
                            default:
                                lza lzaVar = c3bVar2.y3;
                                c3bVar2.v3 = false;
                                if (!(tLObject2 instanceof yed)) {
                                    n41 Z2 = c3bVar2.i().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    yed yedVar2 = (yed) tLObject2;
                                    gj7.w1(c3bVar2.a).q4(yedVar2.users, false);
                                    c3bVar2.w3 = yedVar2;
                                    nm.r(lzaVar);
                                    nm.h3(lzaVar);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
