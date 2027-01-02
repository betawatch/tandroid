// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class gra implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;

    public /* synthetic */ gra(bta btaVar, byte b) {
        this.a = b;
        this.b = btaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        final bta btaVar = this.b;
        switch (b) {
            case 0:
                btaVar.getClass();
                final byte b2 = 1;
                pm.h3(new Runnable() { // from class: dqa
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        bvb bvbVar2 = bvbVar;
                        TLObject tLObject2 = tLObject;
                        bta btaVar2 = btaVar;
                        switch (b3) {
                            case 0:
                                opa opaVar = btaVar2.y3;
                                btaVar2.v3 = false;
                                if (!(tLObject2 instanceof mqd)) {
                                    w31 Z = btaVar2.j().Z(bvbVar2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    mqd mqdVar = (mqd) tLObject2;
                                    rd7.w1(btaVar2.a).o4(mqdVar.users, false);
                                    btaVar2.w3 = mqdVar;
                                    pm.r(opaVar);
                                    pm.h3(opaVar);
                                    break;
                                }
                            default:
                                btaVar2.v3 = false;
                                if (!(tLObject2 instanceof mqd)) {
                                    w31 Z2 = btaVar2.j().Z(bvbVar2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    mqd mqdVar2 = (mqd) tLObject2;
                                    rd7.w1(btaVar2.a).o4(mqdVar2.users, false);
                                    btaVar2.w3 = mqdVar2;
                                    btaVar2.f2();
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pm.h3(new Runnable() { // from class: dqa
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        bvb bvbVar2 = bvbVar;
                        TLObject tLObject2 = tLObject;
                        bta btaVar2 = btaVar;
                        switch (b32) {
                            case 0:
                                opa opaVar = btaVar2.y3;
                                btaVar2.v3 = false;
                                if (!(tLObject2 instanceof mqd)) {
                                    w31 Z = btaVar2.j().Z(bvbVar2);
                                    Z.u = true;
                                    Z.j();
                                    break;
                                } else {
                                    mqd mqdVar = (mqd) tLObject2;
                                    rd7.w1(btaVar2.a).o4(mqdVar.users, false);
                                    btaVar2.w3 = mqdVar;
                                    pm.r(opaVar);
                                    pm.h3(opaVar);
                                    break;
                                }
                            default:
                                btaVar2.v3 = false;
                                if (!(tLObject2 instanceof mqd)) {
                                    w31 Z2 = btaVar2.j().Z(bvbVar2);
                                    Z2.u = true;
                                    Z2.j();
                                    break;
                                } else {
                                    mqd mqdVar2 = (mqd) tLObject2;
                                    rd7.w1(btaVar2.a).o4(mqdVar2.users, false);
                                    btaVar2.w3 = mqdVar2;
                                    btaVar2.f2();
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
