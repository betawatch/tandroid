// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ut6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yw6 b;

    public /* synthetic */ ut6(yw6 yw6Var, byte b) {
        this.a = b;
        this.b = yw6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 4;
        final byte b3 = 0;
        final yw6 yw6Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() { // from class: ev6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        yw6 yw6Var2 = yw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b4) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var3 = yw6Var;
                                    yw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    yw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    yw6Var3.getUserConfig().u(false);
                                    yw6Var3.u1(yw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (yw6Var3.currentAccount == uic.t0) {
                                            yw6Var3.n1(sr5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    yw6Var2.getMessagesStorage().a.b(new xt6(yw6Var2, (byte) 13));
                                    yw6Var2.g0[0].clear();
                                    yt7.f(yw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var4 = yw6Var;
                                    yw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    yw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    yw6Var4.getUserConfig().u(false);
                                    yw6Var4.u1(yw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var4.getNotificationCenter().k(yt7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    yw6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    yw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var5 = yw6Var;
                                    yw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    yw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    yw6Var5.getUserConfig().u(false);
                                    yw6Var5.u1(yw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var5.getNotificationCenter().k(yt7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var6 = yw6Var;
                                    yw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    yw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    yw6Var6.getUserConfig().u(false);
                                    yw6Var6.u1(yw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tL_error == null) {
                    yw6Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new xt6(yw6Var, (byte) 12));
                    break;
                } else {
                    ul.e3(new xt6(yw6Var, (byte) 11));
                    break;
                }
            case 2:
                final byte b4 = 1;
                ul.e3(new Runnable() { // from class: ev6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        yw6 yw6Var2 = yw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var3 = yw6Var;
                                    yw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    yw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    yw6Var3.getUserConfig().u(false);
                                    yw6Var3.u1(yw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (yw6Var3.currentAccount == uic.t0) {
                                            yw6Var3.n1(sr5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    yw6Var2.getMessagesStorage().a.b(new xt6(yw6Var2, (byte) 13));
                                    yw6Var2.g0[0].clear();
                                    yt7.f(yw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var4 = yw6Var;
                                    yw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    yw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    yw6Var4.getUserConfig().u(false);
                                    yw6Var4.u1(yw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var4.getNotificationCenter().k(yt7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    yw6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    yw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var5 = yw6Var;
                                    yw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    yw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    yw6Var5.getUserConfig().u(false);
                                    yw6Var5.u1(yw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var5.getNotificationCenter().k(yt7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var6 = yw6Var;
                                    yw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    yw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    yw6Var6.getUserConfig().u(false);
                                    yw6Var6.u1(yw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                ul.e3(new rw6((Object) yw6Var, (Object) tL_error, (Object) tLObject, b3));
                break;
            case 4:
                final byte b5 = 3;
                ul.e3(new Runnable() { // from class: ev6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        yw6 yw6Var2 = yw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var3 = yw6Var;
                                    yw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    yw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    yw6Var3.getUserConfig().u(false);
                                    yw6Var3.u1(yw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (yw6Var3.currentAccount == uic.t0) {
                                            yw6Var3.n1(sr5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    yw6Var2.getMessagesStorage().a.b(new xt6(yw6Var2, (byte) 13));
                                    yw6Var2.g0[0].clear();
                                    yt7.f(yw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var4 = yw6Var;
                                    yw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    yw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    yw6Var4.getUserConfig().u(false);
                                    yw6Var4.u1(yw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var4.getNotificationCenter().k(yt7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    yw6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    yw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var5 = yw6Var;
                                    yw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    yw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    yw6Var5.getUserConfig().u(false);
                                    yw6Var5.u1(yw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var5.getNotificationCenter().k(yt7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var6 = yw6Var;
                                    yw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    yw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    yw6Var6.getUserConfig().u(false);
                                    yw6Var6.u1(yw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 5:
                final byte b6 = 2;
                ul.e3(new Runnable() { // from class: ev6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        yw6 yw6Var2 = yw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var3 = yw6Var;
                                    yw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    yw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    yw6Var3.getUserConfig().u(false);
                                    yw6Var3.u1(yw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (yw6Var3.currentAccount == uic.t0) {
                                            yw6Var3.n1(sr5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    yw6Var2.getMessagesStorage().a.b(new xt6(yw6Var2, (byte) 13));
                                    yw6Var2.g0[0].clear();
                                    yt7.f(yw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var4 = yw6Var;
                                    yw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    yw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    yw6Var4.getUserConfig().u(false);
                                    yw6Var4.u1(yw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var4.getNotificationCenter().k(yt7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    yw6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    yw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var5 = yw6Var;
                                    yw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    yw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    yw6Var5.getUserConfig().u(false);
                                    yw6Var5.u1(yw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var5.getNotificationCenter().k(yt7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var6 = yw6Var;
                                    yw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    yw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    yw6Var6.getUserConfig().u(false);
                                    yw6Var6.u1(yw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 6:
                final byte b7 = 5;
                ul.e3(new Runnable() { // from class: ev6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b7;
                        yw6 yw6Var2 = yw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var3 = yw6Var;
                                    yw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    yw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    yw6Var3.getUserConfig().u(false);
                                    yw6Var3.u1(yw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (yw6Var3.currentAccount == uic.t0) {
                                            yw6Var3.n1(sr5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    yw6Var2.getMessagesStorage().a.b(new xt6(yw6Var2, (byte) 13));
                                    yw6Var2.g0[0].clear();
                                    yt7.f(yw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var4 = yw6Var;
                                    yw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    yw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    yw6Var4.getUserConfig().u(false);
                                    yw6Var4.u1(yw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var4.getNotificationCenter().k(yt7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    yw6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    yw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var5 = yw6Var;
                                    yw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    yw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    yw6Var5.getUserConfig().u(false);
                                    yw6Var5.u1(yw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var5.getNotificationCenter().k(yt7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var6 = yw6Var;
                                    yw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    yw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    yw6Var6.getUserConfig().u(false);
                                    yw6Var6.u1(yw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 7:
                if (tLObject != null) {
                    ul.e3(new bu6(yw6Var, (TLRPC.TL_messages_stickerSet) tLObject, b2));
                    break;
                }
                break;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    yw6Var.y1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    break;
                }
                break;
            default:
                ul.e3(new Runnable() { // from class: ev6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        yw6 yw6Var2 = yw6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var3 = yw6Var;
                                    yw6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    yw6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    yw6Var3.getUserConfig().u(false);
                                    yw6Var3.u1(yw6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (yw6Var3.currentAccount == uic.t0) {
                                            yw6Var3.n1(sr5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    yw6Var2.getMessagesStorage().a.b(new xt6(yw6Var2, (byte) 13));
                                    yw6Var2.g0[0].clear();
                                    yt7.f(yw6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var4 = yw6Var;
                                    yw6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    yw6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    yw6Var4.getUserConfig().u(false);
                                    yw6Var4.u1(yw6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var4.getNotificationCenter().k(yt7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    yw6Var2.z1(0, currentTimeMillis2, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    yw6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var5 = yw6Var;
                                    yw6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    yw6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    yw6Var5.getUserConfig().u(false);
                                    yw6Var5.u1(yw6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    yw6Var5.getNotificationCenter().k(yt7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    yw6 yw6Var6 = yw6Var;
                                    yw6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    yw6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    yw6Var6.getUserConfig().u(false);
                                    yw6Var6.u1(yw6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
