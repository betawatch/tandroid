// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class u2b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ u2b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.getClass();
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: s1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        v4b v4bVar2 = v4bVar;
                        switch (b3) {
                            case 0:
                                v4bVar2.v3 = false;
                                if (!(tLObject2 instanceof shd)) {
                                    o41 Z = v4bVar2.i().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    shd shdVar = (shd) tLObject2;
                                    mk7.w1(v4bVar2.a).o4(shdVar.users, false);
                                    v4bVar2.w3 = shdVar;
                                    v4bVar2.e2();
                                    break;
                                }
                            default:
                                f1b f1bVar = v4bVar2.y3;
                                v4bVar2.v3 = false;
                                if (!(tLObject2 instanceof shd)) {
                                    o41 Z2 = v4bVar2.i().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    shd shdVar2 = (shd) tLObject2;
                                    mk7.w1(v4bVar2.a).o4(shdVar2.users, false);
                                    v4bVar2.w3 = shdVar2;
                                    nm.r(f1bVar);
                                    nm.h3(f1bVar);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: s1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        v4b v4bVar2 = v4bVar;
                        switch (b32) {
                            case 0:
                                v4bVar2.v3 = false;
                                if (!(tLObject2 instanceof shd)) {
                                    o41 Z = v4bVar2.i().Z(tL_error2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    shd shdVar = (shd) tLObject2;
                                    mk7.w1(v4bVar2.a).o4(shdVar.users, false);
                                    v4bVar2.w3 = shdVar;
                                    v4bVar2.e2();
                                    break;
                                }
                            default:
                                f1b f1bVar = v4bVar2.y3;
                                v4bVar2.v3 = false;
                                if (!(tLObject2 instanceof shd)) {
                                    o41 Z2 = v4bVar2.i().Z(tL_error2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    shd shdVar2 = (shd) tLObject2;
                                    mk7.w1(v4bVar2.a).o4(shdVar2.users, false);
                                    v4bVar2.w3 = shdVar2;
                                    nm.r(f1bVar);
                                    nm.h3(f1bVar);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
