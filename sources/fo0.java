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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fo0(ye7 ye7Var, kv0 kv0Var, nn0 nn0Var) {
        this.a = (byte) 3;
        this.b = ye7Var;
        this.c = kv0Var;
        this.d = nn0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                hm.c3(new pc7(tL_error, (rfc) obj3, tLObject, (ye7) obj, (rfc) obj2, (byte) 3));
                break;
            case 1:
                hm.c3(new pc7(tL_error, (rfc) obj3, tLObject, (ye7) obj, (rfc) obj2, (byte) 2));
                break;
            case 2:
                to0 to0Var = (to0) obj3;
                ye7 ye7Var = (ye7) obj;
                wo0 wo0Var = (wo0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        ye7Var.Z3((TLRPC.Updates) tLObject, false);
                        hm.c3(new f00(wo0Var, (byte) 18));
                        break;
                    }
                } else {
                    hm.c3(new x30(to0Var, tL_error, (byte) 11));
                    break;
                }
                break;
            case 3:
                hm.c3(new pc7(tLObject, (ye7) obj, (kv0) obj3, (nn0) obj2, tL_error));
                break;
            case 4:
                hm.c3(new rb7((lp0) obj3, (CountDownLatch) obj2, tLObject, (bp0) obj, (byte) 11));
                break;
            case 5:
                hm.c3(new rb7((lp0) obj3, (CountDownLatch) obj2, tLObject, (bp0) obj, (byte) 10));
                break;
            case 6:
                hm.c3(new rb7((c61) obj3, tLObject, (my0) obj2, (qu0) obj, (byte) 14));
                break;
            case 7:
                hm.c3(new pc7(obj3, tL_error, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                hm.c3(new pc7((qw0) obj3, tLObject, (String[]) obj2, tL_error, (ie) obj));
                break;
            case 9:
                hm.c3(new rb7((r51) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (ix1) obj, (byte) 16));
                break;
            case 10:
                final vf1 vf1Var = (vf1) obj3;
                final ie ieVar = (ie) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                vf1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            hm.c3(new rb7(vf1Var, ieVar, tL_error, updateusername, (byte) 22));
                            break;
                        } else {
                            hm.c3(new Runnable() { // from class: jf1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b2;
                                    ie ieVar2 = ieVar;
                                    vf1 vf1Var2 = vf1Var;
                                    vf1Var2.getClass();
                                    switch (b4) {
                                        case 0:
                                            try {
                                                ieVar2.dismiss();
                                            } catch (Exception e) {
                                                fd4.g(e, true);
                                            }
                                            vf1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                ieVar2.dismiss();
                                            } catch (Exception e2) {
                                                fd4.g(e2, true);
                                            }
                                            vf1Var2.m0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        hm.c3(new Runnable() { // from class: jf1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                ie ieVar2 = ieVar;
                                vf1 vf1Var2 = vf1Var;
                                vf1Var2.getClass();
                                switch (b4) {
                                    case 0:
                                        try {
                                            ieVar2.dismiss();
                                        } catch (Exception e) {
                                            fd4.g(e, true);
                                        }
                                        vf1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            ieVar2.dismiss();
                                        } catch (Exception e2) {
                                            fd4.g(e2, true);
                                        }
                                        vf1Var2.m0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    hm.c3(new tv0(vf1Var, ieVar, (TLRPC.User) tLObject, (byte) 15));
                    break;
                }
            case 11:
                hm.c3(new pc7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 13));
                break;
            case 12:
                hm.c3(new rb7((th1) obj3, (CountDownLatch) obj2, tLObject, (qh1) obj, (byte) 26));
                break;
            case 13:
                hm.c3(new rb7((th1) obj3, (CountDownLatch) obj2, tLObject, (qh1) obj, (byte) 25));
                break;
            case 14:
                hm.c3(new pc7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 16));
                break;
            case 15:
                hm.c3(new rb7((zv1) obj3, (cr1) obj2, tLObject, (hv0) obj, (byte) 28));
                break;
            case 16:
                zv1 zv1Var = (zv1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                byte b4 = 3;
                hm.c3(new xi0((ie[]) obj2, b4));
                if (tL_error != null) {
                    hm.c3(new oo1(zv1Var, tL_error, tL_messages_editMessage, b4));
                    break;
                } else {
                    zv1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                zv1 zv1Var2 = (zv1) obj3;
                long[] jArr = (long[]) obj;
                hm.r((bp1) obj2);
                zv1Var2.v5.k.voiceTranscriptionRated = true;
                nh7 messagesStorage = zv1Var2.getMessagesStorage();
                messagesStorage.a.c(new u97(messagesStorage, zv1Var2.v5.e1(), s67.B0(zv1Var2.v5.k), (TLObject) zv1Var2.v5.k, (byte) 11));
                hm.d3(new go1(zv1Var2, (byte) 21), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                hm.c3(new pc7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 22));
                break;
            case 19:
                hm.c3(new oo1((jh2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 24));
                break;
            case 20:
                hm.c3(new pc7(obj3, tL_error, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                bl3 bl3Var = (bl3) obj3;
                bl3Var.getClass();
                hm.c3(new pc7((Object) bl3Var, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 27));
                break;
            case 22:
                hm.c3(new ei3((bl3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b2));
                break;
            case 23:
                hm.c3(new bp1((q24) obj3, (ie[]) obj2, tLObject, (jcd) obj, false, (byte) 15));
                break;
            case 24:
                hm.c3(new bp1((n34) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                break;
            case 25:
                hm.c3(new wf4(obj3, obj2, obj, (byte) 4));
                break;
            case 26:
                hm.c3(new wf4(obj3, obj2, obj, (byte) 5));
                break;
            case 27:
                hm.c3(new my4(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 0));
                break;
            case 28:
                db5 db5Var = (db5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    hm.c3(new vf4(db5Var, tL_error, (byte) 22));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                hm.c3(new y75(db5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    ye7.t1(db5Var.n1.a).Z3(updates, false);
                    break;
                }
            default:
                hm.c3(new my4(obj3, obj2, tLObject, (TLObject) obj, tL_error, (byte) 5));
                break;
        }
    }

    public /* synthetic */ fo0(rfc rfcVar, ye7 ye7Var, rfc rfcVar2, byte b) {
        this.a = b;
        this.c = rfcVar;
        this.b = ye7Var;
        this.d = rfcVar2;
    }

    public /* synthetic */ fo0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
