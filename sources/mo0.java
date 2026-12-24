// default package

import android.os.SystemClock;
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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ mo0(pk7 pk7Var, pv0 pv0Var, un0 un0Var) {
        this.a = (byte) 3;
        this.b = pk7Var;
        this.c = pv0Var;
        this.d = un0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 3;
        final byte b3 = 1;
        final byte b4 = 0;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                bm.g3(new di7(tL_error, (cqc) obj3, tLObject, (pk7) obj, (cqc) obj2, (byte) 3));
                break;
            case 1:
                bm.g3(new di7(tL_error, (cqc) obj3, tLObject, (pk7) obj, (cqc) obj2, (byte) 2));
                break;
            case 2:
                ap0 ap0Var = (ap0) obj3;
                pk7 pk7Var = (pk7) obj;
                dp0 dp0Var = (dp0) obj2;
                if (tL_error == null) {
                    if (tLObject != null) {
                        pk7Var.b4((TLRPC.Updates) tLObject, false);
                        bm.g3(new vz(dp0Var, (byte) 19));
                        break;
                    }
                } else {
                    bm.g3(new d40(ap0Var, tL_error, (byte) 11));
                    break;
                }
                break;
            case 3:
                bm.g3(new di7(tLObject, (pk7) obj, (pv0) obj3, (un0) obj2, tL_error));
                break;
            case 4:
                bm.g3(new og7((sp0) obj3, (CountDownLatch) obj2, tLObject, (ip0) obj, (byte) 11));
                break;
            case 5:
                bm.g3(new og7((sp0) obj3, (CountDownLatch) obj2, tLObject, (ip0) obj, (byte) 10));
                break;
            case 6:
                bm.g3(new og7((l61) obj3, tLObject, (ry0) obj2, (vu0) obj, (byte) 14));
                break;
            case 7:
                bm.g3(new di7((byte) 5, obj3, obj2, obj, (Object) tLObject, tL_error));
                break;
            case 8:
                bm.g3(new di7((vw0) obj3, tLObject, (String[]) obj2, tL_error, (de) obj));
                break;
            case 9:
                bm.g3(new og7((x51) obj3, tLObject, (TL_account.TL_businessChatLink) obj2, (gx1) obj, (byte) 16));
                break;
            case 10:
                final fg1 fg1Var = (fg1) obj3;
                final de deVar = (de) obj2;
                TLMethod_account_updateUsername tLMethod_account_updateUsername = (TLMethod_account_updateUsername) obj;
                fg1Var.getClass();
                if (tL_error != null) {
                    if (!"USERNAME_NOT_MODIFIED".equals(tL_error.text)) {
                        if (!"USERNAME_PURCHASE_AVAILABLE".equals(tL_error.text) && !"USERNAME_INVALID".equals(tL_error.text)) {
                            bm.g3(new og7(fg1Var, deVar, tL_error, tLMethod_account_updateUsername, (byte) 22));
                            break;
                        } else {
                            bm.g3(new Runnable() { // from class: tf1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b3;
                                    de deVar2 = deVar;
                                    fg1 fg1Var2 = fg1Var;
                                    fg1Var2.getClass();
                                    switch (b5) {
                                        case 0:
                                            try {
                                                deVar2.dismiss();
                                            } catch (Exception e) {
                                                zf4.g(e, true);
                                            }
                                            fg1Var2.finishFragment();
                                            break;
                                        default:
                                            try {
                                                deVar2.dismiss();
                                            } catch (Exception e2) {
                                                zf4.g(e2, true);
                                            }
                                            fg1Var2.m0();
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        bm.g3(new Runnable() { // from class: tf1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                de deVar2 = deVar;
                                fg1 fg1Var2 = fg1Var;
                                fg1Var2.getClass();
                                switch (b5) {
                                    case 0:
                                        try {
                                            deVar2.dismiss();
                                        } catch (Exception e) {
                                            zf4.g(e, true);
                                        }
                                        fg1Var2.finishFragment();
                                        break;
                                    default:
                                        try {
                                            deVar2.dismiss();
                                        } catch (Exception e2) {
                                            zf4.g(e2, true);
                                        }
                                        fg1Var2.m0();
                                        break;
                                }
                            }
                        });
                        break;
                    }
                } else {
                    bm.g3(new tw0(fg1Var, deVar, (TLRPC.User) tLObject, (byte) 14));
                    break;
                }
                break;
            case 11:
                bm.g3(new di7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 13));
                break;
            case 12:
                bm.g3(new og7((ci1) obj3, (CountDownLatch) obj2, tLObject, (zh1) obj, (byte) 26));
                break;
            case 13:
                bm.g3(new og7((ci1) obj3, (CountDownLatch) obj2, tLObject, (zh1) obj, (byte) 25));
                break;
            case 14:
                bm.g3(new di7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 16));
                break;
            case 15:
                bm.g3(new og7((zv1) obj3, (er1) obj2, tLObject, (mv0) obj, (byte) 28));
                break;
            case 16:
                zv1 zv1Var = (zv1) obj3;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) obj;
                bm.g3(new gj0((de[]) obj2, b2));
                if (tL_error != null) {
                    bm.g3(new op1(zv1Var, tL_error, tLMethod_messages_editMessage, b4));
                    break;
                } else {
                    zv1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 17:
                zv1 zv1Var2 = (zv1) obj3;
                long[] jArr = (long[]) obj;
                bm.r((hp1) obj2);
                zv1Var2.w5.k.voiceTranscriptionRated = true;
                zv1Var2.getMessagesStorage().h2(fc7.E0(zv1Var2.w5.k), zv1Var2.w5.i1(), zv1Var2.w5.k);
                bm.h3(new ko1(zv1Var2, (byte) 24), jArr[0] > 0 ? Math.max(0L, 300 - (SystemClock.elapsedRealtime() - jArr[0])) : 0L);
                break;
            case 18:
                bm.g3(new di7((e) obj3, (String) obj2, tL_error, tLObject, (TLMethod) obj, (byte) 22));
                break;
            case 19:
                bm.g3(new op1((ni2) obj3, (TL_account.TL_connectedBot) obj2, (TL_account.TL_businessBotRecipients) obj, (byte) 22));
                break;
            case 20:
                bm.g3(new di7((byte) 26, obj3, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 21:
                om3 om3Var = (om3) obj3;
                om3Var.getClass();
                bm.g3(new di7((Object) om3Var, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 27));
                break;
            case 22:
                bm.g3(new qj3((om3) obj3, (TLRPC.TL_attachMenuBot) obj2, (LaunchActivity) obj, b3));
                break;
            case 23:
                bm.g3(new hp1((k44) obj3, (de[]) obj2, tLObject, (mnd) obj, false, (byte) 13));
                break;
            case 24:
                bm.g3(new hp1((h54) obj3, (TLMethod_messages_getStickers) obj2, tLObject, (Runnable) obj, false, (byte) 14));
                break;
            case 25:
                bm.g3(new ui4((fl4) obj3, (de) obj2, (vj7) obj, b2));
                break;
            case 26:
                bm.g3(new ui4(obj3, obj2, obj, (byte) 4));
                break;
            case 27:
                bm.g3(new n25(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 1));
                break;
            case 28:
                jg5 jg5Var = (jg5) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj;
                if (tLObject == null) {
                    bm.g3(new pi4(jg5Var, tL_error, (byte) 26));
                    break;
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = 0;
                    while (true) {
                        if (i < updates.updates.size()) {
                            TLRPC.Update update = updates.updates.get(i);
                            if (update instanceof TL_update.TL_updateGroupCall) {
                                bm.g3(new hp1(jg5Var, chat, inputPeer, (TL_update.TL_updateGroupCall) update, (byte) 29));
                            } else {
                                i++;
                            }
                        }
                    }
                    pk7.u1(jg5Var.j1.a).b4(updates, false);
                    break;
                }
            default:
                bm.g3(new n25((jg5) obj3, (de) obj2, tLObject, (TLMethod_phone_exportGroupCallInvite) obj, tL_error));
                break;
        }
    }

    public /* synthetic */ mo0(cqc cqcVar, pk7 pk7Var, cqc cqcVar2, byte b) {
        this.a = b;
        this.c = cqcVar;
        this.b = pk7Var;
        this.d = cqcVar2;
    }

    public /* synthetic */ mo0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
