// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class cwa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;

    public /* synthetic */ cwa(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final zxa zxaVar = this.b;
        switch (b) {
            case 0:
                zxaVar.getClass();
                final byte b2 = 1;
                pm.h3(new Runnable() { // from class: zua
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        jxb jxbVar2 = jxbVar;
                        TLObject tLObject2 = tLObject;
                        zxa zxaVar2 = zxaVar;
                        switch (b3) {
                            case 0:
                                rua ruaVar = zxaVar2.y3;
                                zxaVar2.v3 = false;
                                if (!(tLObject2 instanceof hqd)) {
                                    c41 Z = zxaVar2.j().Z(jxbVar2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    hqd hqdVar = (hqd) tLObject2;
                                    gg7.w1(zxaVar2.a).o4(hqdVar.users, false);
                                    zxaVar2.w3 = hqdVar;
                                    pm.r(ruaVar);
                                    pm.h3(ruaVar);
                                    break;
                                }
                            default:
                                zxaVar2.v3 = false;
                                if (!(tLObject2 instanceof hqd)) {
                                    c41 Z2 = zxaVar2.j().Z(jxbVar2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    hqd hqdVar2 = (hqd) tLObject2;
                                    gg7.w1(zxaVar2.a).o4(hqdVar2.users, false);
                                    zxaVar2.w3 = hqdVar2;
                                    zxaVar2.f2();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pm.h3(new Runnable() { // from class: zua
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        jxb jxbVar2 = jxbVar;
                        TLObject tLObject2 = tLObject;
                        zxa zxaVar2 = zxaVar;
                        switch (b32) {
                            case 0:
                                rua ruaVar = zxaVar2.y3;
                                zxaVar2.v3 = false;
                                if (!(tLObject2 instanceof hqd)) {
                                    c41 Z = zxaVar2.j().Z(jxbVar2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    hqd hqdVar = (hqd) tLObject2;
                                    gg7.w1(zxaVar2.a).o4(hqdVar.users, false);
                                    zxaVar2.w3 = hqdVar;
                                    pm.r(ruaVar);
                                    pm.h3(ruaVar);
                                    break;
                                }
                            default:
                                zxaVar2.v3 = false;
                                if (!(tLObject2 instanceof hqd)) {
                                    c41 Z2 = zxaVar2.j().Z(jxbVar2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    hqd hqdVar2 = (hqd) tLObject2;
                                    gg7.w1(zxaVar2.a).o4(hqdVar2.users, false);
                                    zxaVar2.w3 = hqdVar2;
                                    zxaVar2.f2();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
