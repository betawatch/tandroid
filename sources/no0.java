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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ no0(xi7 xi7Var, tv0 tv0Var, vn0 vn0Var) {
        this.a = (byte) 3;
        this.b = xi7Var;
        this.c = tv0Var;
        this.d = vn0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 23;
        byte b3 = 3;
        final byte b4 = 1;
        final byte b5 = 0;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                bm.f3(new ig7(tL_error, (glc) obj3, tLObject, (xi7) obj, (glc) obj2, (byte) 3));
                break;
            case 1:
                bm.f3(new ig7(tL_error, (glc) obj3, tLObject, (xi7) obj, (glc) obj2, (byte) 2));
                break;
            case 2:
                bp0 bp0Var = (bp0) obj3;
                xi7 xi7Var = (xi7) obj;
                ep0 ep0Var = (ep0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        xi7Var.Z3((TLRPC.Updates) tLObject, false);
                        bm.f3(new bz(ep0Var, (byte) 20));
                        break;
                    }
                } else {
                    bm.f3(new f40(bp0Var, tL_error, (byte) 11));
                    break;
                }
                break;
            case 3:
                bm.f3(new ig7(tLObject, (xi7) obj, (tv0) obj3, (vn0) obj2, tL_error));
                break;
            case 4:
                bm.f3(new nf7((tp0) obj3, (CountDownLatch) obj2, tLObject, (jp0) obj, (byte) 11));
                break;
            case 5:
                bm.f3(new nf7((tp0) obj3, (CountDownLatch) obj2, tLObject, (jp0) obj, (byte) 10));
                break;
            case 6:
                bm.f3(new nf7((l61) obj3, tLObject, (vy0) obj2, (zu0) obj, (byte) 14));
                break;
            case 7:
                bm.f3(new ig7(obj3, (Object) tL_error, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                bm.f3(new ig7((zw0) obj3, tLObject, (String[]) obj2, tL_error, (de) obj));
                break;
            case 9:
                bm.f3(new nf7((a61) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (qx1) obj, (byte) 16));
                break;
            case 10:
                final gg1 gg1Var = (gg1) obj3;
                final de deVar = (de) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                gg1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            bm.f3(new nf7(gg1Var, deVar, tL_error, updateusername, (byte) 22));
                            break;
                        } else {
                            bm.f3(new Runnable() { // from class: uf1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    de deVar2 = deVar;
                                    gg1 gg1Var2 = gg1Var;
                                    gg1Var2.getClass();
                                    switch (b6) {
                                        case 0:
                                            try {
                                                deVar2.dismiss();
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                            }
                                            gg1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                deVar2.dismiss();
                                            } catch (Exception e2) {
                                                mf4.g(e2, true);
                                            }
                                            gg1Var2.m0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        bm.f3(new Runnable() { // from class: uf1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b5;
                                de deVar2 = deVar;
                                gg1 gg1Var2 = gg1Var;
                                gg1Var2.getClass();
                                switch (b6) {
                                    case 0:
                                        try {
                                            deVar2.dismiss();
                                        } catch (Exception e) {
                                            mf4.g(e, true);
                                        }
                                        gg1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            deVar2.dismiss();
                                        } catch (Exception e2) {
                                            mf4.g(e2, true);
                                        }
                                        gg1Var2.m0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    bm.f3(new cw0(gg1Var, deVar, (TLRPC.User) tLObject, (byte) 15));
                    break;
                }
            case 11:
                bm.f3(new ig7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 13));
                break;
            case 12:
                bm.f3(new nf7((ei1) obj3, (CountDownLatch) obj2, tLObject, (bi1) obj, (byte) 26));
                break;
            case 13:
                bm.f3(new nf7((ei1) obj3, (CountDownLatch) obj2, tLObject, (bi1) obj, (byte) 25));
                break;
            case 14:
                bm.f3(new ig7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 16));
                break;
            case 15:
                bm.f3(new nf7((kw1) obj3, (or1) obj2, tLObject, (qv0) obj, (byte) 28));
                break;
            case 16:
                kw1 kw1Var = (kw1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                bm.f3(new fj0((de[]) obj2, b3));
                if (tL_error != null) {
                    bm.f3(new yo1(kw1Var, tL_error, tL_messages_editMessage, b3));
                    break;
                } else {
                    kw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                kw1 kw1Var2 = (kw1) obj3;
                long[] jArr = (long[]) obj;
                bm.r((np1) obj2);
                kw1Var2.v5.k.voiceTranscriptionRated = true;
                ml7 messagesStorage = kw1Var2.getMessagesStorage();
                messagesStorage.a.b(new sd7(messagesStorage, kw1Var2.v5.f1(), pa7.B0(kw1Var2.v5.k), (TLObject) kw1Var2.v5.k, (byte) 11));
                bm.g3(new so1(kw1Var2, b2), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                bm.f3(new ig7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 22));
                break;
            case 19:
                bm.f3(new yo1((ci2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, b2));
                break;
            case 20:
                bm.f3(new ig7(obj3, (Object) tL_error, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                bm3 bm3Var = (bm3) obj3;
                bm3Var.getClass();
                bm.f3(new ig7((byte) 27, (Object) bm3Var, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 22:
                bm.f3(new fj3((bm3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b4));
                break;
            case 23:
                bm.f3(new np1((x34) obj3, (de[]) obj2, tLObject, (oo6) obj, false, (byte) 15));
                break;
            case 24:
                bm.f3(new np1((u44) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                break;
            case 25:
                bm.f3(new ii4((uk4) obj3, (de) obj2, (di7) obj, b3));
                break;
            case 26:
                bm.f3(new ii4(obj3, obj2, obj, (byte) 4));
                break;
            case 27:
                bm.f3(new v15(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 0));
                break;
            case 28:
                xe5 xe5Var = (xe5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    bm.f3(new di4(xe5Var, tL_error, (byte) 26));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                bm.f3(new tb5(xe5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    xi7.s1(xe5Var.j1.a).Z3(updates, false);
                    break;
                }
            default:
                bm.f3(new v15(obj3, obj2, tLObject, (TLObject) obj, tL_error, (byte) 5));
                break;
        }
    }

    public /* synthetic */ no0(glc glcVar, xi7 xi7Var, glc glcVar2, byte b) {
        this.a = b;
        this.c = glcVar;
        this.b = xi7Var;
        this.d = glcVar2;
    }

    public /* synthetic */ no0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
