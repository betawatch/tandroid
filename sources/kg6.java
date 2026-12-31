// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug6 b;

    public /* synthetic */ kg6(ug6 ug6Var, byte b) {
        this.a = b;
        this.b = ug6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                ug6Var.getClass();
                final byte b2 = 1;
                pm.h3(new Runnable() { // from class: bg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        flb flbVar = flb.a;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        ug6 ug6Var2 = ug6Var;
                        switch (b3) {
                            case 0:
                                ug6Var2.b.b(false);
                                if (jxbVar2 == null) {
                                    if (!loa.d(flbVar, tLObject2)) {
                                        ug6Var2.finishFragment();
                                        break;
                                    } else {
                                        loa.v(null, 2131743292, j41.b0(ug6Var2), null);
                                        break;
                                    }
                                } else {
                                    j41.c0(jxbVar2);
                                    break;
                                }
                            default:
                                if (jxbVar2 == null) {
                                    if (!loa.d(flbVar, tLObject2)) {
                                        ug6Var2.finishFragment();
                                        break;
                                    } else {
                                        ug6Var2.b.b(false);
                                        loa.v(null, 2131743292, j41.b0(ug6Var2), null);
                                        break;
                                    }
                                } else {
                                    ug6Var2.b.b(false);
                                    j41.c0(jxbVar2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pm.h3(new Runnable() { // from class: bg6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        flb flbVar = flb.a;
                        TLObject tLObject2 = tLObject;
                        jxb jxbVar2 = jxbVar;
                        ug6 ug6Var2 = ug6Var;
                        switch (b32) {
                            case 0:
                                ug6Var2.b.b(false);
                                if (jxbVar2 == null) {
                                    if (!loa.d(flbVar, tLObject2)) {
                                        ug6Var2.finishFragment();
                                        break;
                                    } else {
                                        loa.v(null, 2131743292, j41.b0(ug6Var2), null);
                                        break;
                                    }
                                } else {
                                    j41.c0(jxbVar2);
                                    break;
                                }
                            default:
                                if (jxbVar2 == null) {
                                    if (!loa.d(flbVar, tLObject2)) {
                                        ug6Var2.finishFragment();
                                        break;
                                    } else {
                                        ug6Var2.b.b(false);
                                        loa.v(null, 2131743292, j41.b0(ug6Var2), null);
                                        break;
                                    }
                                } else {
                                    ug6Var2.b.b(false);
                                    j41.c0(jxbVar2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
