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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eq0(pq7 pq7Var, gx0 gx0Var, np0 np0Var) {
        this.a = (byte) 3;
        this.b = pq7Var;
        this.c = gx0Var;
        this.d = np0Var;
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
                cn.g3(new fo7(tL_error, (kyc) obj3, tLObject, (pq7) obj, (kyc) obj2, (byte) 3));
                break;
            case 1:
                cn.g3(new fo7(tL_error, (kyc) obj3, tLObject, (pq7) obj, (kyc) obj2, (byte) 2));
                break;
            case 2:
                sq0 sq0Var = (sq0) obj3;
                pq7 pq7Var = (pq7) obj;
                vq0 vq0Var = (vq0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        pq7Var.d4((TLRPC.Updates) tLObject, false);
                        cn.g3(new h00(vq0Var, (byte) 20));
                        break;
                    }
                } else {
                    cn.g3(new a30(sq0Var, tL_error, (byte) 13));
                    break;
                }
                break;
            case 3:
                cn.g3(new fo7(tLObject, (pq7) obj, (gx0) obj3, (np0) obj2, tL_error));
                break;
            case 4:
                cn.g3(new om7((kr0) obj3, (CountDownLatch) obj2, tLObject, (ar0) obj, (byte) 11));
                break;
            case 5:
                cn.g3(new om7((kr0) obj3, (CountDownLatch) obj2, tLObject, (ar0) obj, (byte) 10));
                break;
            case 6:
                cn.g3(new om7((f81) obj3, tLObject, (i01) obj2, (mw0) obj, (byte) 14));
                break;
            case 7:
                cn.g3(new fo7((byte) 5, obj3, obj2, obj, (Object) tLObject, tL_error));
                break;
            case 8:
                cn.g3(new fo7((my0) obj3, tLObject, (String[]) obj2, tL_error, (ef) obj));
                break;
            case 9:
                cn.g3(new om7((r71) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (iz1) obj, (byte) 16));
                break;
            case 10:
                final ai1 ai1Var = (ai1) obj3;
                final ef efVar = (ef) obj2;
                TLMethod_account_updateUsername tLMethod_account_updateUsername = (TLMethod_account_updateUsername) obj;
                ai1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            cn.g3(new om7(ai1Var, efVar, tL_error, tLMethod_account_updateUsername, (byte) 22));
                            break;
                        } else {
                            cn.g3(new Runnable() { // from class: oh1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b4;
                                    ef efVar2 = efVar;
                                    ai1 ai1Var2 = ai1Var;
                                    ai1Var2.getClass();
                                    switch (b6) {
                                        case 0:
                                            try {
                                                efVar2.dismiss();
                                            } catch (Exception e) {
                                                tk4.g(e, true);
                                            }
                                            ai1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                efVar2.dismiss();
                                            } catch (Exception e2) {
                                                tk4.g(e2, true);
                                            }
                                            ai1Var2.t0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        cn.g3(new Runnable() { // from class: oh1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b6 = b5;
                                ef efVar2 = efVar;
                                ai1 ai1Var2 = ai1Var;
                                ai1Var2.getClass();
                                switch (b6) {
                                    case 0:
                                        try {
                                            efVar2.dismiss();
                                        } catch (Exception e) {
                                            tk4.g(e, true);
                                        }
                                        ai1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            efVar2.dismiss();
                                        } catch (Exception e2) {
                                            tk4.g(e2, true);
                                        }
                                        ai1Var2.t0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    cn.g3(new ky0(ai1Var, efVar, (TLRPC.User) tLObject, (byte) 14));
                    break;
                }
            case 11:
                cn.g3(new fo7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 13));
                break;
            case 12:
                cn.g3(new om7((xj1) obj3, (CountDownLatch) obj2, tLObject, (uj1) obj, (byte) 26));
                break;
            case 13:
                cn.g3(new om7((xj1) obj3, (CountDownLatch) obj2, tLObject, (uj1) obj, (byte) 25));
                break;
            case 14:
                cn.g3(new fo7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 16));
                break;
            case 15:
                cn.g3(new om7((yx1) obj3, (ct1) obj2, tLObject, (dx0) obj, (byte) 28));
                break;
            case 16:
                yx1 yx1Var = (yx1) obj3;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) obj;
                cn.g3(new sk0((ef[]) obj2, b2));
                if (tL_error != null) {
                    cn.g3(new jr1(yx1Var, tL_error, tLMethod_messages_editMessage, b5));
                    break;
                } else {
                    yx1Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                yx1 yx1Var2 = (yx1) obj3;
                long[] jArr = (long[]) obj;
                cn.r((dr1) obj2);
                yx1Var2.z5.k.voiceTranscriptionRated = true;
                yx1Var2.getMessagesStorage().h2(fi7.E0(yx1Var2.z5.k), yx1Var2.z5.i1(), yx1Var2.z5.k);
                cn.h3(new hq1(yx1Var2, (byte) 24), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                cn.g3(new fo7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 22));
                break;
            case 19:
                cn.g3(new jr1((uk2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 22));
                break;
            case 20:
                cn.g3(new fo7((byte) 26, obj3, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 21:
                gq3 gq3Var = (gq3) obj3;
                gq3Var.getClass();
                cn.g3(new fo7((Object) gq3Var, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 27));
                break;
            case 22:
                cn.g3(new kn3((gq3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b4));
                break;
            case 23:
                cn.g3(new dr1((m84) obj3, (ef[]) obj2, tLObject, (fxd) obj, (byte) 13));
                break;
            case 24:
                cn.g3(new dr1((j94) obj3, (TLMethod_messages_getStickers) obj2, tLObject, (Runnable) obj, (byte) 14));
                break;
            case 25:
                cn.g3(new qn4((gq4) obj3, (ef) obj2, (vp7) obj, b2));
                break;
            case 26:
                cn.g3(new qn4((nw4) obj3, (e) obj2, (ArrayList) obj, b3));
                break;
            case 27:
                cn.g3(new p75(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 1));
                break;
            case 28:
                yl5 yl5Var = (yl5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    cn.g3(new ef5(yl5Var, tL_error, b3));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                cn.g3(new dr1(yl5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 29));
                            } else {
                                i++;
                            }
                        }
                    }
                    pq7.v1(yl5Var.m1.a).d4(updates, false);
                    break;
                }
            default:
                cn.g3(new p75((yl5) obj3, (ef) obj2, tLObject, (TLMethod_phone_exportGroupCallInvite) obj, tL_error));
                break;
        }
    }

    public /* synthetic */ eq0(kyc kycVar, pq7 pq7Var, kyc kycVar2, byte b) {
        this.a = b;
        this.c = kycVar;
        this.b = pq7Var;
        this.d = kycVar2;
    }

    public /* synthetic */ eq0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
