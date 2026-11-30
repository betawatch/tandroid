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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fn0(ce7 ce7Var, ku0 ku0Var, nm0 nm0Var) {
        this.a = (byte) 3;
        this.b = ce7Var;
        this.c = ku0Var;
        this.d = nm0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 21;
        final byte b3 = 1;
        final byte b4 = 0;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                gl.d3(new tb7(tL_error, (gfc) obj3, tLObject, (ce7) obj, (gfc) obj2, (byte) 3));
                break;
            case 1:
                gl.d3(new tb7(tL_error, (gfc) obj3, tLObject, (ce7) obj, (gfc) obj2, (byte) 2));
                break;
            case 2:
                tn0 tn0Var = (tn0) obj3;
                ce7 ce7Var = (ce7) obj;
                wn0 wn0Var = (wn0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        ce7Var.Y3((TLRPC.Updates) tLObject, false);
                        gl.d3(new oz(wn0Var, (byte) 16));
                        break;
                    }
                } else {
                    gl.d3(new z20(tn0Var, tL_error, (byte) 10));
                    break;
                }
                break;
            case 3:
                gl.d3(new tb7(tLObject, (ce7) obj, (ku0) obj3, (nm0) obj2, tL_error));
                break;
            case 4:
                gl.d3(new va7((lo0) obj3, (CountDownLatch) obj2, tLObject, (bo0) obj, (byte) 11));
                break;
            case 5:
                gl.d3(new va7((lo0) obj3, (CountDownLatch) obj2, tLObject, (bo0) obj, (byte) 10));
                break;
            case 6:
                gl.d3(new va7((d51) obj3, tLObject, (nx0) obj2, (qt0) obj, (byte) 14));
                break;
            case 7:
                gl.d3(new tb7(obj3, tL_error, obj2, obj, (Object) tLObject, (byte) 5));
                break;
            case 8:
                gl.d3(new tb7((rv0) obj3, tLObject, (String[]) obj2, tL_error, (hd) obj));
                break;
            case 9:
                gl.d3(new va7((s41) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (iw1) obj, (byte) 16));
                break;
            case 10:
                final xe1 xe1Var = (xe1) obj3;
                final hd hdVar = (hd) obj2;
                TL_account.updateUsername updateusername = (TL_account.updateUsername) obj;
                xe1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            gl.d3(new va7(xe1Var, hdVar, tL_error, updateusername, (byte) 22));
                            break;
                        } else {
                            gl.d3(new Runnable() { // from class: le1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b3;
                                    hd hdVar2 = hdVar;
                                    xe1 xe1Var2 = xe1Var;
                                    xe1Var2.getClass();
                                    switch (b5) {
                                        case 0:
                                            try {
                                                hdVar2.dismiss();
                                            } catch (Exception e) {
                                                yc4.g(e, true);
                                            }
                                            xe1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                hdVar2.dismiss();
                                            } catch (Exception e2) {
                                                yc4.g(e2, true);
                                            }
                                            xe1Var2.k0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        gl.d3(new Runnable() { // from class: le1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                hd hdVar2 = hdVar;
                                xe1 xe1Var2 = xe1Var;
                                xe1Var2.getClass();
                                switch (b5) {
                                    case 0:
                                        try {
                                            hdVar2.dismiss();
                                        } catch (Exception e) {
                                            yc4.g(e, true);
                                        }
                                        xe1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            hdVar2.dismiss();
                                        } catch (Exception e2) {
                                            yc4.g(e2, true);
                                        }
                                        xe1Var2.k0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    gl.d3(new tu0(xe1Var, hdVar, (TLRPC.User) tLObject, (byte) 15));
                    break;
                }
                break;
            case 11:
                gl.d3(new tb7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 13));
                break;
            case 12:
                gl.d3(new va7((vg1) obj3, (CountDownLatch) obj2, tLObject, (sg1) obj, (byte) 26));
                break;
            case 13:
                gl.d3(new va7((vg1) obj3, (CountDownLatch) obj2, tLObject, (sg1) obj, (byte) 25));
                break;
            case 14:
                gl.d3(new tb7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 16));
                break;
            case 15:
                gl.d3(new va7((cv1) obj3, (eq1) obj2, tLObject, (hu0) obj, (byte) 28));
                break;
            case 16:
                cv1 cv1Var = (cv1) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                byte b5 = 3;
                gl.d3(new xh0((hd[]) obj2, b5));
                if (tL_error != null) {
                    gl.d3(new qn1(cv1Var, tL_error, tL_messages_editMessage, b5));
                    break;
                } else {
                    cv1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                cv1 cv1Var2 = (cv1) obj3;
                long[] jArr = (long[]) obj;
                gl.r((co1) obj2);
                cv1Var2.v5.k.voiceTranscriptionRated = true;
                rg7 messagesStorage = cv1Var2.getMessagesStorage();
                messagesStorage.a.c(new y87(messagesStorage, cv1Var2.v5.e1(), y57.B0(cv1Var2.v5.k), (TLObject) cv1Var2.v5.k, (byte) 11));
                gl.e3(new in1(cv1Var2, b2), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                gl.d3(new tb7((e) obj3, (String) obj2, tL_error, tLObject, (TLObject) obj, (byte) 22));
                break;
            case 19:
                gl.d3(new qn1((mg2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 24));
                break;
            case 20:
                gl.d3(new tb7(obj3, tL_error, (Object) tLObject, obj2, obj, (byte) 26));
                break;
            case 21:
                dk3 dk3Var = (dk3) obj3;
                dk3Var.getClass();
                gl.d3(new tb7((Object) dk3Var, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 27));
                break;
            case 22:
                gl.d3(new eh3((dk3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b3));
                break;
            case 23:
                gl.d3(new co1((u14) obj3, (hd[]) obj2, tLObject, (wbd) obj, false, (byte) 15));
                break;
            case 24:
                gl.d3(new co1((r24) obj3, (TLRPC.TL_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 16));
                break;
            case 25:
                gl.d3(new of4(obj3, obj2, obj, (byte) 4));
                break;
            case 26:
                gl.d3(new of4(obj3, obj2, obj, (byte) 5));
                break;
            case 27:
                gl.d3(new qx4(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 0));
                break;
            default:
                ha5 ha5Var = (ha5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    gl.d3(new pf4(ha5Var, tL_error, b2));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                gl.d3(new d75(ha5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 0));
                            } else {
                                i++;
                            }
                        }
                    }
                    ce7.s1(ha5Var.n1.a).Y3(updates, false);
                    break;
                }
        }
    }

    public /* synthetic */ fn0(gfc gfcVar, ce7 ce7Var, gfc gfcVar2, byte b) {
        this.a = b;
        this.c = gfcVar;
        this.b = ce7Var;
        this.d = gfcVar2;
    }

    public /* synthetic */ fn0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
