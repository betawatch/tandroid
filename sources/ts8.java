// default package

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ts8(boolean[] zArr, wu0 wu0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = wu0Var;
        this.c = userFull;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        t87 t87Var = null;
        r1 = null;
        r1 = null;
        pl1 pl1Var = null;
        t87Var = null;
        byte b = 2;
        char c = 1;
        switch (this.a) {
            case 0:
                ol.d3(new zt7((us8) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 9));
                break;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                pd pdVar = (pd) this.c;
                TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                ol.d3(new l27(privacySettingsActivity, pdVar, tLObject, setaccountttl, (byte) 27));
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                dw8 dw8Var = (dw8) this.d;
                RectF rectF = ProfileActivity.Z6;
                ol.d3(new zt7(profileActivity, tLObject, tL_username, dw8Var, tL_error, (byte) 11));
                break;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.Z6;
                ol.d3(new zt7(profileActivity2, tLObject, str, user, tL_error, (byte) 12));
                break;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.Z6;
                ol.d3(new zt7(profileActivity3, tLObject, userFull, tL_birthday, tL_error, (byte) 13));
                break;
            case 5:
                ol.d3(new vu8(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 6:
                ol.d3(new zt7((l69) this.b, tLObject, (ArrayList) this.c, (TLRPC.TL_messages_sendQuickReplyMessages) this.d, tL_error));
                break;
            case 7:
                ol.d3(new zt7((n7a) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                break;
            case 8:
                ol.d3(new zt7((laa) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 21));
                break;
            case 9:
                ol.d3(new vu8(this.b, (Object) tLObject, this.c, this.d, (byte) 17));
                break;
            case 10:
                dda ddaVar = (dda) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error != null) {
                    ol.d3(new lca(ddaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    break;
                } else {
                    ddaVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 11:
                ol.d3(new iba((dda) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                pd pdVar2 = (pd) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                ol.d3(new vu8((Object) sessionsActivity, (Object) pdVar2, (Object) tL_error, (Object) tL_authorization, (byte) 21));
                break;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                pd pdVar3 = (pd) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                ol.d3(new vu8((Object) sessionsActivity2, (Object) pdVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 20));
                break;
            case 14:
                ol.d3(new vu8(tLObject, (boolean[]) this.b, (wu0) this.d, (TLRPC.UserFull) this.c));
                break;
            case 15:
                q0b q0bVar = (q0b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                pd pdVar4 = (pd) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    zg7.s1(q0bVar.a).i4(messages_messages.users, false);
                    zg7.s1(q0bVar.a).b4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                t87Var = new t87(q0bVar.a, message, false, false);
                                t87Var.L5();
                            }
                        }
                    }
                }
                if (t87Var == null) {
                    ol.d3(new bd(pdVar4, (byte) 6));
                    break;
                } else {
                    ol.d3(new jya(q0bVar, pdVar4, t87Var, b));
                    break;
                }
                break;
            case 16:
                q0b q0bVar2 = (q0b) this.b;
                j11 j11Var = (j11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            ol.d3(new is9((Object) q0bVar2, (Object) j11Var, (Object) tL_error, (byte) 29));
                            break;
                        } else {
                            ol.d3(new zt6((Object) q0bVar2, (Object) j11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                            break;
                        }
                    }
                } else {
                    zg7.s1(q0bVar2.a).X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new is9((Object) q0bVar2, (Object) j11Var, (Object) tL_starGiftUnique, (byte) 28));
                    break;
                }
                break;
            case 17:
                ol.d3(new vu8(this.b, (Object) tLObject, this.c, this.d, (byte) 27));
                break;
            case 18:
                ol.d3(new zt7((c3b) this.b, tL_error, (jic) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 29));
                break;
            case 19:
                ol.d3(new zt7((c3b) this.b, tL_error, (ry4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                break;
            case 20:
                ol.d3(new zt7((c3b) this.b, tL_error, (gg2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 25));
                break;
            case 21:
                a7b a7bVar = (a7b) this.b;
                String str2 = (String) this.c;
                o7b o7bVar = (o7b) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        b7b b7bVar = a7bVar.r;
                        pl1Var = p7b.f0(jSONObject, b7bVar.i, b7bVar == a7bVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(a7bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                ol.d3(new aya((Object) a7bVar, (Object) pl1Var, (Object) str2, (Object) o7bVar, (byte) 2));
                break;
            case 22:
                ol.d3(new m2b((nab) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d, (byte) 2));
                break;
            case 23:
                ol.d3(new m2b((nfb) this.b, (pd) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 4));
                break;
            case 24:
                ol.d3(new m2b((rkb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 5));
                break;
            case 25:
                ol.d3(new aya(tLObject, (vtb) this.b, (wtb) this.c, (TLRPC.TL_theme) this.d));
                break;
            case 26:
                ol.d3(new aya(this.b, tLObject, this.c, this.d, (byte) 14));
                break;
            case 27:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    ol.d3(new cac(twoStepVerificationActivity, tL_error, b));
                    break;
                } else {
                    Utilities.e.c(new aya((Object) twoStepVerificationActivity, (Object) bArr, (Object) tLObject, (Object) bArr2, (byte) 19));
                    break;
                }
            case 28:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.d, tLObject, tL_error);
                break;
            default:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (trc) this.d, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ ts8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
