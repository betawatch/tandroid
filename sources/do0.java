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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ do0(ah7 ah7Var, jv0 jv0Var, ln0 ln0Var) {
        this.a = (byte) 3;
        this.b = ah7Var;
        this.c = jv0Var;
        this.d = ln0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 21;
        byte b3 = 3;
        final byte b4 = 1;
        final byte b5 = 0;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                pl.e3(new pe7(tL_error, (qic) obj3, tLObject, (ah7) obj, (qic) obj2, (byte) 3));
                break;
            case 1:
                pl.e3(new pe7(tL_error, (qic) obj3, tLObject, (ah7) obj, (qic) obj2, (byte) 2));
                break;
            case 2:
                ro0 ro0Var = (ro0) obj3;
                ah7 ah7Var = (ah7) obj;
                uo0 uo0Var = (uo0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        ah7Var.Z3((TLRPC.Updates) tLObject, false);
                        pl.e3(new f00(uo0Var, (byte) 18));
                        break;
                    }
                } else {
                    pl.e3(new x30(ro0Var, tL_error, (byte) 10));
                    break;
                }
                break;
            case 3:
                pl.e3(new pe7(tLObject, (ah7) obj, (jv0) obj3, (ln0) obj2, tL_error));
                break;
            case 4:
                pl.e3(new dd7((jp0) obj3, (CountDownLatch) obj2, tLObject, (zo0) obj, (byte) 11));
                break;
            case 5:
                pl.e3(new dd7((jp0) obj3, (CountDownLatch) obj2, tLObject, (zo0) obj, (byte) 10));
                break;
            case 6:
                pl.e3(new dd7((b61) obj3, tLObject, (ly0) obj2, (pu0) obj, (byte) 14));
                break;
            case 7:
                pl.e3(new pe7(obj3, (Object) tL_error, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                pl.e3(new pe7((pw0) obj3, tLObject, (String[]) obj2, tL_error, (qd) obj));
                break;
            case 9:
                pl.e3(new dd7((q51) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (ix1) obj, (byte) 16));
                break;
            case 10:
                final xf1 xf1Var = (xf1) obj3;
                final qd qdVar = (qd) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                xf1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            pl.e3(new dd7(xf1Var, qdVar, tL_error, updateusername, (byte) 22));
                            break;
                        } else {
                            pl.e3(new Runnable() { // from class: lf1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    qd qdVar2 = qdVar;
                                    xf1 xf1Var2 = xf1Var;
                                    xf1Var2.getClass();
                                    switch (b6) {
                                        case 0:
                                            try {
                                                qdVar2.dismiss();
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                            }
                                            xf1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                qdVar2.dismiss();
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                            }
                                            xf1Var2.m0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        pl.e3(new Runnable() { // from class: lf1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b5;
                                qd qdVar2 = qdVar;
                                xf1 xf1Var2 = xf1Var;
                                xf1Var2.getClass();
                                switch (b6) {
                                    case 0:
                                        try {
                                            qdVar2.dismiss();
                                        } catch (Exception e) {
                                            ve4.g(e, true);
                                        }
                                        xf1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            qdVar2.dismiss();
                                        } catch (Exception e2) {
                                            ve4.g(e2, true);
                                        }
                                        xf1Var2.m0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    pl.e3(new sv0(xf1Var, qdVar, (TLRPC.User) tLObject, (byte) 15));
                    break;
                }
                break;
            case 11:
                pl.e3(new pe7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 13));
                break;
            case 12:
                pl.e3(new dd7((vh1) obj3, (CountDownLatch) obj2, tLObject, (sh1) obj, (byte) 26));
                break;
            case 13:
                pl.e3(new dd7((vh1) obj3, (CountDownLatch) obj2, tLObject, (sh1) obj, (byte) 25));
                break;
            case 14:
                pl.e3(new pe7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 16));
                break;
            case 15:
                pl.e3(new dd7((cw1) obj3, (er1) obj2, tLObject, (gv0) obj, (byte) 28));
                break;
            case 16:
                cw1 cw1Var = (cw1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                pl.e3(new vi0((qd[]) obj2, b3));
                if (tL_error != null) {
                    pl.e3(new ko1(cw1Var, tL_error, tL_messages_editMessage, b3));
                    break;
                } else {
                    cw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                cw1 cw1Var2 = (cw1) obj3;
                long[] jArr = (long[]) obj;
                pl.r((ep1) obj2);
                cw1Var2.v5.k.voiceTranscriptionRated = true;
                pj7 messagesStorage = cw1Var2.getMessagesStorage();
                messagesStorage.a.b(new ub7(messagesStorage, cw1Var2.v5.f1(), u87.B0(cw1Var2.v5.k), (TLObject) cw1Var2.v5.k, (byte) 11));
                pl.f3(new no1(cw1Var2, b2), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                pl.e3(new pe7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 22));
                break;
            case 19:
                pl.e3(new ko1(obj3, obj2, obj, (byte) 23));
                break;
            case 20:
                pl.e3(new pe7(obj3, (Object) tL_error, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                sl3 sl3Var = (sl3) obj3;
                sl3Var.getClass();
                pl.e3(new pe7((byte) 27, (Object) sl3Var, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 22:
                pl.e3(new ui3((sl3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b4));
                break;
            case 23:
                pl.e3(new ep1((p34) obj3, (qd[]) obj2, tLObject, (rfd) obj, false, (byte) 15));
                break;
            case 24:
                pl.e3(new ep1((m44) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                break;
            case 25:
                pl.e3(new ph4((dk4) obj3, (qd) obj2, (gg7) obj, b3));
                break;
            case 26:
                pl.e3(new ph4(obj3, obj2, obj, (byte) 4));
                break;
            case 27:
                pl.e3(new d05(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 0));
                break;
            default:
                fd5 fd5Var = (fd5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    pl.e3(new ji4(fd5Var, tL_error, b2));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                pl.e3(new aa5(fd5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    ah7.s1(fd5Var.j1.a).Z3(updates, false);
                    break;
                }
        }
    }

    public /* synthetic */ do0(qic qicVar, ah7 ah7Var, qic qicVar2, byte b) {
        this.a = b;
        this.c = qicVar;
        this.b = ah7Var;
        this.d = qicVar2;
    }

    public /* synthetic */ do0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
