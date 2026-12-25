// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class f27 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i57 b;

    public /* synthetic */ f27(i57 i57Var, byte b) {
        this.a = b;
        this.b = i57Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final i57 i57Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() { // from class: l37
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        i57 i57Var2 = i57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var3 = i57Var;
                                    i57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    i57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    i57Var3.getUserConfig().u(false);
                                    i57Var3.v1(i57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (i57Var3.currentAccount == yuc.w0) {
                                            i57Var3.o1(tz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    i57Var2.getMessagesStorage().a.b(new i27(i57Var2, (byte) 13));
                                    i57Var2.j0[0].clear();
                                    v28.f(i57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var4 = i57Var;
                                    i57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    i57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    i57Var4.getUserConfig().u(false);
                                    i57Var4.v1(i57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var4.getNotificationCenter().k(v28.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    i57Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    i57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var5 = i57Var;
                                    i57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    i57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    i57Var5.getUserConfig().u(false);
                                    i57Var5.v1(i57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var5.getNotificationCenter().k(v28.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var6 = i57Var;
                                    i57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    i57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    i57Var6.getUserConfig().u(false);
                                    i57Var6.v1(i57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tL_error == null) {
                    i57Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new i27(i57Var, (byte) 12));
                    break;
                } else {
                    cn.g3(new i27(i57Var, (byte) 11));
                    break;
                }
            case 2:
                final byte b3 = 1;
                cn.g3(new Runnable() { // from class: l37
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        i57 i57Var2 = i57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var3 = i57Var;
                                    i57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    i57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    i57Var3.getUserConfig().u(false);
                                    i57Var3.v1(i57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (i57Var3.currentAccount == yuc.w0) {
                                            i57Var3.o1(tz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    i57Var2.getMessagesStorage().a.b(new i27(i57Var2, (byte) 13));
                                    i57Var2.j0[0].clear();
                                    v28.f(i57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var4 = i57Var;
                                    i57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    i57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    i57Var4.getUserConfig().u(false);
                                    i57Var4.v1(i57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var4.getNotificationCenter().k(v28.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    i57Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    i57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var5 = i57Var;
                                    i57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    i57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    i57Var5.getUserConfig().u(false);
                                    i57Var5.v1(i57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var5.getNotificationCenter().k(v28.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var6 = i57Var;
                                    i57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    i57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    i57Var6.getUserConfig().u(false);
                                    i57Var6.v1(i57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                cn.g3(new z47((Object) i57Var, (Object) tL_error, (Object) tLObject, b2));
                break;
            case 4:
                final byte b4 = 3;
                cn.g3(new Runnable() { // from class: l37
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        i57 i57Var2 = i57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var3 = i57Var;
                                    i57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    i57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    i57Var3.getUserConfig().u(false);
                                    i57Var3.v1(i57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (i57Var3.currentAccount == yuc.w0) {
                                            i57Var3.o1(tz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    i57Var2.getMessagesStorage().a.b(new i27(i57Var2, (byte) 13));
                                    i57Var2.j0[0].clear();
                                    v28.f(i57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var4 = i57Var;
                                    i57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    i57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    i57Var4.getUserConfig().u(false);
                                    i57Var4.v1(i57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var4.getNotificationCenter().k(v28.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    i57Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    i57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var5 = i57Var;
                                    i57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    i57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    i57Var5.getUserConfig().u(false);
                                    i57Var5.v1(i57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var5.getNotificationCenter().k(v28.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var6 = i57Var;
                                    i57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    i57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    i57Var6.getUserConfig().u(false);
                                    i57Var6.v1(i57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 5:
                final byte b5 = 2;
                cn.g3(new Runnable() { // from class: l37
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b5;
                        i57 i57Var2 = i57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var3 = i57Var;
                                    i57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    i57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    i57Var3.getUserConfig().u(false);
                                    i57Var3.v1(i57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (i57Var3.currentAccount == yuc.w0) {
                                            i57Var3.o1(tz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    i57Var2.getMessagesStorage().a.b(new i27(i57Var2, (byte) 13));
                                    i57Var2.j0[0].clear();
                                    v28.f(i57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var4 = i57Var;
                                    i57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    i57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    i57Var4.getUserConfig().u(false);
                                    i57Var4.v1(i57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var4.getNotificationCenter().k(v28.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    i57Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    i57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var5 = i57Var;
                                    i57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    i57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    i57Var5.getUserConfig().u(false);
                                    i57Var5.v1(i57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var5.getNotificationCenter().k(v28.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var6 = i57Var;
                                    i57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    i57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    i57Var6.getUserConfig().u(false);
                                    i57Var6.v1(i57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 6:
                final byte b6 = 5;
                cn.g3(new Runnable() { // from class: l37
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b6;
                        i57 i57Var2 = i57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var3 = i57Var;
                                    i57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    i57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    i57Var3.getUserConfig().u(false);
                                    i57Var3.v1(i57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (i57Var3.currentAccount == yuc.w0) {
                                            i57Var3.o1(tz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    i57Var2.getMessagesStorage().a.b(new i27(i57Var2, (byte) 13));
                                    i57Var2.j0[0].clear();
                                    v28.f(i57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var4 = i57Var;
                                    i57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    i57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    i57Var4.getUserConfig().u(false);
                                    i57Var4.v1(i57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var4.getNotificationCenter().k(v28.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    i57Var2.A1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    i57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var5 = i57Var;
                                    i57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    i57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    i57Var5.getUserConfig().u(false);
                                    i57Var5.v1(i57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var5.getNotificationCenter().k(v28.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var6 = i57Var;
                                    i57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    i57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    i57Var6.getUserConfig().u(false);
                                    i57Var6.v1(i57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 7:
                if (tLObject != null) {
                    cn.g3(new e27(i57Var, (TLRPC.TL_messages_stickerSet) tLObject, b2));
                    break;
                }
                break;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    i57Var.z1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    break;
                }
                break;
            default:
                final byte b7 = 4;
                cn.g3(new Runnable() { // from class: l37
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b7;
                        i57 i57Var2 = i57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var3 = i57Var;
                                    i57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    i57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    i57Var3.getUserConfig().u(false);
                                    i57Var3.v1(i57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (i57Var3.currentAccount == yuc.w0) {
                                            i57Var3.o1(tz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    i57Var2.getMessagesStorage().a.b(new i27(i57Var2, (byte) 13));
                                    i57Var2.j0[0].clear();
                                    v28.f(i57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var4 = i57Var;
                                    i57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    i57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    i57Var4.getUserConfig().u(false);
                                    i57Var4.v1(i57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var4.getNotificationCenter().k(v28.Z2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    i57Var2.A1(0, currentTimeMillis2, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    i57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var5 = i57Var;
                                    i57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    i57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    i57Var5.getUserConfig().u(false);
                                    i57Var5.v1(i57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    i57Var5.getNotificationCenter().k(v28.a3, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    i57 i57Var6 = i57Var;
                                    i57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    i57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    i57Var6.getUserConfig().u(false);
                                    i57Var6.v1(i57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
