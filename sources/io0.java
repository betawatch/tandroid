// default package

import android.os.SystemClock;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class io0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ io0(qh7 qh7Var, ov0 ov0Var, qn0 qn0Var) {
        this.a = (byte) 3;
        this.b = qh7Var;
        this.c = ov0Var;
        this.d = qn0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 23;
        final byte b4 = 1;
        final byte b5 = 0;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ul.e3(new cf7(tL_error, (mkc) obj3, tLObject, (qh7) obj, (mkc) obj2, (byte) 3));
                break;
            case 1:
                ul.e3(new cf7(tL_error, (mkc) obj3, tLObject, (qh7) obj, (mkc) obj2, (byte) 2));
                break;
            case 2:
                wo0 wo0Var = (wo0) obj3;
                qh7 qh7Var = (qh7) obj;
                zo0 zo0Var = (zo0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        qh7Var.Z3((TLRPC.Updates) tLObject, false);
                        ul.e3(new k00(zo0Var, (byte) 18));
                        break;
                    }
                } else {
                    ul.e3(new c40(wo0Var, tL_error, (byte) 10));
                    break;
                }
                break;
            case 3:
                ul.e3(new cf7(tLObject, (qh7) obj, (ov0) obj3, (qn0) obj2, tL_error));
                break;
            case 4:
                ul.e3(new ie7((op0) obj3, (CountDownLatch) obj2, tLObject, (ep0) obj, (byte) 11));
                break;
            case 5:
                ul.e3(new ie7((op0) obj3, (CountDownLatch) obj2, tLObject, (ep0) obj, (byte) 10));
                break;
            case 6:
                ul.e3(new ie7((g61) obj3, tLObject, (qy0) obj2, (uu0) obj, (byte) 14));
                break;
            case 7:
                ul.e3(new cf7(obj3, (Object) tL_error, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                ul.e3(new cf7((uw0) obj3, tLObject, (String[]) obj2, tL_error, (wd) obj));
                break;
            case 9:
                ul.e3(new ie7((v51) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (mx1) obj, (byte) 16));
                break;
            case 10:
                final cg1 cg1Var = (cg1) obj3;
                final wd wdVar = (wd) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                cg1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            ul.e3(new ie7(cg1Var, wdVar, tL_error, updateusername, (byte) 22));
                            break;
                        } else {
                            ul.e3(new Runnable() { // from class: qf1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    wd wdVar2 = wdVar;
                                    cg1 cg1Var2 = cg1Var;
                                    cg1Var2.getClass();
                                    switch (b6) {
                                        case 0:
                                            try {
                                                wdVar2.dismiss();
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                            }
                                            cg1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                wdVar2.dismiss();
                                            } catch (Exception e2) {
                                                if4.g(e2, true);
                                            }
                                            cg1Var2.m0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        ul.e3(new Runnable() { // from class: qf1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b5;
                                wd wdVar2 = wdVar;
                                cg1 cg1Var2 = cg1Var;
                                cg1Var2.getClass();
                                switch (b6) {
                                    case 0:
                                        try {
                                            wdVar2.dismiss();
                                        } catch (Exception e) {
                                            if4.g(e, true);
                                        }
                                        cg1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            wdVar2.dismiss();
                                        } catch (Exception e2) {
                                            if4.g(e2, true);
                                        }
                                        cg1Var2.m0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    ul.e3(new xv0(cg1Var, wdVar, (TLRPC.User) tLObject, (byte) 15));
                    break;
                }
                break;
            case 11:
                ul.e3(new cf7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 13));
                break;
            case 12:
                ul.e3(new ie7((ai1) obj3, (CountDownLatch) obj2, tLObject, (xh1) obj, (byte) 26));
                break;
            case 13:
                ul.e3(new ie7((ai1) obj3, (CountDownLatch) obj2, tLObject, (xh1) obj, (byte) 25));
                break;
            case 14:
                ul.e3(new cf7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 16));
                break;
            case 15:
                ul.e3(new ie7((gw1) obj3, (jr1) obj2, tLObject, (lv0) obj, (byte) 28));
                break;
            case 16:
                gw1 gw1Var = (gw1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                ul.e3(new aj0((wd[]) obj2, b2));
                if (tL_error != null) {
                    ul.e3(new to1(gw1Var, tL_error, tL_messages_editMessage, b2));
                    break;
                } else {
                    gw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                gw1 gw1Var2 = (gw1) obj3;
                long[] jArr = (long[]) obj;
                ul.r((jp1) obj2);
                gw1Var2.v5.k.voiceTranscriptionRated = true;
                gk7 messagesStorage = gw1Var2.getMessagesStorage();
                messagesStorage.a.b(new nc7(messagesStorage, gw1Var2.v5.f1(), k97.B0(gw1Var2.v5.k), (TLObject) gw1Var2.v5.k, (byte) 11));
                ul.f3(new no1(gw1Var2, b3), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                ul.e3(new cf7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 22));
                break;
            case 19:
                ul.e3(new to1((yh2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, b3));
                break;
            case 20:
                ul.e3(new cf7(obj3, (Object) tL_error, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                xl3 xl3Var = (xl3) obj3;
                xl3Var.getClass();
                ul.e3(new cf7((byte) 27, (Object) xl3Var, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 22:
                ul.e3(new zi3((xl3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b4));
                break;
            case 23:
                ul.e3(new jp1((t34) obj3, (wd[]) obj2, tLObject, (in6) obj, false, (byte) 15));
                break;
            case 24:
                ul.e3(new jp1((q44) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                break;
            case 25:
                ul.e3(new ei4((pk4) obj3, (wd) obj2, (wg7) obj, b2));
                break;
            case 26:
                ul.e3(new ei4(obj3, obj2, obj, (byte) 4));
                break;
            case 27:
                ul.e3(new r05(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 0));
                break;
            case 28:
                td5 td5Var = (td5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    ul.e3(new zh4(td5Var, tL_error, b3));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                ul.e3(new oa5(td5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    qh7.s1(td5Var.j1.a).Z3(updates, false);
                    break;
                }
            default:
                ul.e3(new r05(obj3, obj2, tLObject, (TLObject) obj, tL_error, (byte) 5));
                break;
        }
    }

    public /* synthetic */ io0(mkc mkcVar, qh7 qh7Var, mkc mkcVar2, byte b) {
        this.a = b;
        this.c = mkcVar;
        this.b = qh7Var;
        this.d = mkcVar2;
    }

    public /* synthetic */ io0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
