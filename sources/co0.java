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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ co0(zg7 zg7Var, iv0 iv0Var, kn0 kn0Var) {
        this.a = (byte) 3;
        this.b = zg7Var;
        this.c = iv0Var;
        this.d = kn0Var;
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
                ol.d3(new pe7(tL_error, (qic) obj3, tLObject, (zg7) obj, (qic) obj2, (byte) 3));
                break;
            case 1:
                ol.d3(new pe7(tL_error, (qic) obj3, tLObject, (zg7) obj, (qic) obj2, (byte) 2));
                break;
            case 2:
                qo0 qo0Var = (qo0) obj3;
                zg7 zg7Var = (zg7) obj;
                to0 to0Var = (to0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        zg7Var.X3((TLRPC.Updates) tLObject, false);
                        ol.d3(new e00(to0Var, (byte) 18));
                        break;
                    }
                } else {
                    ol.d3(new w30(qo0Var, tL_error, (byte) 10));
                    break;
                }
                break;
            case 3:
                ol.d3(new pe7(tLObject, (zg7) obj, (iv0) obj3, (kn0) obj2, tL_error));
                break;
            case 4:
                ol.d3(new rd7((ip0) obj3, (CountDownLatch) obj2, tLObject, (yo0) obj, (byte) 11));
                break;
            case 5:
                ol.d3(new rd7((ip0) obj3, (CountDownLatch) obj2, tLObject, (yo0) obj, (byte) 10));
                break;
            case 6:
                ol.d3(new rd7((a61) obj3, tLObject, (ky0) obj2, (ou0) obj, (byte) 14));
                break;
            case 7:
                ol.d3(new pe7(obj3, tL_error, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                ol.d3(new pe7((ow0) obj3, tLObject, (String[]) obj2, tL_error, (pd) obj));
                break;
            case 9:
                ol.d3(new rd7((p51) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (hx1) obj, (byte) 16));
                break;
            case 10:
                final wf1 wf1Var = (wf1) obj3;
                final pd pdVar = (pd) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                wf1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            ol.d3(new rd7(wf1Var, pdVar, tL_error, updateusername, (byte) 22));
                            break;
                        } else {
                            ol.d3(new Runnable() { // from class: kf1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    pd pdVar2 = pdVar;
                                    wf1 wf1Var2 = wf1Var;
                                    wf1Var2.getClass();
                                    switch (b6) {
                                        case 0:
                                            try {
                                                pdVar2.dismiss();
                                            } catch (Exception e) {
                                                ve4.g(e, true);
                                            }
                                            wf1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                pdVar2.dismiss();
                                            } catch (Exception e2) {
                                                ve4.g(e2, true);
                                            }
                                            wf1Var2.m0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        ol.d3(new Runnable() { // from class: kf1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b5;
                                pd pdVar2 = pdVar;
                                wf1 wf1Var2 = wf1Var;
                                wf1Var2.getClass();
                                switch (b6) {
                                    case 0:
                                        try {
                                            pdVar2.dismiss();
                                        } catch (Exception e) {
                                            ve4.g(e, true);
                                        }
                                        wf1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            pdVar2.dismiss();
                                        } catch (Exception e2) {
                                            ve4.g(e2, true);
                                        }
                                        wf1Var2.m0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    ol.d3(new rv0(wf1Var, pdVar, (TLRPC.User) tLObject, (byte) 15));
                    break;
                }
                break;
            case 11:
                ol.d3(new pe7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 13));
                break;
            case 12:
                ol.d3(new rd7((uh1) obj3, (CountDownLatch) obj2, tLObject, (rh1) obj, (byte) 26));
                break;
            case 13:
                ol.d3(new rd7((uh1) obj3, (CountDownLatch) obj2, tLObject, (rh1) obj, (byte) 25));
                break;
            case 14:
                ol.d3(new pe7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 16));
                break;
            case 15:
                ol.d3(new rd7((bw1) obj3, (dr1) obj2, tLObject, (fv0) obj, (byte) 28));
                break;
            case 16:
                bw1 bw1Var = (bw1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                ol.d3(new ui0((pd[]) obj2, b3));
                if (tL_error != null) {
                    ol.d3(new po1(bw1Var, tL_error, tL_messages_editMessage, b3));
                    break;
                } else {
                    bw1Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                bw1 bw1Var2 = (bw1) obj3;
                long[] jArr = (long[]) obj;
                ol.r((cp1) obj2);
                bw1Var2.v5.k.voiceTranscriptionRated = true;
                pj7 messagesStorage = bw1Var2.getMessagesStorage();
                messagesStorage.a.c(new ub7(messagesStorage, bw1Var2.v5.e1(), t87.B0(bw1Var2.v5.k), (TLObject) bw1Var2.v5.k, (byte) 11));
                ol.e3(new ho1(bw1Var2, b2), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                ol.d3(new pe7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 22));
                break;
            case 19:
                ol.d3(new po1((th2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 23));
                break;
            case 20:
                ol.d3(new pe7(obj3, tL_error, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                rl3 rl3Var = (rl3) obj3;
                rl3Var.getClass();
                ol.d3(new pe7((Object) rl3Var, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 27));
                break;
            case 22:
                ol.d3(new ti3((rl3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b4));
                break;
            case 23:
                ol.d3(new cp1((o34) obj3, (pd[]) obj2, tLObject, (sfd) obj, false, (byte) 15));
                break;
            case 24:
                ol.d3(new cp1((l44) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                break;
            case 25:
                ol.d3(new ph4((dk4) obj3, (pd) obj2, (fg7) obj, b3));
                break;
            case 26:
                ol.d3(new ph4(obj3, obj2, obj, (byte) 4));
                break;
            case 27:
                ol.d3(new c05(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 0));
                break;
            default:
                ed5 ed5Var = (ed5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    ol.d3(new ji4(ed5Var, tL_error, b2));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                ol.d3(new z95(ed5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    zg7.s1(ed5Var.j1.a).X3(updates, false);
                    break;
                }
        }
    }

    public /* synthetic */ co0(qic qicVar, zg7 zg7Var, qic qicVar2, byte b) {
        this.a = b;
        this.c = qicVar;
        this.b = zg7Var;
        this.d = qicVar2;
    }

    public /* synthetic */ co0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
