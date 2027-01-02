// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k77 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o77 b;

    public /* synthetic */ k77(o77 o77Var, byte b) {
        this.a = b;
        this.b = o77Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        final o77 o77Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: j77
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        o77 o77Var2 = o77Var;
                        switch (b3) {
                            case 0:
                                o77Var2.m0(bvbVar2, tLObject2);
                                break;
                            case 1:
                                o77Var2.k0(bvbVar2, tLObject2);
                                break;
                            default:
                                o77Var2.l0(bvbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: j77
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        o77 o77Var2 = o77Var;
                        switch (b32) {
                            case 0:
                                o77Var2.m0(bvbVar2, tLObject2);
                                break;
                            case 1:
                                o77Var2.k0(bvbVar2, tLObject2);
                                break;
                            default:
                                o77Var2.l0(bvbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b4 = 2;
                pm.h3(new Runnable() { // from class: j77
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        o77 o77Var2 = o77Var;
                        switch (b32) {
                            case 0:
                                o77Var2.m0(bvbVar2, tLObject2);
                                break;
                            case 1:
                                o77Var2.k0(bvbVar2, tLObject2);
                                break;
                            default:
                                o77Var2.l0(bvbVar2, tLObject2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
