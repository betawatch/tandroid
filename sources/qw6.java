// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class qw6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz6 b;

    public /* synthetic */ qw6(uz6 uz6Var, byte b) {
        this.a = b;
        this.b = uz6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() { // from class: xx6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        uz6 uz6Var2 = uz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var3 = uz6Var;
                                    uz6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    uz6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    uz6Var3.getUserConfig().u(false);
                                    uz6Var3.v1(uz6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (uz6Var3.currentAccount == znc.t0) {
                                            uz6Var3.o1(gu5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    uz6Var2.getMessagesStorage().a.b(new tw6(uz6Var2, (byte) 13));
                                    uz6Var2.g0[0].clear();
                                    xw7.f(uz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var4 = uz6Var;
                                    uz6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    uz6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    uz6Var4.getUserConfig().u(false);
                                    uz6Var4.v1(uz6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var4.getNotificationCenter().k(xw7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    uz6Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    uz6Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var5 = uz6Var;
                                    uz6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    uz6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    uz6Var5.getUserConfig().u(false);
                                    uz6Var5.v1(uz6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var5.getNotificationCenter().k(xw7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var6 = uz6Var;
                                    uz6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    uz6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    uz6Var6.getUserConfig().u(false);
                                    uz6Var6.v1(uz6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tL_error == null) {
                    uz6Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new tw6(uz6Var, (byte) 12));
                    break;
                } else {
                    bm.g3(new tw6(uz6Var, (byte) 11));
                    break;
                }
            case 2:
                final byte b3 = 1;
                bm.g3(new Runnable() { // from class: xx6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        uz6 uz6Var2 = uz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var3 = uz6Var;
                                    uz6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    uz6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    uz6Var3.getUserConfig().u(false);
                                    uz6Var3.v1(uz6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (uz6Var3.currentAccount == znc.t0) {
                                            uz6Var3.o1(gu5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    uz6Var2.getMessagesStorage().a.b(new tw6(uz6Var2, (byte) 13));
                                    uz6Var2.g0[0].clear();
                                    xw7.f(uz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var4 = uz6Var;
                                    uz6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    uz6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    uz6Var4.getUserConfig().u(false);
                                    uz6Var4.v1(uz6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var4.getNotificationCenter().k(xw7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    uz6Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    uz6Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var5 = uz6Var;
                                    uz6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    uz6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    uz6Var5.getUserConfig().u(false);
                                    uz6Var5.v1(uz6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var5.getNotificationCenter().k(xw7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var6 = uz6Var;
                                    uz6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    uz6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    uz6Var6.getUserConfig().u(false);
                                    uz6Var6.v1(uz6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                bm.g3(new lz6((Object) uz6Var, (Object) tL_error, (Object) tLObject, b2));
                break;
            case 4:
                final byte b4 = 3;
                bm.g3(new Runnable() { // from class: xx6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        uz6 uz6Var2 = uz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var3 = uz6Var;
                                    uz6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    uz6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    uz6Var3.getUserConfig().u(false);
                                    uz6Var3.v1(uz6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (uz6Var3.currentAccount == znc.t0) {
                                            uz6Var3.o1(gu5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    uz6Var2.getMessagesStorage().a.b(new tw6(uz6Var2, (byte) 13));
                                    uz6Var2.g0[0].clear();
                                    xw7.f(uz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var4 = uz6Var;
                                    uz6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    uz6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    uz6Var4.getUserConfig().u(false);
                                    uz6Var4.v1(uz6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var4.getNotificationCenter().k(xw7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    uz6Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    uz6Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var5 = uz6Var;
                                    uz6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    uz6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    uz6Var5.getUserConfig().u(false);
                                    uz6Var5.v1(uz6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var5.getNotificationCenter().k(xw7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var6 = uz6Var;
                                    uz6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    uz6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    uz6Var6.getUserConfig().u(false);
                                    uz6Var6.v1(uz6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 5:
                final byte b5 = 2;
                bm.g3(new Runnable() { // from class: xx6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b5;
                        uz6 uz6Var2 = uz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var3 = uz6Var;
                                    uz6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    uz6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    uz6Var3.getUserConfig().u(false);
                                    uz6Var3.v1(uz6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (uz6Var3.currentAccount == znc.t0) {
                                            uz6Var3.o1(gu5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    uz6Var2.getMessagesStorage().a.b(new tw6(uz6Var2, (byte) 13));
                                    uz6Var2.g0[0].clear();
                                    xw7.f(uz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var4 = uz6Var;
                                    uz6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    uz6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    uz6Var4.getUserConfig().u(false);
                                    uz6Var4.v1(uz6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var4.getNotificationCenter().k(xw7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    uz6Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    uz6Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var5 = uz6Var;
                                    uz6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    uz6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    uz6Var5.getUserConfig().u(false);
                                    uz6Var5.v1(uz6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var5.getNotificationCenter().k(xw7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var6 = uz6Var;
                                    uz6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    uz6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    uz6Var6.getUserConfig().u(false);
                                    uz6Var6.v1(uz6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 6:
                final byte b6 = 5;
                bm.g3(new Runnable() { // from class: xx6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        uz6 uz6Var2 = uz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var3 = uz6Var;
                                    uz6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    uz6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    uz6Var3.getUserConfig().u(false);
                                    uz6Var3.v1(uz6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (uz6Var3.currentAccount == znc.t0) {
                                            uz6Var3.o1(gu5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    uz6Var2.getMessagesStorage().a.b(new tw6(uz6Var2, (byte) 13));
                                    uz6Var2.g0[0].clear();
                                    xw7.f(uz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var4 = uz6Var;
                                    uz6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    uz6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    uz6Var4.getUserConfig().u(false);
                                    uz6Var4.v1(uz6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var4.getNotificationCenter().k(xw7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    uz6Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    uz6Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var5 = uz6Var;
                                    uz6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    uz6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    uz6Var5.getUserConfig().u(false);
                                    uz6Var5.v1(uz6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var5.getNotificationCenter().k(xw7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var6 = uz6Var;
                                    uz6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    uz6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    uz6Var6.getUserConfig().u(false);
                                    uz6Var6.v1(uz6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 7:
                if (tLObject != null) {
                    bm.g3(new pw6(uz6Var, (TLRPC.TL_messages_stickerSet) tLObject, b2));
                    break;
                }
                break;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    uz6Var.z1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    break;
                }
                break;
            default:
                final byte b7 = 4;
                bm.g3(new Runnable() { // from class: xx6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b7;
                        uz6 uz6Var2 = uz6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var3 = uz6Var;
                                    uz6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    uz6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    uz6Var3.getUserConfig().u(false);
                                    uz6Var3.v1(uz6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (uz6Var3.currentAccount == znc.t0) {
                                            uz6Var3.o1(gu5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    uz6Var2.getMessagesStorage().a.b(new tw6(uz6Var2, (byte) 13));
                                    uz6Var2.g0[0].clear();
                                    xw7.f(uz6Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var4 = uz6Var;
                                    uz6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    uz6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    uz6Var4.getUserConfig().u(false);
                                    uz6Var4.v1(uz6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var4.getNotificationCenter().k(xw7.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    uz6Var2.A1(0, currentTimeMillis2, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    uz6Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var5 = uz6Var;
                                    uz6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    uz6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    uz6Var5.getUserConfig().u(false);
                                    uz6Var5.v1(uz6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    uz6Var5.getNotificationCenter().k(xw7.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    uz6 uz6Var6 = uz6Var;
                                    uz6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    uz6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    uz6Var6.getUserConfig().u(false);
                                    uz6Var6.v1(uz6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
