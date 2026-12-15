// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tq6 b;
    public final /* synthetic */ TLRPC.TL_chatInviteExported c;

    public /* synthetic */ fq6(tq6 tq6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = tq6Var;
        this.c = tL_chatInviteExported;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final tq6 tq6Var = this.b;
                tq6Var.getClass();
                final byte b = 0;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                bm.f3(new Runnable() { // from class: gq6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tq6 tq6Var2 = tq6Var;
                        switch (b2) {
                            case 0:
                                tq6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    tq6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = tq6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (tq6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        lq6 m0 = tq6Var2.m0();
                                        tq6Var2.k0.add(0, tL_chatInviteExported2);
                                        tq6Var2.o0(m0);
                                        zu2.u(null, 2131748838, m41.b0(tq6Var2), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ArrayList arrayList = tq6Var2.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!tq6Var2.p0) {
                                            tq6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        lq6 m02 = tq6Var2.m0();
                                        if (tq6Var2.p0 && tq6Var2.f == wkc.h(tq6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (tq6Var2.e != null) {
                                            tq6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tq6Var2.k0.add(0, tL_chatInviteExported2);
                                        tq6Var2.o0(m02);
                                    } else {
                                        tq6Var2.t0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = tq6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            tq6Var2.getMessagesStorage().z1(tq6Var2.d.invitesCount, tq6Var2.n);
                                        }
                                    }
                                    if (tq6Var2.getParentActivity() != null) {
                                        zu2.u(null, 2131748838, m41.b0(tq6Var2), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b2 = 1;
                final tq6 tq6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                bm.f3(new Runnable() { // from class: gq6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tq6 tq6Var22 = tq6Var2;
                        switch (b22) {
                            case 0:
                                tq6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    tq6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = tq6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (tq6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        lq6 m0 = tq6Var22.m0();
                                        tq6Var22.k0.add(0, tL_chatInviteExported22);
                                        tq6Var22.o0(m0);
                                        zu2.u(null, 2131748838, m41.b0(tq6Var22), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ArrayList arrayList = tq6Var22.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!tq6Var22.p0) {
                                            tq6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        lq6 m02 = tq6Var22.m0();
                                        if (tq6Var22.p0 && tq6Var22.f == wkc.h(tq6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (tq6Var22.e != null) {
                                            tq6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tq6Var22.k0.add(0, tL_chatInviteExported22);
                                        tq6Var22.o0(m02);
                                    } else {
                                        tq6Var22.t0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = tq6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            tq6Var22.getMessagesStorage().z1(tq6Var22.d.invitesCount, tq6Var22.n);
                                        }
                                    }
                                    if (tq6Var22.getParentActivity() != null) {
                                        zu2.u(null, 2131748838, m41.b0(tq6Var22), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                tq6 tq6Var3 = this.b;
                tq6Var3.getClass();
                bm.f3(new rn6((byte) 3, (Object) tq6Var3, (Object) tL_error, (TLObject) this.c));
                break;
        }
    }
}
