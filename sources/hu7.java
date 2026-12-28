// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ d8f c;

    public /* synthetic */ hu7(int i, d8f d8fVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = d8fVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d8f d8fVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: iu7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        d8f d8fVar2 = d8fVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                m0c p = tLObject2 instanceof w7d ? ju7.p((w7d) tLObject2) : null;
                                ju7.a(i2, p);
                                d8fVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof m0c;
                                if (z) {
                                    ju7.a(i2, (m0c) tLObject2);
                                }
                                if (d8fVar2 != null) {
                                    d8fVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: iu7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        d8f d8fVar2 = d8fVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                m0c p = tLObject2 instanceof w7d ? ju7.p((w7d) tLObject2) : null;
                                ju7.a(i2, p);
                                d8fVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof m0c;
                                if (z) {
                                    ju7.a(i2, (m0c) tLObject2);
                                }
                                if (d8fVar2 != null) {
                                    d8fVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
