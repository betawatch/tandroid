// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class nu6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx6 b;

    public /* synthetic */ nu6(rx6 rx6Var, byte b) {
        this.a = b;
        this.b = rx6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 4;
        final byte b3 = 0;
        final rx6 rx6Var = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() { // from class: xv6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        rx6 rx6Var2 = rx6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b4) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var3 = rx6Var;
                                    rx6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    rx6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    rx6Var3.getUserConfig().u(false);
                                    rx6Var3.u1(rx6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (rx6Var3.currentAccount == djc.t0) {
                                            rx6Var3.n1(vs5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    rx6Var2.getMessagesStorage().a.b(new qu6(rx6Var2, (byte) 13));
                                    rx6Var2.g0[0].clear();
                                    ru7.f(rx6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var4 = rx6Var;
                                    rx6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    rx6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    rx6Var4.getUserConfig().u(false);
                                    rx6Var4.u1(rx6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    rx6Var4.getNotificationCenter().k(ru7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    rx6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    rx6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var5 = rx6Var;
                                    rx6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    rx6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    rx6Var5.getUserConfig().u(false);
                                    rx6Var5.u1(rx6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    rx6Var5.getNotificationCenter().k(ru7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var6 = rx6Var;
                                    rx6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    rx6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    rx6Var6.getUserConfig().u(false);
                                    rx6Var6.u1(rx6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tL_error == null) {
                    rx6Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    am.f3(new qu6(rx6Var, (byte) 12));
                    break;
                } else {
                    am.f3(new qu6(rx6Var, (byte) 11));
                    break;
                }
            case 2:
                final byte b4 = 1;
                am.f3(new Runnable() { // from class: xv6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        rx6 rx6Var2 = rx6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var3 = rx6Var;
                                    rx6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    rx6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    rx6Var3.getUserConfig().u(false);
                                    rx6Var3.u1(rx6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (rx6Var3.currentAccount == djc.t0) {
                                            rx6Var3.n1(vs5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    rx6Var2.getMessagesStorage().a.b(new qu6(rx6Var2, (byte) 13));
                                    rx6Var2.g0[0].clear();
                                    ru7.f(rx6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var4 = rx6Var;
                                    rx6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    rx6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    rx6Var4.getUserConfig().u(false);
                                    rx6Var4.u1(rx6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    rx6Var4.getNotificationCenter().k(ru7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    rx6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    rx6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var5 = rx6Var;
                                    rx6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    rx6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    rx6Var5.getUserConfig().u(false);
                                    rx6Var5.u1(rx6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    rx6Var5.getNotificationCenter().k(ru7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var6 = rx6Var;
                                    rx6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    rx6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    rx6Var6.getUserConfig().u(false);
                                    rx6Var6.u1(rx6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                am.f3(new kx6(rx6Var, tL_error, tLObject, b3));
                break;
            case 4:
                final byte b5 = 3;
                am.f3(new Runnable() { // from class: xv6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        rx6 rx6Var2 = rx6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var3 = rx6Var;
                                    rx6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    rx6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    rx6Var3.getUserConfig().u(false);
                                    rx6Var3.u1(rx6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (rx6Var3.currentAccount == djc.t0) {
                                            rx6Var3.n1(vs5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    rx6Var2.getMessagesStorage().a.b(new qu6(rx6Var2, (byte) 13));
                                    rx6Var2.g0[0].clear();
                                    ru7.f(rx6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var4 = rx6Var;
                                    rx6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    rx6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    rx6Var4.getUserConfig().u(false);
                                    rx6Var4.u1(rx6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    rx6Var4.getNotificationCenter().k(ru7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    rx6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    rx6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var5 = rx6Var;
                                    rx6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    rx6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    rx6Var5.getUserConfig().u(false);
                                    rx6Var5.u1(rx6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    rx6Var5.getNotificationCenter().k(ru7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var6 = rx6Var;
                                    rx6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    rx6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    rx6Var6.getUserConfig().u(false);
                                    rx6Var6.u1(rx6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 5:
                final byte b6 = 2;
                am.f3(new Runnable() { // from class: xv6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        rx6 rx6Var2 = rx6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var3 = rx6Var;
                                    rx6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    rx6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    rx6Var3.getUserConfig().u(false);
                                    rx6Var3.u1(rx6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (rx6Var3.currentAccount == djc.t0) {
                                            rx6Var3.n1(vs5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    rx6Var2.getMessagesStorage().a.b(new qu6(rx6Var2, (byte) 13));
                                    rx6Var2.g0[0].clear();
                                    ru7.f(rx6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var4 = rx6Var;
                                    rx6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    rx6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    rx6Var4.getUserConfig().u(false);
                                    rx6Var4.u1(rx6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    rx6Var4.getNotificationCenter().k(ru7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    rx6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    rx6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var5 = rx6Var;
                                    rx6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    rx6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    rx6Var5.getUserConfig().u(false);
                                    rx6Var5.u1(rx6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    rx6Var5.getNotificationCenter().k(ru7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var6 = rx6Var;
                                    rx6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    rx6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    rx6Var6.getUserConfig().u(false);
                                    rx6Var6.u1(rx6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 6:
                final byte b7 = 5;
                am.f3(new Runnable() { // from class: xv6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b7;
                        rx6 rx6Var2 = rx6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var3 = rx6Var;
                                    rx6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    rx6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    rx6Var3.getUserConfig().u(false);
                                    rx6Var3.u1(rx6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (rx6Var3.currentAccount == djc.t0) {
                                            rx6Var3.n1(vs5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    rx6Var2.getMessagesStorage().a.b(new qu6(rx6Var2, (byte) 13));
                                    rx6Var2.g0[0].clear();
                                    ru7.f(rx6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var4 = rx6Var;
                                    rx6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    rx6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    rx6Var4.getUserConfig().u(false);
                                    rx6Var4.u1(rx6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    rx6Var4.getNotificationCenter().k(ru7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    rx6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    rx6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var5 = rx6Var;
                                    rx6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    rx6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    rx6Var5.getUserConfig().u(false);
                                    rx6Var5.u1(rx6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    rx6Var5.getNotificationCenter().k(ru7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var6 = rx6Var;
                                    rx6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    rx6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    rx6Var6.getUserConfig().u(false);
                                    rx6Var6.u1(rx6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 7:
                if (tLObject != null) {
                    am.f3(new uu6(rx6Var, (TLRPC.TL_messages_stickerSet) tLObject, b2));
                    break;
                }
                break;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    rx6Var.y1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    break;
                }
                break;
            default:
                am.f3(new Runnable() { // from class: xv6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        rx6 rx6Var2 = rx6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var3 = rx6Var;
                                    rx6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    rx6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    rx6Var3.getUserConfig().u(false);
                                    rx6Var3.u1(rx6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (rx6Var3.currentAccount == djc.t0) {
                                            rx6Var3.n1(vs5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    rx6Var2.getMessagesStorage().a.b(new qu6(rx6Var2, (byte) 13));
                                    rx6Var2.g0[0].clear();
                                    ru7.f(rx6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var4 = rx6Var;
                                    rx6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    rx6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    rx6Var4.getUserConfig().u(false);
                                    rx6Var4.u1(rx6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    rx6Var4.getNotificationCenter().k(ru7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    rx6Var2.z1(0, currentTimeMillis2, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    rx6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var5 = rx6Var;
                                    rx6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    rx6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    rx6Var5.getUserConfig().u(false);
                                    rx6Var5.u1(rx6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    rx6Var5.getNotificationCenter().k(ru7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    rx6 rx6Var6 = rx6Var;
                                    rx6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    rx6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    rx6Var6.getUserConfig().u(false);
                                    rx6Var6.u1(rx6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
