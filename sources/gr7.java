// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gr7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ yjf c;

    public /* synthetic */ gr7(int i, yjf yjfVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = yjfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final yjf yjfVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: hr7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        yjf yjfVar2 = yjfVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                ayb p = tLObject2 instanceof tid ? ir7.p((tid) tLObject2) : null;
                                ir7.a(i2, p);
                                yjfVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof ayb;
                                if (z) {
                                    ir7.a(i2, (ayb) tLObject2);
                                }
                                if (yjfVar2 != null) {
                                    yjfVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: hr7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        yjf yjfVar2 = yjfVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                ayb p = tLObject2 instanceof tid ? ir7.p((tid) tLObject2) : null;
                                ir7.a(i2, p);
                                yjfVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof ayb;
                                if (z) {
                                    ir7.a(i2, (ayb) tLObject2);
                                }
                                if (yjfVar2 != null) {
                                    yjfVar2.a(Boolean.valueOf(z));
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
