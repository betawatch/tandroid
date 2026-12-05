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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ do0(kh7 kh7Var, jv0 jv0Var, ln0 ln0Var) {
        this.a = (byte) 3;
        this.b = kh7Var;
        this.c = jv0Var;
        this.d = ln0Var;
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
                pl.e3(new ze7(tL_error, (fkc) obj3, tLObject, (kh7) obj, (fkc) obj2, (byte) 3));
                break;
            case 1:
                pl.e3(new ze7(tL_error, (fkc) obj3, tLObject, (kh7) obj, (fkc) obj2, (byte) 2));
                break;
            case 2:
                ro0 ro0Var = (ro0) obj3;
                kh7 kh7Var = (kh7) obj;
                uo0 uo0Var = (uo0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        kh7Var.Z3((TLRPC.Updates) tLObject, false);
                        pl.e3(new f00(uo0Var, (byte) 18));
                        break;
                    }
                } else {
                    pl.e3(new x30(ro0Var, tL_error, (byte) 10));
                    break;
                }
                break;
            case 3:
                pl.e3(new ze7(tLObject, (kh7) obj, (jv0) obj3, (ln0) obj2, tL_error));
                break;
            case 4:
                pl.e3(new ed7((jp0) obj3, (CountDownLatch) obj2, tLObject, (zo0) obj, (byte) 11));
                break;
            case 5:
                pl.e3(new ed7((jp0) obj3, (CountDownLatch) obj2, tLObject, (zo0) obj, (byte) 10));
                break;
            case 6:
                pl.e3(new ed7((b61) obj3, tLObject, (ly0) obj2, (pu0) obj, (byte) 14));
                break;
            case 7:
                pl.e3(new ze7(obj3, (Object) tL_error, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                pl.e3(new ze7((pw0) obj3, tLObject, (String[]) obj2, tL_error, (qd) obj));
                break;
            case 9:
                pl.e3(new ed7((q51) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (hx1) obj, (byte) 16));
                break;
            case 10:
                final wf1 wf1Var = (wf1) obj3;
                final qd qdVar = (qd) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                wf1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            pl.e3(new ed7(wf1Var, qdVar, tL_error, updateusername, (byte) 22));
                            break;
                        } else {
                            pl.e3(new Runnable() { // from class: kf1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    qd qdVar2 = qdVar;
                                    wf1 wf1Var2 = wf1Var;
                                    wf1Var2.getClass();
                                    switch (b6) {
                                        case 0:
                                            try {
                                                qdVar2.dismiss();
                                            } catch (Exception e) {
                                                ef4.g(e, true);
                                            }
                                            wf1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                qdVar2.dismiss();
                                            } catch (Exception e2) {
                                                ef4.g(e2, true);
                                            }
                                            wf1Var2.m0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        pl.e3(new Runnable() { // from class: kf1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b5;
                                qd qdVar2 = qdVar;
                                wf1 wf1Var2 = wf1Var;
                                wf1Var2.getClass();
                                switch (b6) {
                                    case 0:
                                        try {
                                            qdVar2.dismiss();
                                        } catch (Exception e) {
                                            ef4.g(e, true);
                                        }
                                        wf1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            qdVar2.dismiss();
                                        } catch (Exception e2) {
                                            ef4.g(e2, true);
                                        }
                                        wf1Var2.m0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    pl.e3(new sv0(wf1Var, qdVar, (TLRPC.User) tLObject, (byte) 15));
                    break;
                }
                break;
            case 11:
                pl.e3(new ze7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 13));
                break;
            case 12:
                pl.e3(new ed7((uh1) obj3, (CountDownLatch) obj2, tLObject, (rh1) obj, (byte) 26));
                break;
            case 13:
                pl.e3(new ed7((uh1) obj3, (CountDownLatch) obj2, tLObject, (rh1) obj, (byte) 25));
                break;
            case 14:
                pl.e3(new ze7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 16));
                break;
            case 15:
                pl.e3(new ed7((bw1) obj3, (dr1) obj2, tLObject, (gv0) obj, (byte) 28));
                break;
            case 16:
                bw1 bw1Var = (bw1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                pl.e3(new vi0((qd[]) obj2, b2));
                if (tL_error != null) {
                    pl.e3(new no1(bw1Var, tL_error, tL_messages_editMessage, b2));
                    break;
                } else {
                    bw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                bw1 bw1Var2 = (bw1) obj3;
                long[] jArr = (long[]) obj;
                pl.r((dp1) obj2);
                bw1Var2.v5.k.voiceTranscriptionRated = true;
                ak7 messagesStorage = bw1Var2.getMessagesStorage();
                messagesStorage.a.b(new fc7(messagesStorage, bw1Var2.v5.f1(), e97.B0(bw1Var2.v5.k), (TLObject) bw1Var2.v5.k, (byte) 11));
                pl.f3(new ho1(bw1Var2, b3), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                pl.e3(new ze7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 22));
                break;
            case 19:
                pl.e3(new no1((th2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, b3));
                break;
            case 20:
                pl.e3(new ze7(obj3, (Object) tL_error, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                rl3 rl3Var = (rl3) obj3;
                rl3Var.getClass();
                pl.e3(new ze7((byte) 27, (Object) rl3Var, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 22:
                pl.e3(new ti3((rl3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b4));
                break;
            case 23:
                pl.e3(new dp1((p34) obj3, (qd[]) obj2, tLObject, (ghd) obj, false, (byte) 15));
                break;
            case 24:
                pl.e3(new dp1((m44) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                break;
            case 25:
                pl.e3(new ai4((nk4) obj3, (qd) obj2, (qg7) obj, b2));
                break;
            case 26:
                pl.e3(new ai4(obj3, obj2, obj, (byte) 4));
                break;
            case 27:
                pl.e3(new l05(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 0));
                break;
            case 28:
                nd5 nd5Var = (nd5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    pl.e3(new vh4(nd5Var, tL_error, b3));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                pl.e3(new ia5(nd5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    kh7.s1(nd5Var.j1.a).Z3(updates, false);
                    break;
                }
            default:
                pl.e3(new l05(obj3, obj2, tLObject, (TLObject) obj, tL_error, (byte) 5));
                break;
        }
    }

    public /* synthetic */ do0(fkc fkcVar, kh7 kh7Var, fkc fkcVar2, byte b) {
        this.a = b;
        this.c = fkcVar;
        this.b = kh7Var;
        this.d = fkcVar2;
    }

    public /* synthetic */ do0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
