// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx6 b;
    public final /* synthetic */ TLRPC.TL_chatInviteExported c;

    public /* synthetic */ tw6(hx6 hx6Var, TLRPC.TL_chatInviteExported tL_chatInviteExported, byte b) {
        this.a = b;
        this.b = hx6Var;
        this.c = tL_chatInviteExported;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final hx6 hx6Var = this.b;
                hx6Var.getClass();
                final byte b = 0;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported = this.c;
                an.h3(new Runnable() { // from class: uw6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = tL_chatInviteExported;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hx6 hx6Var2 = hx6Var;
                        switch (b2) {
                            case 0:
                                hx6Var2.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    hx6Var2.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = hx6Var2.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (hx6Var2.getParentActivity() != null) {
                                        tL_chatInviteExported2.revoked = true;
                                        zw6 t0 = hx6Var2.t0();
                                        hx6Var2.n0.add(0, tL_chatInviteExported2);
                                        hx6Var2.v0(t0);
                                        rw2.v(null, 2131748759, w51.b0(hx6Var2), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ArrayList arrayList = hx6Var2.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof lkc) {
                                        lkc lkcVar = (lkc) tLObject2;
                                        if (!hx6Var2.s0) {
                                            hx6Var2.e = lkcVar.new_invite;
                                        }
                                        tL_chatInviteExported2.revoked = true;
                                        zw6 t02 = hx6Var2.t0();
                                        if (hx6Var2.s0 && hx6Var2.f == aee.h(hx6Var2.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported2);
                                            arrayList.add(0, lkcVar.new_invite);
                                        } else if (hx6Var2.e != null) {
                                            hx6Var2.e = lkcVar.new_invite;
                                        }
                                        hx6Var2.n0.add(0, tL_chatInviteExported2);
                                        hx6Var2.v0(t02);
                                    } else {
                                        hx6Var2.w0.b(tL_chatInviteExported2, tLObject2);
                                        TLRPC.ChatFull chatFull2 = hx6Var2.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            hx6Var2.getMessagesStorage().B1(hx6Var2.d.invitesCount, hx6Var2.n);
                                        }
                                    }
                                    if (hx6Var2.getParentActivity() != null) {
                                        rw2.v(null, 2131748759, w51.b0(hx6Var2), R.raw.linkbroken, 36);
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
                final hx6 hx6Var2 = this.b;
                final TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c;
                an.h3(new Runnable() { // from class: uw6
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        TLRPC.TL_chatInviteExported tL_chatInviteExported22 = tL_chatInviteExported2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        hx6 hx6Var22 = hx6Var2;
                        switch (b22) {
                            case 0:
                                hx6Var22.getClass();
                                if (tL_error2 == null) {
                                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject2;
                                    hx6Var22.e = tL_chatInviteExported3;
                                    TLRPC.ChatFull chatFull = hx6Var22.d;
                                    if (chatFull != null) {
                                        chatFull.exported_invite = tL_chatInviteExported3;
                                    }
                                    if (hx6Var22.getParentActivity() != null) {
                                        tL_chatInviteExported22.revoked = true;
                                        zw6 t0 = hx6Var22.t0();
                                        hx6Var22.n0.add(0, tL_chatInviteExported22);
                                        hx6Var22.v0(t0);
                                        rw2.v(null, 2131748759, w51.b0(hx6Var22), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ArrayList arrayList = hx6Var22.m0;
                                if (tL_error2 == null) {
                                    if (tLObject2 instanceof lkc) {
                                        lkc lkcVar = (lkc) tLObject2;
                                        if (!hx6Var22.s0) {
                                            hx6Var22.e = lkcVar.new_invite;
                                        }
                                        tL_chatInviteExported22.revoked = true;
                                        zw6 t02 = hx6Var22.t0();
                                        if (hx6Var22.s0 && hx6Var22.f == aee.h(hx6Var22.getAccountInstance().a).e()) {
                                            arrayList.remove(tL_chatInviteExported22);
                                            arrayList.add(0, lkcVar.new_invite);
                                        } else if (hx6Var22.e != null) {
                                            hx6Var22.e = lkcVar.new_invite;
                                        }
                                        hx6Var22.n0.add(0, tL_chatInviteExported22);
                                        hx6Var22.v0(t02);
                                    } else {
                                        hx6Var22.w0.b(tL_chatInviteExported22, tLObject2);
                                        TLRPC.ChatFull chatFull2 = hx6Var22.d;
                                        if (chatFull2 != null) {
                                            int i = chatFull2.invitesCount - 1;
                                            chatFull2.invitesCount = i;
                                            if (i < 0) {
                                                chatFull2.invitesCount = 0;
                                            }
                                            hx6Var22.getMessagesStorage().B1(hx6Var22.d.invitesCount, hx6Var22.n);
                                        }
                                    }
                                    if (hx6Var22.getParentActivity() != null) {
                                        rw2.v(null, 2131748759, w51.b0(hx6Var22), R.raw.linkbroken, 36);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                hx6 hx6Var3 = this.b;
                hx6Var3.getClass();
                an.h3(new pt6((Object) hx6Var3, (Object) tL_error, (Object) this.c, (byte) 7));
                break;
        }
    }
}
