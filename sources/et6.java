// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class et6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw6 b;

    public /* synthetic */ et6(iw6 iw6Var, byte b) {
        this.a = b;
        this.b = iw6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 4;
        final byte b3 = 0;
        final iw6 iw6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() { // from class: ou6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        iw6 iw6Var2 = iw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b4) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var3 = iw6Var;
                                    iw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    iw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    iw6Var3.getUserConfig().u(false);
                                    iw6Var3.u1(iw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (iw6Var3.currentAccount == ygc.t0) {
                                            iw6Var3.n1(er5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    iw6Var2.getMessagesStorage().a.b(new ht6(iw6Var2, (byte) 13));
                                    iw6Var2.g0[0].clear();
                                    es7.f(iw6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var4 = iw6Var;
                                    iw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    iw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    iw6Var4.getUserConfig().u(false);
                                    iw6Var4.u1(iw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    iw6Var4.getNotificationCenter().k(es7.X2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    iw6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    iw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var5 = iw6Var;
                                    iw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    iw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    iw6Var5.getUserConfig().u(false);
                                    iw6Var5.u1(iw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    iw6Var5.getNotificationCenter().k(es7.Y2, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var6 = iw6Var;
                                    iw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    iw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    iw6Var6.getUserConfig().u(false);
                                    iw6Var6.u1(iw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tL_error == null) {
                    iw6Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new ht6(iw6Var, (byte) 12));
                    break;
                } else {
                    pl.e3(new ht6(iw6Var, (byte) 11));
                    break;
                }
            case 2:
                final byte b4 = 1;
                pl.e3(new Runnable() { // from class: ou6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        iw6 iw6Var2 = iw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var3 = iw6Var;
                                    iw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    iw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    iw6Var3.getUserConfig().u(false);
                                    iw6Var3.u1(iw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (iw6Var3.currentAccount == ygc.t0) {
                                            iw6Var3.n1(er5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    iw6Var2.getMessagesStorage().a.b(new ht6(iw6Var2, (byte) 13));
                                    iw6Var2.g0[0].clear();
                                    es7.f(iw6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var4 = iw6Var;
                                    iw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    iw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    iw6Var4.getUserConfig().u(false);
                                    iw6Var4.u1(iw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    iw6Var4.getNotificationCenter().k(es7.X2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    iw6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    iw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var5 = iw6Var;
                                    iw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    iw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    iw6Var5.getUserConfig().u(false);
                                    iw6Var5.u1(iw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    iw6Var5.getNotificationCenter().k(es7.Y2, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var6 = iw6Var;
                                    iw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    iw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    iw6Var6.getUserConfig().u(false);
                                    iw6Var6.u1(iw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                pl.e3(new bw6(iw6Var, tL_error, tLObject, b3));
                break;
            case 4:
                final byte b5 = 3;
                pl.e3(new Runnable() { // from class: ou6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        iw6 iw6Var2 = iw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var3 = iw6Var;
                                    iw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    iw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    iw6Var3.getUserConfig().u(false);
                                    iw6Var3.u1(iw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (iw6Var3.currentAccount == ygc.t0) {
                                            iw6Var3.n1(er5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    iw6Var2.getMessagesStorage().a.b(new ht6(iw6Var2, (byte) 13));
                                    iw6Var2.g0[0].clear();
                                    es7.f(iw6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var4 = iw6Var;
                                    iw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    iw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    iw6Var4.getUserConfig().u(false);
                                    iw6Var4.u1(iw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    iw6Var4.getNotificationCenter().k(es7.X2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    iw6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    iw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var5 = iw6Var;
                                    iw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    iw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    iw6Var5.getUserConfig().u(false);
                                    iw6Var5.u1(iw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    iw6Var5.getNotificationCenter().k(es7.Y2, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var6 = iw6Var;
                                    iw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    iw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    iw6Var6.getUserConfig().u(false);
                                    iw6Var6.u1(iw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 5:
                final byte b6 = 2;
                pl.e3(new Runnable() { // from class: ou6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        iw6 iw6Var2 = iw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var3 = iw6Var;
                                    iw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    iw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    iw6Var3.getUserConfig().u(false);
                                    iw6Var3.u1(iw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (iw6Var3.currentAccount == ygc.t0) {
                                            iw6Var3.n1(er5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    iw6Var2.getMessagesStorage().a.b(new ht6(iw6Var2, (byte) 13));
                                    iw6Var2.g0[0].clear();
                                    es7.f(iw6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var4 = iw6Var;
                                    iw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    iw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    iw6Var4.getUserConfig().u(false);
                                    iw6Var4.u1(iw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    iw6Var4.getNotificationCenter().k(es7.X2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    iw6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    iw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var5 = iw6Var;
                                    iw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    iw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    iw6Var5.getUserConfig().u(false);
                                    iw6Var5.u1(iw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    iw6Var5.getNotificationCenter().k(es7.Y2, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var6 = iw6Var;
                                    iw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    iw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    iw6Var6.getUserConfig().u(false);
                                    iw6Var6.u1(iw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 6:
                final byte b7 = 5;
                pl.e3(new Runnable() { // from class: ou6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b7;
                        iw6 iw6Var2 = iw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var3 = iw6Var;
                                    iw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    iw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    iw6Var3.getUserConfig().u(false);
                                    iw6Var3.u1(iw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (iw6Var3.currentAccount == ygc.t0) {
                                            iw6Var3.n1(er5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    iw6Var2.getMessagesStorage().a.b(new ht6(iw6Var2, (byte) 13));
                                    iw6Var2.g0[0].clear();
                                    es7.f(iw6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var4 = iw6Var;
                                    iw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    iw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    iw6Var4.getUserConfig().u(false);
                                    iw6Var4.u1(iw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    iw6Var4.getNotificationCenter().k(es7.X2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    iw6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    iw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var5 = iw6Var;
                                    iw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    iw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    iw6Var5.getUserConfig().u(false);
                                    iw6Var5.u1(iw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    iw6Var5.getNotificationCenter().k(es7.Y2, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var6 = iw6Var;
                                    iw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    iw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    iw6Var6.getUserConfig().u(false);
                                    iw6Var6.u1(iw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 7:
                if (tLObject != null) {
                    pl.e3(new lt6(iw6Var, (TLRPC.TL_messages_stickerSet) tLObject, b2));
                    break;
                }
                break;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    iw6Var.y1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    break;
                }
                break;
            default:
                pl.e3(new Runnable() { // from class: ou6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        iw6 iw6Var2 = iw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var3 = iw6Var;
                                    iw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    iw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    iw6Var3.getUserConfig().u(false);
                                    iw6Var3.u1(iw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (iw6Var3.currentAccount == ygc.t0) {
                                            iw6Var3.n1(er5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    iw6Var2.getMessagesStorage().a.b(new ht6(iw6Var2, (byte) 13));
                                    iw6Var2.g0[0].clear();
                                    es7.f(iw6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var4 = iw6Var;
                                    iw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    iw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    iw6Var4.getUserConfig().u(false);
                                    iw6Var4.u1(iw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    iw6Var4.getNotificationCenter().k(es7.X2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    iw6Var2.z1(0, currentTimeMillis2, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    iw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var5 = iw6Var;
                                    iw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    iw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    iw6Var5.getUserConfig().u(false);
                                    iw6Var5.u1(iw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    iw6Var5.getNotificationCenter().k(es7.Y2, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    iw6 iw6Var6 = iw6Var;
                                    iw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    iw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    iw6Var6.getUserConfig().u(false);
                                    iw6Var6.u1(iw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
