// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cm6 b;
    public final /* synthetic */ TLRPC.TL_chatInviteExported c;

    public /* synthetic */ ol6(cm6 cm6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = cm6Var;
        this.c = tL_chatInviteExported;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final cm6 cm6Var = this.b;
                cm6Var.getClass();
                final byte b = 0;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                hm.c3(new Runnable() { // from class: pl6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cm6 cm6Var2 = cm6Var;
                        switch (b2) {
                            case 0:
                                cm6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    cm6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = cm6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (cm6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        ul6 l0 = cm6Var2.l0();
                                        cm6Var2.k0.add(0, tL_chatInviteExported2);
                                        cm6Var2.n0(l0);
                                        ht2.v(null, 2131748839, d41.b0(cm6Var2), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ArrayList arrayList = cm6Var2.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!cm6Var2.p0) {
                                            cm6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        ul6 l02 = cm6Var2.l0();
                                        if (cm6Var2.p0 && cm6Var2.f == aec.h(cm6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (cm6Var2.e != null) {
                                            cm6Var2.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        cm6Var2.k0.add(0, tL_chatInviteExported2);
                                        cm6Var2.n0(l02);
                                    } else {
                                        cm6Var2.t0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = cm6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            cm6Var2.getMessagesStorage().x1(cm6Var2.d.invitesCount, cm6Var2.n);
                                        }
                                    }
                                    if (cm6Var2.getParentActivity() != null) {
                                        ht2.v(null, 2131748839, d41.b0(cm6Var2), R.raw.linkbroken, 36);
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
                final cm6 cm6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                hm.c3(new Runnable() { // from class: pl6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cm6 cm6Var22 = cm6Var2;
                        switch (b22) {
                            case 0:
                                cm6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    cm6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = cm6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (cm6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        ul6 l0 = cm6Var22.l0();
                                        cm6Var22.k0.add(0, tL_chatInviteExported22);
                                        cm6Var22.n0(l0);
                                        ht2.v(null, 2131748839, d41.b0(cm6Var22), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ArrayList arrayList = cm6Var22.j0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInviteReplaced) {
                                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject2;
                                        if (!cm6Var22.p0) {
                                            cm6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        ul6 l02 = cm6Var22.l0();
                                        if (cm6Var22.p0 && cm6Var22.f == aec.h(cm6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite);
                                        } else if (cm6Var22.e != null) {
                                            cm6Var22.e = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                                        }
                                        cm6Var22.k0.add(0, tL_chatInviteExported22);
                                        cm6Var22.n0(l02);
                                    } else {
                                        cm6Var22.t0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = cm6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            cm6Var22.getMessagesStorage().x1(cm6Var22.d.invitesCount, cm6Var22.n);
                                        }
                                    }
                                    if (cm6Var22.getParentActivity() != null) {
                                        ht2.v(null, 2131748839, d41.b0(cm6Var22), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                cm6 cm6Var3 = this.b;
                cm6Var3.getClass();
                hm.c3(new aj6(cm6Var3, tL_error, this.c, (byte) 2));
                break;
        }
    }
}
