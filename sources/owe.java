// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class owe implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxe b;

    public /* synthetic */ owe(kxe kxeVar, byte b) {
        this.a = b;
        this.b = kxeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final kxe kxeVar = this.b;
        switch (b) {
            case 0:
                kxeVar.getClass();
                final byte b2 = 1;
                pm.h3(new Runnable() { // from class: nwe
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        kxe kxeVar2 = kxeVar;
                        switch (b3) {
                            case 0:
                                kxeVar2.i1(tLObject2);
                                break;
                            default:
                                kxeVar2.getClass();
                                if (tLObject2 instanceof mbd) {
                                    mbd mbdVar = (mbd) tLObject2;
                                    if (mbdVar.pattern) {
                                        kxeVar2.b1 = mbdVar;
                                        kxeVar2.o1(false);
                                        kxeVar2.x1();
                                        kxeVar2.Z0.add(0, kxeVar2.b1);
                                        ixe ixeVar = kxeVar2.V0;
                                        if (ixeVar != null) {
                                            ixeVar.f();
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
                pm.h3(new Runnable() { // from class: nwe
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        kxe kxeVar2 = kxeVar;
                        switch (b32) {
                            case 0:
                                kxeVar2.i1(tLObject2);
                                break;
                            default:
                                kxeVar2.getClass();
                                if (tLObject2 instanceof mbd) {
                                    mbd mbdVar = (mbd) tLObject2;
                                    if (mbdVar.pattern) {
                                        kxeVar2.b1 = mbdVar;
                                        kxeVar2.o1(false);
                                        kxeVar2.x1();
                                        kxeVar2.Z0.add(0, kxeVar2.b1);
                                        ixe ixeVar = kxeVar2.V0;
                                        if (ixeVar != null) {
                                            ixeVar.f();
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
