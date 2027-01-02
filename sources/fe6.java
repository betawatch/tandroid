// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe6 b;

    public /* synthetic */ fe6(pe6 pe6Var, byte b) {
        this.a = b;
        this.b = pe6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        final pe6 pe6Var = this.b;
        switch (b) {
            case 0:
                pe6Var.getClass();
                final byte b2 = 1;
                pm.h3(new Runnable() { // from class: wd6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        xfb xfbVar = xfb.a;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        pe6 pe6Var2 = pe6Var;
                        switch (b3) {
                            case 0:
                                pe6Var2.b.b(false);
                                if (bvbVar2 == null) {
                                    if (!dja.b(xfbVar, tLObject2)) {
                                        pe6Var2.finishFragment();
                                        break;
                                    } else {
                                        dja.u(null, 2131743230, d41.b0(pe6Var2), null);
                                        break;
                                    }
                                } else {
                                    d41.c0(bvbVar2);
                                    break;
                                }
                            default:
                                if (bvbVar2 == null) {
                                    if (!dja.b(xfbVar, tLObject2)) {
                                        pe6Var2.finishFragment();
                                        break;
                                    } else {
                                        pe6Var2.b.b(false);
                                        dja.u(null, 2131743230, d41.b0(pe6Var2), null);
                                        break;
                                    }
                                } else {
                                    pe6Var2.b.b(false);
                                    d41.c0(bvbVar2);
                                    break;
                                }
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                pm.h3(new Runnable() { // from class: wd6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        xfb xfbVar = xfb.a;
                        TLObject tLObject2 = tLObject;
                        bvb bvbVar2 = bvbVar;
                        pe6 pe6Var2 = pe6Var;
                        switch (b32) {
                            case 0:
                                pe6Var2.b.b(false);
                                if (bvbVar2 == null) {
                                    if (!dja.b(xfbVar, tLObject2)) {
                                        pe6Var2.finishFragment();
                                        break;
                                    } else {
                                        dja.u(null, 2131743230, d41.b0(pe6Var2), null);
                                        break;
                                    }
                                } else {
                                    d41.c0(bvbVar2);
                                    break;
                                }
                            default:
                                if (bvbVar2 == null) {
                                    if (!dja.b(xfbVar, tLObject2)) {
                                        pe6Var2.finishFragment();
                                        break;
                                    } else {
                                        pe6Var2.b.b(false);
                                        dja.u(null, 2131743230, d41.b0(pe6Var2), null);
                                        break;
                                    }
                                } else {
                                    pe6Var2.b.b(false);
                                    d41.c0(bvbVar2);
                                    break;
                                }
                        }
                    }
                });
                break;
        }
    }
}
