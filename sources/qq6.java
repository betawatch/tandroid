// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;

    public /* synthetic */ qq6(ut6 ut6Var, byte b) {
        this.a = b;
        this.b = ut6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                final byte b4 = 3;
                pm.h3(new Runnable() { // from class: nr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b4;
                        ut6 ut6Var2 = ut6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b5) {
                            case 0:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar = (jpd) tLObject2;
                                    ut6 ut6Var3 = ut6Var;
                                    ut6Var3.getUserConfig().h0 = jpdVar.set.short_name;
                                    ut6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    ut6Var3.getUserConfig().u(false);
                                    ut6Var3.v1(ut6Var3.getUserConfig().h0, false, jpdVar, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < jpdVar.documents.size(); i++) {
                                        if (ut6Var3.currentAccount == yhf.w0) {
                                            ut6Var3.o1(vo5.b(jpdVar.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (dja.b(xfb.b, tLObject2)) {
                                    ut6Var2.getMessagesStorage().a.b(new kt6(ut6Var2, (byte) 13));
                                    ut6Var2.j0[0].clear();
                                    jq7.f(ut6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof lld) {
                                    ut6Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof kld) {
                                    kld kldVar = (kld) tLObject2;
                                    ut6Var2.A1(kldVar.hash, currentTimeMillis, kldVar.reactions, false);
                                    break;
                                }
                                break;
                            case 3:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar2 = (jpd) tLObject2;
                                    ut6 ut6Var4 = ut6Var;
                                    ut6Var4.getUserConfig().g0 = jpdVar2.set.short_name;
                                    ut6Var4.getUserConfig().k0 = System.currentTimeMillis();
                                    ut6Var4.getUserConfig().u(false);
                                    ut6Var4.v1(ut6Var4.getUserConfig().g0, false, jpdVar2, false, (int) (System.currentTimeMillis() / 1000));
                                    ut6Var4.getNotificationCenter().k(jq7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar3 = (jpd) tLObject2;
                                    ut6 ut6Var5 = ut6Var;
                                    ut6Var5.getUserConfig().i0 = jpdVar3.set.short_name;
                                    ut6Var5.getUserConfig().m0 = System.currentTimeMillis();
                                    ut6Var5.getUserConfig().u(false);
                                    ut6Var5.v1(ut6Var5.getUserConfig().i0, false, jpdVar3, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar4 = (jpd) tLObject2;
                                    ut6 ut6Var6 = ut6Var;
                                    ut6Var6.getUserConfig().f0 = jpdVar4.set.short_name;
                                    ut6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    ut6Var6.getUserConfig().u(false);
                                    ut6Var6.v1(ut6Var6.getUserConfig().f0, false, jpdVar4, false, (int) (System.currentTimeMillis() / 1000));
                                    ut6Var6.getNotificationCenter().k(jq7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                pm.h3(new Runnable() { // from class: nr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b3;
                        ut6 ut6Var2 = ut6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b5) {
                            case 0:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar = (jpd) tLObject2;
                                    ut6 ut6Var3 = ut6Var;
                                    ut6Var3.getUserConfig().h0 = jpdVar.set.short_name;
                                    ut6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    ut6Var3.getUserConfig().u(false);
                                    ut6Var3.v1(ut6Var3.getUserConfig().h0, false, jpdVar, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < jpdVar.documents.size(); i++) {
                                        if (ut6Var3.currentAccount == yhf.w0) {
                                            ut6Var3.o1(vo5.b(jpdVar.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (dja.b(xfb.b, tLObject2)) {
                                    ut6Var2.getMessagesStorage().a.b(new kt6(ut6Var2, (byte) 13));
                                    ut6Var2.j0[0].clear();
                                    jq7.f(ut6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof lld) {
                                    ut6Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof kld) {
                                    kld kldVar = (kld) tLObject2;
                                    ut6Var2.A1(kldVar.hash, currentTimeMillis, kldVar.reactions, false);
                                    break;
                                }
                                break;
                            case 3:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar2 = (jpd) tLObject2;
                                    ut6 ut6Var4 = ut6Var;
                                    ut6Var4.getUserConfig().g0 = jpdVar2.set.short_name;
                                    ut6Var4.getUserConfig().k0 = System.currentTimeMillis();
                                    ut6Var4.getUserConfig().u(false);
                                    ut6Var4.v1(ut6Var4.getUserConfig().g0, false, jpdVar2, false, (int) (System.currentTimeMillis() / 1000));
                                    ut6Var4.getNotificationCenter().k(jq7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar3 = (jpd) tLObject2;
                                    ut6 ut6Var5 = ut6Var;
                                    ut6Var5.getUserConfig().i0 = jpdVar3.set.short_name;
                                    ut6Var5.getUserConfig().m0 = System.currentTimeMillis();
                                    ut6Var5.getUserConfig().u(false);
                                    ut6Var5.v1(ut6Var5.getUserConfig().i0, false, jpdVar3, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar4 = (jpd) tLObject2;
                                    ut6 ut6Var6 = ut6Var;
                                    ut6Var6.getUserConfig().f0 = jpdVar4.set.short_name;
                                    ut6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    ut6Var6.getUserConfig().u(false);
                                    ut6Var6.v1(ut6Var6.getUserConfig().f0, false, jpdVar4, false, (int) (System.currentTimeMillis() / 1000));
                                    ut6Var6.getNotificationCenter().k(jq7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 2:
                if (bvbVar == null) {
                    ut6Var.getMessagesController().d4((k8d) tLObject, false);
                    pm.h3(new kt6(ut6Var, (byte) 11));
                    break;
                } else {
                    pm.h3(new kt6(ut6Var, (byte) 10));
                    break;
                }
            case 3:
                pm.h3(new Runnable() { // from class: nr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b5 = b2;
                        ut6 ut6Var2 = ut6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b5) {
                            case 0:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar = (jpd) tLObject2;
                                    ut6 ut6Var3 = ut6Var;
                                    ut6Var3.getUserConfig().h0 = jpdVar.set.short_name;
                                    ut6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    ut6Var3.getUserConfig().u(false);
                                    ut6Var3.v1(ut6Var3.getUserConfig().h0, false, jpdVar, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < jpdVar.documents.size(); i++) {
                                        if (ut6Var3.currentAccount == yhf.w0) {
                                            ut6Var3.o1(vo5.b(jpdVar.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (dja.b(xfb.b, tLObject2)) {
                                    ut6Var2.getMessagesStorage().a.b(new kt6(ut6Var2, (byte) 13));
                                    ut6Var2.j0[0].clear();
                                    jq7.f(ut6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof lld) {
                                    ut6Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof kld) {
                                    kld kldVar = (kld) tLObject2;
                                    ut6Var2.A1(kldVar.hash, currentTimeMillis, kldVar.reactions, false);
                                    break;
                                }
                                break;
                            case 3:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar2 = (jpd) tLObject2;
                                    ut6 ut6Var4 = ut6Var;
                                    ut6Var4.getUserConfig().g0 = jpdVar2.set.short_name;
                                    ut6Var4.getUserConfig().k0 = System.currentTimeMillis();
                                    ut6Var4.getUserConfig().u(false);
                                    ut6Var4.v1(ut6Var4.getUserConfig().g0, false, jpdVar2, false, (int) (System.currentTimeMillis() / 1000));
                                    ut6Var4.getNotificationCenter().k(jq7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar3 = (jpd) tLObject2;
                                    ut6 ut6Var5 = ut6Var;
                                    ut6Var5.getUserConfig().i0 = jpdVar3.set.short_name;
                                    ut6Var5.getUserConfig().m0 = System.currentTimeMillis();
                                    ut6Var5.getUserConfig().u(false);
                                    ut6Var5.v1(ut6Var5.getUserConfig().i0, false, jpdVar3, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar4 = (jpd) tLObject2;
                                    ut6 ut6Var6 = ut6Var;
                                    ut6Var6.getUserConfig().f0 = jpdVar4.set.short_name;
                                    ut6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    ut6Var6.getUserConfig().u(false);
                                    ut6Var6.v1(ut6Var6.getUserConfig().f0, false, jpdVar4, false, (int) (System.currentTimeMillis() / 1000));
                                    ut6Var6.getNotificationCenter().k(jq7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 4:
                pm.h3(new ar6(ut6Var, bvbVar, tLObject, b3));
                break;
            case 5:
                final byte b5 = 2;
                pm.h3(new Runnable() { // from class: nr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b5;
                        ut6 ut6Var2 = ut6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b52) {
                            case 0:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar = (jpd) tLObject2;
                                    ut6 ut6Var3 = ut6Var;
                                    ut6Var3.getUserConfig().h0 = jpdVar.set.short_name;
                                    ut6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    ut6Var3.getUserConfig().u(false);
                                    ut6Var3.v1(ut6Var3.getUserConfig().h0, false, jpdVar, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < jpdVar.documents.size(); i++) {
                                        if (ut6Var3.currentAccount == yhf.w0) {
                                            ut6Var3.o1(vo5.b(jpdVar.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (dja.b(xfb.b, tLObject2)) {
                                    ut6Var2.getMessagesStorage().a.b(new kt6(ut6Var2, (byte) 13));
                                    ut6Var2.j0[0].clear();
                                    jq7.f(ut6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof lld) {
                                    ut6Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof kld) {
                                    kld kldVar = (kld) tLObject2;
                                    ut6Var2.A1(kldVar.hash, currentTimeMillis, kldVar.reactions, false);
                                    break;
                                }
                                break;
                            case 3:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar2 = (jpd) tLObject2;
                                    ut6 ut6Var4 = ut6Var;
                                    ut6Var4.getUserConfig().g0 = jpdVar2.set.short_name;
                                    ut6Var4.getUserConfig().k0 = System.currentTimeMillis();
                                    ut6Var4.getUserConfig().u(false);
                                    ut6Var4.v1(ut6Var4.getUserConfig().g0, false, jpdVar2, false, (int) (System.currentTimeMillis() / 1000));
                                    ut6Var4.getNotificationCenter().k(jq7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar3 = (jpd) tLObject2;
                                    ut6 ut6Var5 = ut6Var;
                                    ut6Var5.getUserConfig().i0 = jpdVar3.set.short_name;
                                    ut6Var5.getUserConfig().m0 = System.currentTimeMillis();
                                    ut6Var5.getUserConfig().u(false);
                                    ut6Var5.v1(ut6Var5.getUserConfig().i0, false, jpdVar3, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar4 = (jpd) tLObject2;
                                    ut6 ut6Var6 = ut6Var;
                                    ut6Var6.getUserConfig().f0 = jpdVar4.set.short_name;
                                    ut6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    ut6Var6.getUserConfig().u(false);
                                    ut6Var6.v1(ut6Var6.getUserConfig().f0, false, jpdVar4, false, (int) (System.currentTimeMillis() / 1000));
                                    ut6Var6.getNotificationCenter().k(jq7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 6:
                final byte b6 = 5;
                pm.h3(new Runnable() { // from class: nr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b6;
                        ut6 ut6Var2 = ut6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b52) {
                            case 0:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar = (jpd) tLObject2;
                                    ut6 ut6Var3 = ut6Var;
                                    ut6Var3.getUserConfig().h0 = jpdVar.set.short_name;
                                    ut6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    ut6Var3.getUserConfig().u(false);
                                    ut6Var3.v1(ut6Var3.getUserConfig().h0, false, jpdVar, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < jpdVar.documents.size(); i++) {
                                        if (ut6Var3.currentAccount == yhf.w0) {
                                            ut6Var3.o1(vo5.b(jpdVar.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (dja.b(xfb.b, tLObject2)) {
                                    ut6Var2.getMessagesStorage().a.b(new kt6(ut6Var2, (byte) 13));
                                    ut6Var2.j0[0].clear();
                                    jq7.f(ut6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof lld) {
                                    ut6Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof kld) {
                                    kld kldVar = (kld) tLObject2;
                                    ut6Var2.A1(kldVar.hash, currentTimeMillis, kldVar.reactions, false);
                                    break;
                                }
                                break;
                            case 3:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar2 = (jpd) tLObject2;
                                    ut6 ut6Var4 = ut6Var;
                                    ut6Var4.getUserConfig().g0 = jpdVar2.set.short_name;
                                    ut6Var4.getUserConfig().k0 = System.currentTimeMillis();
                                    ut6Var4.getUserConfig().u(false);
                                    ut6Var4.v1(ut6Var4.getUserConfig().g0, false, jpdVar2, false, (int) (System.currentTimeMillis() / 1000));
                                    ut6Var4.getNotificationCenter().k(jq7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar3 = (jpd) tLObject2;
                                    ut6 ut6Var5 = ut6Var;
                                    ut6Var5.getUserConfig().i0 = jpdVar3.set.short_name;
                                    ut6Var5.getUserConfig().m0 = System.currentTimeMillis();
                                    ut6Var5.getUserConfig().u(false);
                                    ut6Var5.v1(ut6Var5.getUserConfig().i0, false, jpdVar3, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar4 = (jpd) tLObject2;
                                    ut6 ut6Var6 = ut6Var;
                                    ut6Var6.getUserConfig().f0 = jpdVar4.set.short_name;
                                    ut6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    ut6Var6.getUserConfig().u(false);
                                    ut6Var6.v1(ut6Var6.getUserConfig().f0, false, jpdVar4, false, (int) (System.currentTimeMillis() / 1000));
                                    ut6Var6.getNotificationCenter().k(jq7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 7:
                final byte b7 = 4;
                pm.h3(new Runnable() { // from class: nr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b52 = b7;
                        ut6 ut6Var2 = ut6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b52) {
                            case 0:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar = (jpd) tLObject2;
                                    ut6 ut6Var3 = ut6Var;
                                    ut6Var3.getUserConfig().h0 = jpdVar.set.short_name;
                                    ut6Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    ut6Var3.getUserConfig().u(false);
                                    ut6Var3.v1(ut6Var3.getUserConfig().h0, false, jpdVar, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < jpdVar.documents.size(); i++) {
                                        if (ut6Var3.currentAccount == yhf.w0) {
                                            ut6Var3.o1(vo5.b(jpdVar.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (dja.b(xfb.b, tLObject2)) {
                                    ut6Var2.getMessagesStorage().a.b(new kt6(ut6Var2, (byte) 13));
                                    ut6Var2.j0[0].clear();
                                    jq7.f(ut6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof lld) {
                                    ut6Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof kld) {
                                    kld kldVar = (kld) tLObject2;
                                    ut6Var2.A1(kldVar.hash, currentTimeMillis, kldVar.reactions, false);
                                    break;
                                }
                                break;
                            case 3:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar2 = (jpd) tLObject2;
                                    ut6 ut6Var4 = ut6Var;
                                    ut6Var4.getUserConfig().g0 = jpdVar2.set.short_name;
                                    ut6Var4.getUserConfig().k0 = System.currentTimeMillis();
                                    ut6Var4.getUserConfig().u(false);
                                    ut6Var4.v1(ut6Var4.getUserConfig().g0, false, jpdVar2, false, (int) (System.currentTimeMillis() / 1000));
                                    ut6Var4.getNotificationCenter().k(jq7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar3 = (jpd) tLObject2;
                                    ut6 ut6Var5 = ut6Var;
                                    ut6Var5.getUserConfig().i0 = jpdVar3.set.short_name;
                                    ut6Var5.getUserConfig().m0 = System.currentTimeMillis();
                                    ut6Var5.getUserConfig().u(false);
                                    ut6Var5.v1(ut6Var5.getUserConfig().i0, false, jpdVar3, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar4 = (jpd) tLObject2;
                                    ut6 ut6Var6 = ut6Var;
                                    ut6Var6.getUserConfig().f0 = jpdVar4.set.short_name;
                                    ut6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    ut6Var6.getUserConfig().u(false);
                                    ut6Var6.v1(ut6Var6.getUserConfig().f0, false, jpdVar4, false, (int) (System.currentTimeMillis() / 1000));
                                    ut6Var6.getNotificationCenter().k(jq7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 8:
                if (tLObject != null) {
                    pm.h3(new tq6(ut6Var, (jpd) tLObject, b2));
                    break;
                }
                break;
            default:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof kkd) {
                    ut6Var.z1((kkd) tLObject, currentTimeMillis, false);
                    break;
                }
                break;
        }
    }
}
