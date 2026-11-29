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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dq8(Object obj, Object obj2, ie ieVar, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = ieVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 26;
        s67 s67Var = null;
        r2 = null;
        r2 = null;
        ol1 ol1Var = null;
        s67Var = null;
        char c = 1;
        switch (this.a) {
            case 0:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                ie ieVar = (ie) this.c;
                TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                hm.c3(new l07(privacySettingsActivity, ieVar, tLObject, setaccountttl, (byte) 26));
                break;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                jt8 jt8Var = (jt8) this.d;
                RectF rectF = ProfileActivity.e7;
                hm.c3(new hr7(profileActivity, tLObject, tL_username, jt8Var, tL_error, (byte) 11));
                break;
            case 2:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.e7;
                hm.c3(new hr7(profileActivity2, tLObject, str, user, tL_error, (byte) 12));
                break;
            case 3:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.e7;
                hm.c3(new hr7(profileActivity3, tLObject, userFull, tL_birthday, tL_error, (byte) 13));
                break;
            case 4:
                hm.c3(new as8(this.b, (Object) tLObject, this.c, this.d, (byte) 2));
                break;
            case 5:
                hm.c3(new hr7((q39) this.b, tLObject, (ArrayList) this.c, (TLRPC.TL_messages_sendQuickReplyMessages) this.d, tL_error));
                break;
            case 6:
                hm.c3(new hr7((u4a) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                break;
            case 7:
                hm.c3(new hr7((s7a) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 21));
                break;
            case 8:
                hm.c3(new as8(this.b, (Object) tLObject, this.c, this.d, (byte) 16));
                break;
            case 9:
                jaa jaaVar = (jaa) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error != null) {
                    hm.c3(new r9a(jaaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    break;
                } else {
                    jaaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 10:
                hm.c3(new p8a((jaa) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 11:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                ie ieVar2 = (ie) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                hm.c3(new as8((Object) sessionsActivity, (Object) ieVar2, (Object) tL_error, (Object) tL_authorization, (byte) 20));
                break;
            case 12:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                ie ieVar3 = (ie) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                hm.c3(new as8((Object) sessionsActivity2, (Object) ieVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 19));
                break;
            case 13:
                hm.c3(new as8(tLObject, (boolean[]) this.b, (yu0) this.c, (TLRPC.UserFull) this.d));
                break;
            case 14:
                sxa sxaVar = (sxa) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.d;
                ie ieVar4 = (ie) this.c;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ye7.t1(sxaVar.a).k4(messages_messages.users, false);
                    ye7.t1(sxaVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                s67Var = new s67(sxaVar.a, message, false, false);
                                s67Var.K5();
                            }
                        }
                    }
                }
                if (s67Var == null) {
                    hm.c3(new ud(ieVar4, (byte) 6));
                    break;
                } else {
                    hm.c3(new cu9(sxaVar, ieVar4, s67Var, b));
                    break;
                }
                break;
            case 15:
                sxa sxaVar2 = (sxa) this.b;
                l11 l11Var = (l11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            hm.c3(new cu9((Object) sxaVar2, (Object) l11Var, (Object) tL_error, (byte) 23));
                            break;
                        } else {
                            hm.c3(new as6((Object) sxaVar2, (Object) l11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                            break;
                        }
                    }
                } else {
                    ye7.t1(sxaVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new cu9((Object) sxaVar2, (Object) l11Var, (Object) tL_starGiftUnique, (byte) 22));
                    break;
                }
                break;
            case 16:
                hm.c3(new as8(this.b, (Object) tLObject, this.c, this.d, (byte) 26));
                break;
            case 17:
                hm.c3(new hr7((e0b) this.b, tL_error, (kfc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 29));
                break;
            case 18:
                hm.c3(new hr7((e0b) this.b, tL_error, (ax4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                break;
            case 19:
                hm.c3(new hr7((e0b) this.b, tL_error, (wf2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 25));
                break;
            case 20:
                b4b b4bVar = (b4b) this.b;
                String str2 = (String) this.c;
                p4b p4bVar = (p4b) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        c4b c4bVar = b4bVar.r;
                        ol1Var = q4b.f0(jSONObject, c4bVar.i, c4bVar == b4bVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(b4bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                hm.c3(new gwa((Object) b4bVar, (Object) ol1Var, (Object) str2, (Object) p4bVar, (byte) 1));
                break;
            case 21:
                hm.c3(new pza((p7b) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d, (byte) 2));
                break;
            case 22:
                hm.c3(new pza((rcb) this.b, (ie) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 4));
                break;
            case 23:
                hm.c3(new pza((vhb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 5));
                break;
            case 24:
                hm.c3(new gwa((Object) tLObject, this.b, this.c, this.d, (byte) 11));
                break;
            case 25:
                hm.c3(new gwa(this.b, (Object) tLObject, this.d, this.c, (byte) 13));
                break;
            case 26:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    hm.c3(new wbb((Object) twoStepVerificationActivity, (Object) tL_error, (byte) 28));
                    break;
                } else {
                    Utilities.e.c(new gwa((Object) twoStepVerificationActivity, (Object) bArr, (Object) tLObject, (Object) bArr2, (byte) 18));
                    break;
                }
            case 27:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.d, tLObject, tL_error);
                break;
            case 28:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (soc) this.d, tLObject, tL_error);
                break;
            default:
                VoIPService.lambda$startConferenceGroupCall$44((ArrayList) this.b, (ArrayList) this.c, (soc) this.d, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ dq8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
