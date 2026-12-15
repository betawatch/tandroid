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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oo0(ij7 ij7Var, tv0 tv0Var, wn0 wn0Var) {
        this.a = (byte) 3;
        this.b = ij7Var;
        this.c = tv0Var;
        this.d = wn0Var;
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
                bm.f3(new sg7(tL_error, (qmc) obj3, tLObject, (ij7) obj, (qmc) obj2, (byte) 3));
                break;
            case 1:
                bm.f3(new sg7(tL_error, (qmc) obj3, tLObject, (ij7) obj, (qmc) obj2, (byte) 2));
                break;
            case 2:
                cp0 cp0Var = (cp0) obj3;
                ij7 ij7Var = (ij7) obj;
                fp0 fp0Var = (fp0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        ij7Var.Z3((TLRPC.Updates) tLObject, false);
                        bm.f3(new uz(fp0Var, (byte) 19));
                        break;
                    }
                } else {
                    bm.f3(new d40(cp0Var, tL_error, (byte) 11));
                    break;
                }
                break;
            case 3:
                bm.f3(new sg7(tLObject, (ij7) obj, (tv0) obj3, (wn0) obj2, tL_error));
                break;
            case 4:
                bm.f3(new yf7((up0) obj3, (CountDownLatch) obj2, tLObject, (kp0) obj, (byte) 11));
                break;
            case 5:
                bm.f3(new yf7((up0) obj3, (CountDownLatch) obj2, tLObject, (kp0) obj, (byte) 10));
                break;
            case 6:
                bm.f3(new yf7((o61) obj3, tLObject, (vy0) obj2, (zu0) obj, (byte) 14));
                break;
            case 7:
                bm.f3(new sg7(obj3, (Object) tL_error, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                bm.f3(new sg7((zw0) obj3, tLObject, (String[]) obj2, tL_error, (de) obj));
                break;
            case 9:
                bm.f3(new yf7((a61) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (mx1) obj, (byte) 16));
                break;
            case 10:
                final ig1 ig1Var = (ig1) obj3;
                final de deVar = (de) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                ig1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            bm.f3(new yf7(ig1Var, deVar, tL_error, updateusername, (byte) 22));
                            break;
                        } else {
                            bm.f3(new Runnable() { // from class: wf1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b2;
                                    de deVar2 = deVar;
                                    ig1 ig1Var2 = ig1Var;
                                    ig1Var2.getClass();
                                    switch (b4) {
                                        case 0:
                                            try {
                                                deVar2.dismiss();
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                            }
                                            ig1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                deVar2.dismiss();
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                            }
                                            ig1Var2.n0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        bm.f3(new Runnable() { // from class: wf1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                de deVar2 = deVar;
                                ig1 ig1Var2 = ig1Var;
                                ig1Var2.getClass();
                                switch (b4) {
                                    case 0:
                                        try {
                                            deVar2.dismiss();
                                        } catch (Exception e) {
                                            zf4.g(e, true);
                                        }
                                        ig1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            deVar2.dismiss();
                                        } catch (Exception e2) {
                                            zf4.g(e2, true);
                                        }
                                        ig1Var2.n0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    bm.f3(new xw0(ig1Var, deVar, (TLRPC.User) tLObject, (byte) 14));
                    break;
                }
            case 11:
                bm.f3(new sg7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 13));
                break;
            case 12:
                bm.f3(new yf7((fi1) obj3, (CountDownLatch) obj2, tLObject, (ci1) obj, (byte) 26));
                break;
            case 13:
                bm.f3(new yf7((fi1) obj3, (CountDownLatch) obj2, tLObject, (ci1) obj, (byte) 25));
                break;
            case 14:
                bm.f3(new sg7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 16));
                break;
            case 15:
                bm.f3(new yf7((gw1) obj3, (kr1) obj2, tLObject, (qv0) obj, (byte) 28));
                break;
            case 16:
                gw1 gw1Var = (gw1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                bm.f3(new gj0((de[]) obj2, (byte) 3));
                if (tL_error != null) {
                    bm.f3(new ip1(gw1Var, tL_error, tL_messages_editMessage, b3));
                    break;
                } else {
                    gw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                gw1 gw1Var2 = (gw1) obj3;
                long[] jArr = (long[]) obj;
                bm.r((kp1) obj2);
                gw1Var2.v5.k.voiceTranscriptionRated = true;
                gw1Var2.getMessagesStorage().g2(xa7.B0(gw1Var2.v5.k), gw1Var2.v5.f1(), gw1Var2.v5.k);
                bm.g3(new oo1(gw1Var2, (byte) 23), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                bm.f3(new sg7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 22));
                break;
            case 19:
                bm.f3(new ip1((ni2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 21));
                break;
            case 20:
                bm.f3(new sg7(obj3, (Object) tL_error, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                nm3 nm3Var = (nm3) obj3;
                nm3Var.getClass();
                bm.f3(new sg7((byte) 27, (Object) nm3Var, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 22:
                bm.f3(new qj3((nm3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b2));
                break;
            case 23:
                bm.f3(new kp1((j44) obj3, (de[]) obj2, tLObject, (rjd) obj, false, (byte) 15));
                break;
            case 24:
                bm.f3(new kp1((g54) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                break;
            case 25:
                bm.f3(new mj4((fl4) obj3, (de) obj2, (ni7) obj, b2));
                break;
            case 26:
                bm.f3(new mj4(obj3, obj2, obj, (byte) 2));
                break;
            case 27:
                bm.f3(new j25(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 0));
                break;
            case 28:
                sf5 sf5Var = (sf5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    bm.f3(new pi4(sf5Var, tL_error, (byte) 25));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                bm.f3(new eb5(sf5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 1));
                            } else {
                                i++;
                            }
                        }
                    }
                    ij7.s1(sf5Var.j1.a).Z3(updates, false);
                    break;
                }
            default:
                bm.f3(new j25(obj3, obj2, tLObject, (TLObject) obj, tL_error, (byte) 5));
                break;
        }
    }

    public /* synthetic */ oo0(qmc qmcVar, ij7 ij7Var, qmc qmcVar2, byte b) {
        this.a = b;
        this.c = qmcVar;
        this.b = ij7Var;
        this.d = qmcVar2;
    }

    public /* synthetic */ oo0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
