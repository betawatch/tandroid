// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mv6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy6 b;

    public /* synthetic */ mv6(qy6 qy6Var, byte b) {
        this.a = b;
        this.b = qy6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 4;
        final byte b3 = 0;
        final qy6 qy6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: ww6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        qy6 qy6Var2 = qy6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b4) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var3 = qy6Var;
                                    qy6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    qy6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    qy6Var3.getUserConfig().u(false);
                                    qy6Var3.u1(qy6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (qy6Var3.currentAccount == glc.t0) {
                                            qy6Var3.n1(tt5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    qy6Var2.getMessagesStorage().a.b(new pv6(qy6Var2, (byte) 13));
                                    qy6Var2.g0[0].clear();
                                    sv7.f(qy6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var4 = qy6Var;
                                    qy6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    qy6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    qy6Var4.getUserConfig().u(false);
                                    qy6Var4.u1(qy6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    qy6Var4.getNotificationCenter().k(sv7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    qy6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    qy6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var5 = qy6Var;
                                    qy6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    qy6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    qy6Var5.getUserConfig().u(false);
                                    qy6Var5.u1(qy6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    qy6Var5.getNotificationCenter().k(sv7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var6 = qy6Var;
                                    qy6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    qy6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    qy6Var6.getUserConfig().u(false);
                                    qy6Var6.u1(qy6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tL_error == null) {
                    qy6Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new pv6(qy6Var, (byte) 12));
                    break;
                } else {
                    bm.f3(new pv6(qy6Var, (byte) 11));
                    break;
                }
            case 2:
                final byte b4 = 1;
                bm.f3(new Runnable() { // from class: ww6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        qy6 qy6Var2 = qy6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var3 = qy6Var;
                                    qy6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    qy6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    qy6Var3.getUserConfig().u(false);
                                    qy6Var3.u1(qy6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (qy6Var3.currentAccount == glc.t0) {
                                            qy6Var3.n1(tt5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    qy6Var2.getMessagesStorage().a.b(new pv6(qy6Var2, (byte) 13));
                                    qy6Var2.g0[0].clear();
                                    sv7.f(qy6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var4 = qy6Var;
                                    qy6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    qy6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    qy6Var4.getUserConfig().u(false);
                                    qy6Var4.u1(qy6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    qy6Var4.getNotificationCenter().k(sv7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    qy6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    qy6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var5 = qy6Var;
                                    qy6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    qy6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    qy6Var5.getUserConfig().u(false);
                                    qy6Var5.u1(qy6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    qy6Var5.getNotificationCenter().k(sv7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var6 = qy6Var;
                                    qy6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    qy6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    qy6Var6.getUserConfig().u(false);
                                    qy6Var6.u1(qy6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                bm.f3(new jy6(qy6Var, tL_error, tLObject, b3));
                break;
            case 4:
                final byte b5 = 3;
                bm.f3(new Runnable() { // from class: ww6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        qy6 qy6Var2 = qy6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var3 = qy6Var;
                                    qy6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    qy6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    qy6Var3.getUserConfig().u(false);
                                    qy6Var3.u1(qy6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (qy6Var3.currentAccount == glc.t0) {
                                            qy6Var3.n1(tt5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    qy6Var2.getMessagesStorage().a.b(new pv6(qy6Var2, (byte) 13));
                                    qy6Var2.g0[0].clear();
                                    sv7.f(qy6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var4 = qy6Var;
                                    qy6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    qy6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    qy6Var4.getUserConfig().u(false);
                                    qy6Var4.u1(qy6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    qy6Var4.getNotificationCenter().k(sv7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    qy6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    qy6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var5 = qy6Var;
                                    qy6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    qy6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    qy6Var5.getUserConfig().u(false);
                                    qy6Var5.u1(qy6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    qy6Var5.getNotificationCenter().k(sv7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var6 = qy6Var;
                                    qy6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    qy6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    qy6Var6.getUserConfig().u(false);
                                    qy6Var6.u1(qy6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 5:
                final byte b6 = 2;
                bm.f3(new Runnable() { // from class: ww6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        qy6 qy6Var2 = qy6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var3 = qy6Var;
                                    qy6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    qy6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    qy6Var3.getUserConfig().u(false);
                                    qy6Var3.u1(qy6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (qy6Var3.currentAccount == glc.t0) {
                                            qy6Var3.n1(tt5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    qy6Var2.getMessagesStorage().a.b(new pv6(qy6Var2, (byte) 13));
                                    qy6Var2.g0[0].clear();
                                    sv7.f(qy6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var4 = qy6Var;
                                    qy6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    qy6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    qy6Var4.getUserConfig().u(false);
                                    qy6Var4.u1(qy6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    qy6Var4.getNotificationCenter().k(sv7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    qy6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    qy6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var5 = qy6Var;
                                    qy6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    qy6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    qy6Var5.getUserConfig().u(false);
                                    qy6Var5.u1(qy6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    qy6Var5.getNotificationCenter().k(sv7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var6 = qy6Var;
                                    qy6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    qy6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    qy6Var6.getUserConfig().u(false);
                                    qy6Var6.u1(qy6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 6:
                final byte b7 = 5;
                bm.f3(new Runnable() { // from class: ww6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b7;
                        qy6 qy6Var2 = qy6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var3 = qy6Var;
                                    qy6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    qy6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    qy6Var3.getUserConfig().u(false);
                                    qy6Var3.u1(qy6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (qy6Var3.currentAccount == glc.t0) {
                                            qy6Var3.n1(tt5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    qy6Var2.getMessagesStorage().a.b(new pv6(qy6Var2, (byte) 13));
                                    qy6Var2.g0[0].clear();
                                    sv7.f(qy6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var4 = qy6Var;
                                    qy6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    qy6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    qy6Var4.getUserConfig().u(false);
                                    qy6Var4.u1(qy6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    qy6Var4.getNotificationCenter().k(sv7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    qy6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    qy6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var5 = qy6Var;
                                    qy6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    qy6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    qy6Var5.getUserConfig().u(false);
                                    qy6Var5.u1(qy6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    qy6Var5.getNotificationCenter().k(sv7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var6 = qy6Var;
                                    qy6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    qy6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    qy6Var6.getUserConfig().u(false);
                                    qy6Var6.u1(qy6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 7:
                if (tLObject != null) {
                    bm.f3(new tv6(qy6Var, (TLRPC.TL_messages_stickerSet) tLObject, b2));
                    break;
                }
                break;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    qy6Var.y1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    break;
                }
                break;
            default:
                bm.f3(new Runnable() { // from class: ww6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        qy6 qy6Var2 = qy6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var3 = qy6Var;
                                    qy6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    qy6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    qy6Var3.getUserConfig().u(false);
                                    qy6Var3.u1(qy6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (qy6Var3.currentAccount == glc.t0) {
                                            qy6Var3.n1(tt5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    qy6Var2.getMessagesStorage().a.b(new pv6(qy6Var2, (byte) 13));
                                    qy6Var2.g0[0].clear();
                                    sv7.f(qy6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var4 = qy6Var;
                                    qy6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    qy6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    qy6Var4.getUserConfig().u(false);
                                    qy6Var4.u1(qy6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    qy6Var4.getNotificationCenter().k(sv7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    qy6Var2.z1(0, currentTimeMillis2, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    qy6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var5 = qy6Var;
                                    qy6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    qy6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    qy6Var5.getUserConfig().u(false);
                                    qy6Var5.u1(qy6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    qy6Var5.getNotificationCenter().k(sv7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    qy6 qy6Var6 = qy6Var;
                                    qy6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    qy6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    qy6Var6.getUserConfig().u(false);
                                    qy6Var6.u1(qy6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
