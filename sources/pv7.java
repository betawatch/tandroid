// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ubf c;

    public /* synthetic */ pv7(int i, ubf ubfVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = ubfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ubf ubfVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: qv7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ubf ubfVar2 = ubfVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                d3c p = tLObject2 instanceof qad ? rv7.p((qad) tLObject2) : null;
                                rv7.a(i2, p);
                                ubfVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof d3c;
                                if (z) {
                                    rv7.a(i2, (d3c) tLObject2);
                                }
                                if (ubfVar2 != null) {
                                    ubfVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: qv7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ubf ubfVar2 = ubfVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                d3c p = tLObject2 instanceof qad ? rv7.p((qad) tLObject2) : null;
                                rv7.a(i2, p);
                                ubfVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof d3c;
                                if (z) {
                                    rv7.a(i2, (d3c) tLObject2);
                                }
                                if (ubfVar2 != null) {
                                    ubfVar2.a(Boolean.valueOf(z));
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
