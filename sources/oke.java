// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oke implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ple b;

    public /* synthetic */ oke(ple pleVar, byte b) {
        this.a = b;
        this.b = pleVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ple pleVar = this.b;
        switch (b) {
            case 0:
                pleVar.getClass();
                final byte b2 = 1;
                nm.h3(new Runnable() { // from class: nke
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        ple pleVar2 = pleVar;
                        switch (b3) {
                            case 0:
                                pleVar2.i1(tLObject2);
                                break;
                            default:
                                pleVar2.getClass();
                                if (tLObject2 instanceof w1d) {
                                    w1d w1dVar = (w1d) tLObject2;
                                    if (w1dVar.pattern) {
                                        pleVar2.b1 = w1dVar;
                                        pleVar2.o1(false);
                                        pleVar2.w1();
                                        pleVar2.Z0.add(0, pleVar2.b1);
                                        nle nleVar = pleVar2.V0;
                                        if (nleVar != null) {
                                            nleVar.f();
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                nm.h3(new Runnable() { // from class: nke
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        ple pleVar2 = pleVar;
                        switch (b32) {
                            case 0:
                                pleVar2.i1(tLObject2);
                                break;
                            default:
                                pleVar2.getClass();
                                if (tLObject2 instanceof w1d) {
                                    w1d w1dVar = (w1d) tLObject2;
                                    if (w1dVar.pattern) {
                                        pleVar2.b1 = w1dVar;
                                        pleVar2.o1(false);
                                        pleVar2.w1();
                                        pleVar2.Z0.add(0, pleVar2.b1);
                                        nle nleVar = pleVar2.V0;
                                        if (nleVar != null) {
                                            nleVar.f();
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
