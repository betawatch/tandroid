// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_updateUsername;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dq0(cq7 cq7Var, fx0 fx0Var, mp0 mp0Var) {
        this.a = (byte) 3;
        this.b = cq7Var;
        this.c = fx0Var;
        this.d = mp0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 4;
        final byte b4 = 1;
        final byte b5 = 0;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                cn.g3(new rn7(tL_error, (cxc) obj3, tLObject, (cq7) obj, (cxc) obj2, (byte) 3));
                break;
            case 1:
                cn.g3(new rn7(tL_error, (cxc) obj3, tLObject, (cq7) obj, (cxc) obj2, (byte) 2));
                break;
            case 2:
                rq0 rq0Var = (rq0) obj3;
                cq7 cq7Var = (cq7) obj;
                uq0 uq0Var = (uq0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        cq7Var.e4((TLRPC.Updates) tLObject, false);
                        cn.g3(new h00(uq0Var, (byte) 20));
                        break;
                    }
                } else {
                    cn.g3(new a30(rq0Var, tL_error, (byte) 13));
                    break;
                }
                break;
            case 3:
                cn.g3(new rn7(tLObject, (cq7) obj, (fx0) obj3, (mp0) obj2, tL_error));
                break;
            case 4:
                cn.g3(new xl7((jr0) obj3, (CountDownLatch) obj2, tLObject, (zq0) obj, (byte) 11));
                break;
            case 5:
                cn.g3(new xl7((jr0) obj3, (CountDownLatch) obj2, tLObject, (zq0) obj, (byte) 10));
                break;
            case 6:
                cn.g3(new xl7((d81) obj3, tLObject, (h01) obj2, (lw0) obj, (byte) 14));
                break;
            case 7:
                cn.g3(new rn7((byte) 5, obj3, obj2, obj, (Object) tLObject, tL_error));
                break;
            case 8:
                cn.g3(new rn7((ly0) obj3, tLObject, (String[]) obj2, tL_error, (ef) obj));
                break;
            case 9:
                cn.g3(new xl7((p71) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (gz1) obj, (byte) 16));
                break;
            case 10:
                final yh1 yh1Var = (yh1) obj3;
                final ef efVar = (ef) obj2;
                TLMethod_account_updateUsername tLMethod_account_updateUsername = (TLMethod_account_updateUsername) obj;
                yh1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            cn.g3(new xl7(yh1Var, efVar, tL_error, tLMethod_account_updateUsername, (byte) 22));
                            break;
                        } else {
                            cn.g3(new Runnable() { // from class: mh1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    ef efVar2 = efVar;
                                    yh1 yh1Var2 = yh1Var;
                                    yh1Var2.getClass();
                                    switch (b6) {
                                        case 0:
                                            try {
                                                efVar2.dismiss();
                                            } catch (Exception e) {
                                                rk4.g(e, true);
                                            }
                                            yh1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                efVar2.dismiss();
                                            } catch (Exception e2) {
                                                rk4.g(e2, true);
                                            }
                                            yh1Var2.t0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        cn.g3(new Runnable() { // from class: mh1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b5;
                                ef efVar2 = efVar;
                                yh1 yh1Var2 = yh1Var;
                                yh1Var2.getClass();
                                switch (b6) {
                                    case 0:
                                        try {
                                            efVar2.dismiss();
                                        } catch (Exception e) {
                                            rk4.g(e, true);
                                        }
                                        yh1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            efVar2.dismiss();
                                        } catch (Exception e2) {
                                            rk4.g(e2, true);
                                        }
                                        yh1Var2.t0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    cn.g3(new jy0(yh1Var, efVar, (TLRPC.User) tLObject, (byte) 14));
                    break;
                }
            case 11:
                cn.g3(new rn7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 13));
                break;
            case 12:
                cn.g3(new xl7((vj1) obj3, (CountDownLatch) obj2, tLObject, (sj1) obj, (byte) 26));
                break;
            case 13:
                cn.g3(new xl7((vj1) obj3, (CountDownLatch) obj2, tLObject, (sj1) obj, (byte) 25));
                break;
            case 14:
                cn.g3(new rn7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 16));
                break;
            case 15:
                cn.g3(new xl7((wx1) obj3, (at1) obj2, tLObject, (cx0) obj, (byte) 28));
                break;
            case 16:
                wx1 wx1Var = (wx1) obj3;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) obj;
                cn.g3(new sk0((ef[]) obj2, b2));
                if (tL_error != null) {
                    cn.g3(new hr1(wx1Var, tL_error, tLMethod_messages_editMessage, b5));
                    break;
                } else {
                    wx1Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                wx1 wx1Var2 = (wx1) obj3;
                long[] jArr = (long[]) obj;
                cn.r((br1) obj2);
                wx1Var2.z5.k.voiceTranscriptionRated = true;
                wx1Var2.getMessagesStorage().h2(qh7.E0(wx1Var2.z5.k), wx1Var2.z5.i1(), wx1Var2.z5.k);
                cn.h3(new fq1(wx1Var2, (byte) 24), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                cn.g3(new rn7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 22));
                break;
            case 19:
                cn.g3(new hr1((sk2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 22));
                break;
            case 20:
                cn.g3(new rn7((byte) 26, obj3, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 21:
                eq3 eq3Var = (eq3) obj3;
                eq3Var.getClass();
                cn.g3(new rn7((Object) eq3Var, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 27));
                break;
            case 22:
                cn.g3(new in3((eq3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b4));
                break;
            case 23:
                cn.g3(new br1((k84) obj3, (ef[]) obj2, tLObject, (wvd) obj, (byte) 13));
                break;
            case 24:
                cn.g3(new br1((h94) obj3, (TLMethod_messages_getStickers) obj2, tLObject, (Runnable) obj, (byte) 14));
                break;
            case 25:
                cn.g3(new on4((eq4) obj3, (ef) obj2, (ip7) obj, b2));
                break;
            case 26:
                cn.g3(new on4((lw4) obj3, (e) obj2, (ArrayList) obj, b3));
                break;
            case 27:
                cn.g3(new m75(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 1));
                break;
            case 28:
                ul5 ul5Var = (ul5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    cn.g3(new af5(ul5Var, tL_error, b3));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                cn.g3(new br1(ul5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 29));
                            } else {
                                i++;
                            }
                        }
                    }
                    cq7.w1(ul5Var.m1.a).e4(updates, false);
                    break;
                }
            default:
                cn.g3(new m75((ul5) obj3, (ef) obj2, tLObject, (TLMethod_phone_exportGroupCallInvite) obj, tL_error));
                break;
        }
    }

    public /* synthetic */ dq0(cxc cxcVar, cq7 cq7Var, cxc cxcVar2, byte b) {
        this.a = b;
        this.c = cxcVar;
        this.b = cq7Var;
        this.d = cxcVar2;
    }

    public /* synthetic */ dq0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
