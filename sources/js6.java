// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class js6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv6 b;

    public /* synthetic */ js6(nv6 nv6Var, byte b) {
        this.a = b;
        this.b = nv6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 4;
        final byte b3 = 0;
        final nv6 nv6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() { // from class: tt6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        nv6 nv6Var2 = nv6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b4) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var3 = nv6Var;
                                    nv6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    nv6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    nv6Var3.getUserConfig().u(false);
                                    nv6Var3.u1(nv6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (nv6Var3.currentAccount == dgc.t0) {
                                            nv6Var3.n1(iq5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    nv6Var2.getMessagesStorage().a.c(new ms6(nv6Var2, (byte) 13));
                                    nv6Var2.g0[0].clear();
                                    or7.f(nv6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var4 = nv6Var;
                                    nv6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    nv6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    nv6Var4.getUserConfig().u(false);
                                    nv6Var4.u1(nv6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    nv6Var4.getNotificationCenter().k(or7.X2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    nv6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    nv6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var5 = nv6Var;
                                    nv6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    nv6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    nv6Var5.getUserConfig().u(false);
                                    nv6Var5.u1(nv6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    nv6Var5.getNotificationCenter().k(or7.Y2, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var6 = nv6Var;
                                    nv6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    nv6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    nv6Var6.getUserConfig().u(false);
                                    nv6Var6.u1(nv6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tL_error == null) {
                    nv6Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new ms6(nv6Var, (byte) 12));
                    break;
                } else {
                    gl.d3(new ms6(nv6Var, (byte) 11));
                    break;
                }
            case 2:
                final byte b4 = 1;
                gl.d3(new Runnable() { // from class: tt6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b4;
                        nv6 nv6Var2 = nv6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var3 = nv6Var;
                                    nv6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    nv6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    nv6Var3.getUserConfig().u(false);
                                    nv6Var3.u1(nv6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (nv6Var3.currentAccount == dgc.t0) {
                                            nv6Var3.n1(iq5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    nv6Var2.getMessagesStorage().a.c(new ms6(nv6Var2, (byte) 13));
                                    nv6Var2.g0[0].clear();
                                    or7.f(nv6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var4 = nv6Var;
                                    nv6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    nv6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    nv6Var4.getUserConfig().u(false);
                                    nv6Var4.u1(nv6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    nv6Var4.getNotificationCenter().k(or7.X2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    nv6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    nv6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var5 = nv6Var;
                                    nv6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    nv6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    nv6Var5.getUserConfig().u(false);
                                    nv6Var5.u1(nv6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    nv6Var5.getNotificationCenter().k(or7.Y2, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var6 = nv6Var;
                                    nv6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    nv6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    nv6Var6.getUserConfig().u(false);
                                    nv6Var6.u1(nv6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 3:
                gl.d3(new gv6(nv6Var, tL_error, tLObject, b3));
                break;
            case 4:
                final byte b5 = 3;
                gl.d3(new Runnable() { // from class: tt6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b5;
                        nv6 nv6Var2 = nv6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var3 = nv6Var;
                                    nv6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    nv6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    nv6Var3.getUserConfig().u(false);
                                    nv6Var3.u1(nv6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (nv6Var3.currentAccount == dgc.t0) {
                                            nv6Var3.n1(iq5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    nv6Var2.getMessagesStorage().a.c(new ms6(nv6Var2, (byte) 13));
                                    nv6Var2.g0[0].clear();
                                    or7.f(nv6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var4 = nv6Var;
                                    nv6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    nv6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    nv6Var4.getUserConfig().u(false);
                                    nv6Var4.u1(nv6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    nv6Var4.getNotificationCenter().k(or7.X2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    nv6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    nv6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var5 = nv6Var;
                                    nv6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    nv6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    nv6Var5.getUserConfig().u(false);
                                    nv6Var5.u1(nv6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    nv6Var5.getNotificationCenter().k(or7.Y2, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var6 = nv6Var;
                                    nv6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    nv6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    nv6Var6.getUserConfig().u(false);
                                    nv6Var6.u1(nv6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 5:
                final byte b6 = 2;
                gl.d3(new Runnable() { // from class: tt6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b6;
                        nv6 nv6Var2 = nv6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var3 = nv6Var;
                                    nv6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    nv6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    nv6Var3.getUserConfig().u(false);
                                    nv6Var3.u1(nv6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (nv6Var3.currentAccount == dgc.t0) {
                                            nv6Var3.n1(iq5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    nv6Var2.getMessagesStorage().a.c(new ms6(nv6Var2, (byte) 13));
                                    nv6Var2.g0[0].clear();
                                    or7.f(nv6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var4 = nv6Var;
                                    nv6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    nv6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    nv6Var4.getUserConfig().u(false);
                                    nv6Var4.u1(nv6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    nv6Var4.getNotificationCenter().k(or7.X2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    nv6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    nv6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var5 = nv6Var;
                                    nv6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    nv6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    nv6Var5.getUserConfig().u(false);
                                    nv6Var5.u1(nv6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    nv6Var5.getNotificationCenter().k(or7.Y2, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var6 = nv6Var;
                                    nv6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    nv6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    nv6Var6.getUserConfig().u(false);
                                    nv6Var6.u1(nv6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 6:
                final byte b7 = 5;
                gl.d3(new Runnable() { // from class: tt6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b7;
                        nv6 nv6Var2 = nv6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var3 = nv6Var;
                                    nv6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    nv6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    nv6Var3.getUserConfig().u(false);
                                    nv6Var3.u1(nv6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (nv6Var3.currentAccount == dgc.t0) {
                                            nv6Var3.n1(iq5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    nv6Var2.getMessagesStorage().a.c(new ms6(nv6Var2, (byte) 13));
                                    nv6Var2.g0[0].clear();
                                    or7.f(nv6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var4 = nv6Var;
                                    nv6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    nv6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    nv6Var4.getUserConfig().u(false);
                                    nv6Var4.u1(nv6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    nv6Var4.getNotificationCenter().k(or7.X2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    nv6Var2.z1(0, currentTimeMillis, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    nv6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var5 = nv6Var;
                                    nv6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    nv6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    nv6Var5.getUserConfig().u(false);
                                    nv6Var5.u1(nv6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    nv6Var5.getNotificationCenter().k(or7.Y2, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var6 = nv6Var;
                                    nv6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    nv6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    nv6Var6.getUserConfig().u(false);
                                    nv6Var6.u1(nv6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 7:
                if (tLObject != null) {
                    gl.d3(new qs6(nv6Var, (TLRPC.TL_messages_stickerSet) tLObject, b2));
                    break;
                }
                break;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    nv6Var.y1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    break;
                }
                break;
            default:
                gl.d3(new Runnable() { // from class: tt6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b2;
                        nv6 nv6Var2 = nv6Var;
                        TLObject tLObject2 = tLObject;
                        switch (b42) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var3 = nv6Var;
                                    nv6Var3.getUserConfig().e0 = tL_messages_stickerSet.set.short_name;
                                    nv6Var3.getUserConfig().i0 = System.currentTimeMillis();
                                    nv6Var3.getUserConfig().u(false);
                                    nv6Var3.u1(nv6Var3.getUserConfig().e0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (nv6Var3.currentAccount == dgc.t0) {
                                            nv6Var3.n1(iq5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    nv6Var2.getMessagesStorage().a.c(new ms6(nv6Var2, (byte) 13));
                                    nv6Var2.g0[0].clear();
                                    or7.f(nv6Var2.currentAccount).k(87, Boolean.FALSE, 0);
                                    break;
                                }
                                break;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var4 = nv6Var;
                                    nv6Var4.getUserConfig().c0 = tL_messages_stickerSet2.set.short_name;
                                    nv6Var4.getUserConfig().g0 = System.currentTimeMillis();
                                    nv6Var4.getUserConfig().u(false);
                                    nv6Var4.u1(nv6Var4.getUserConfig().c0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    nv6Var4.getNotificationCenter().k(or7.X2, new Object[0]);
                                    break;
                                }
                                break;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    nv6Var2.z1(0, currentTimeMillis2, null, false);
                                    break;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    nv6Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    break;
                                }
                                break;
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var5 = nv6Var;
                                    nv6Var5.getUserConfig().d0 = tL_messages_stickerSet3.set.short_name;
                                    nv6Var5.getUserConfig().h0 = System.currentTimeMillis();
                                    nv6Var5.getUserConfig().u(false);
                                    nv6Var5.u1(nv6Var5.getUserConfig().d0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    nv6Var5.getNotificationCenter().k(or7.Y2, new Object[0]);
                                    break;
                                }
                                break;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    nv6 nv6Var6 = nv6Var;
                                    nv6Var6.getUserConfig().f0 = tL_messages_stickerSet4.set.short_name;
                                    nv6Var6.getUserConfig().j0 = System.currentTimeMillis();
                                    nv6Var6.getUserConfig().u(false);
                                    nv6Var6.u1(nv6Var6.getUserConfig().f0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
