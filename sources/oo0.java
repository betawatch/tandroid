// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oo0(li7 li7Var, tv0 tv0Var, wn0 wn0Var) {
        this.a = (byte) 3;
        this.b = li7Var;
        this.c = tv0Var;
        this.d = wn0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        final byte b4 = 1;
        final byte b5 = 0;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                am.f3(new vf7(tL_error, (xkc) obj3, tLObject, (li7) obj, (xkc) obj2, (byte) 3));
                break;
            case 1:
                am.f3(new vf7(tL_error, (xkc) obj3, tLObject, (li7) obj, (xkc) obj2, (byte) 2));
                break;
            case 2:
                cp0 cp0Var = (cp0) obj3;
                li7 li7Var = (li7) obj;
                fp0 fp0Var = (fp0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        li7Var.Z3((TLRPC.Updates) tLObject, false);
                        am.f3(new tz(fp0Var, (byte) 19));
                        break;
                    }
                } else {
                    am.f3(new d40(cp0Var, tL_error, (byte) 11));
                    break;
                }
                break;
            case 3:
                am.f3(new vf7(tLObject, (li7) obj, (tv0) obj3, (wn0) obj2, tL_error));
                break;
            case 4:
                am.f3(new bf7((up0) obj3, (CountDownLatch) obj2, tLObject, (kp0) obj, (byte) 11));
                break;
            case 5:
                am.f3(new bf7((up0) obj3, (CountDownLatch) obj2, tLObject, (kp0) obj, (byte) 10));
                break;
            case 6:
                am.f3(new bf7((l61) obj3, tLObject, (vy0) obj2, (zu0) obj, (byte) 14));
                break;
            case 7:
                am.f3(new vf7(obj3, (Object) tL_error, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                am.f3(new vf7((zw0) obj3, tLObject, (String[]) obj2, tL_error, (ce) obj));
                break;
            case 9:
                am.f3(new bf7((a61) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (mx1) obj, (byte) 16));
                break;
            case 10:
                final eg1 eg1Var = (eg1) obj3;
                final ce ceVar = (ce) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                eg1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            am.f3(new bf7(eg1Var, ceVar, tL_error, updateusername, (byte) 22));
                            break;
                        } else {
                            am.f3(new Runnable() { // from class: sf1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    ce ceVar2 = ceVar;
                                    eg1 eg1Var2 = eg1Var;
                                    eg1Var2.getClass();
                                    switch (b6) {
                                        case 0:
                                            try {
                                                ceVar2.dismiss();
                                            } catch (Exception e) {
                                                lf4.g(e, true);
                                            }
                                            eg1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                ceVar2.dismiss();
                                            } catch (Exception e2) {
                                                lf4.g(e2, true);
                                            }
                                            eg1Var2.n0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        am.f3(new Runnable() { // from class: sf1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b5;
                                ce ceVar2 = ceVar;
                                eg1 eg1Var2 = eg1Var;
                                eg1Var2.getClass();
                                switch (b6) {
                                    case 0:
                                        try {
                                            ceVar2.dismiss();
                                        } catch (Exception e) {
                                            lf4.g(e, true);
                                        }
                                        eg1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            ceVar2.dismiss();
                                        } catch (Exception e2) {
                                            lf4.g(e2, true);
                                        }
                                        eg1Var2.n0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    am.f3(new xw0(eg1Var, ceVar, (TLRPC.User) tLObject, (byte) 14));
                    break;
                }
            case 11:
                am.f3(new vf7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 13));
                break;
            case 12:
                am.f3(new bf7((ci1) obj3, (CountDownLatch) obj2, tLObject, (zh1) obj, (byte) 26));
                break;
            case 13:
                am.f3(new bf7((ci1) obj3, (CountDownLatch) obj2, tLObject, (zh1) obj, (byte) 25));
                break;
            case 14:
                am.f3(new vf7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 16));
                break;
            case 15:
                am.f3(new bf7((hw1) obj3, (mr1) obj2, tLObject, (qv0) obj, (byte) 28));
                break;
            case 16:
                hw1 hw1Var = (hw1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                am.f3(new gj0((ce[]) obj2, b3));
                if (tL_error != null) {
                    am.f3(new wo1(hw1Var, tL_error, tL_messages_editMessage, b2));
                    break;
                } else {
                    hw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                hw1 hw1Var2 = (hw1) obj3;
                long[] jArr = (long[]) obj;
                am.r((lp1) obj2);
                hw1Var2.v5.k.voiceTranscriptionRated = true;
                zk7 messagesStorage = hw1Var2.getMessagesStorage();
                messagesStorage.a.b(new gd7(messagesStorage, hw1Var2.v5.f1(), ca7.B0(hw1Var2.v5.k), (TLObject) hw1Var2.v5.k, (byte) 11));
                am.g3(new po1(hw1Var2, (byte) 23), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                am.f3(new vf7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 22));
                break;
            case 19:
                am.f3(new wo1(obj3, obj2, obj, (byte) 22));
                break;
            case 20:
                am.f3(new vf7(obj3, (Object) tL_error, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                am3 am3Var = (am3) obj3;
                am3Var.getClass();
                am.f3(new vf7((byte) 27, (Object) am3Var, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 22:
                am.f3(new ej3((am3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b4));
                break;
            case 23:
                am.f3(new lp1((v34) obj3, (ce[]) obj2, tLObject, (xhd) obj, false, (byte) 15));
                break;
            case 24:
                am.f3(new lp1((s44) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                break;
            case 25:
                am.f3(new qi4((tk4) obj3, (ce) obj2, (qh7) obj, b2));
                break;
            case 26:
                am.f3(new qi4((xq4) obj3, (e) obj2, (ArrayList) obj, b3));
                break;
            case 27:
                am.f3(new v15(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 0));
                break;
            case 28:
                xe5 xe5Var = (xe5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    am.f3(new ci4(xe5Var, tL_error, (byte) 26));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                am.f3(new tb5(xe5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    li7.s1(xe5Var.j1.a).Z3(updates, false);
                    break;
                }
            default:
                am.f3(new v15(obj3, obj2, tLObject, (TLObject) obj, tL_error, (byte) 5));
                break;
        }
    }

    public /* synthetic */ oo0(xkc xkcVar, li7 li7Var, xkc xkcVar2, byte b) {
        this.a = b;
        this.c = xkcVar;
        this.b = li7Var;
        this.d = xkcVar2;
    }

    public /* synthetic */ oo0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
