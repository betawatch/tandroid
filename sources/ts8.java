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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ts8(boolean[] zArr, xu0 xu0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = xu0Var;
        this.c = userFull;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        u87 u87Var = null;
        r1 = null;
        r1 = null;
        ql1 ql1Var = null;
        u87Var = null;
        byte b = 2;
        char c = 1;
        switch (this.a) {
            case 0:
                pl.e3(new zt7((us8) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 9));
                break;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                qd qdVar = (qd) this.c;
                TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                pl.e3(new m27(privacySettingsActivity, qdVar, tLObject, setaccountttl, (byte) 27));
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                dw8 dw8Var = (dw8) this.d;
                RectF rectF = ProfileActivity.a7;
                pl.e3(new zt7(profileActivity, tLObject, tL_username, dw8Var, tL_error, (byte) 11));
                break;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.a7;
                pl.e3(new zt7(profileActivity2, tLObject, str, user, tL_error, (byte) 12));
                break;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.a7;
                pl.e3(new zt7(profileActivity3, tLObject, userFull, tL_birthday, tL_error, (byte) 13));
                break;
            case 5:
                pl.e3(new uu8(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 6:
                pl.e3(new zt7((l69) this.b, tLObject, (ArrayList) this.c, (TLRPC.TL_messages_sendQuickReplyMessages) this.d, tL_error));
                break;
            case 7:
                pl.e3(new zt7((n7a) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                break;
            case 8:
                pl.e3(new zt7((laa) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 21));
                break;
            case 9:
                pl.e3(new uu8(this.b, (Object) tLObject, this.c, this.d, (byte) 17));
                break;
            case 10:
                dda ddaVar = (dda) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error != null) {
                    pl.e3(new lca(ddaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    break;
                } else {
                    ddaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 11:
                pl.e3(new iba((dda) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                qd qdVar2 = (qd) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                pl.e3(new uu8((Object) sessionsActivity, (Object) qdVar2, tL_error, (Object) tL_authorization, (byte) 21));
                break;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                qd qdVar3 = (qd) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                pl.e3(new uu8((Object) sessionsActivity2, (Object) qdVar3, tL_error, (Object) tL_webAuthorization, (byte) 20));
                break;
            case 14:
                pl.e3(new uu8(tLObject, (boolean[]) this.b, (xu0) this.d, (TLRPC.UserFull) this.c));
                break;
            case 15:
                q0b q0bVar = (q0b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                qd qdVar4 = (qd) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ah7.s1(q0bVar.a).k4(messages_messages.users, false);
                    ah7.s1(q0bVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                u87Var = new u87(q0bVar.a, message, false, false);
                                u87Var.M5();
                            }
                        }
                    }
                }
                if (u87Var == null) {
                    pl.e3(new cd(qdVar4, (byte) 6));
                    break;
                } else {
                    pl.e3(new jya(q0bVar, qdVar4, u87Var, b));
                    break;
                }
                break;
            case 16:
                q0b q0bVar2 = (q0b) this.b;
                k11 k11Var = (k11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            pl.e3(new is9((Object) q0bVar2, (Object) k11Var, (Object) tL_error, (byte) 29));
                            break;
                        } else {
                            pl.e3(new au6((Object) q0bVar2, (Object) k11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                            break;
                        }
                    }
                } else {
                    ah7.s1(q0bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new is9((Object) q0bVar2, (Object) k11Var, (Object) tL_starGiftUnique, (byte) 28));
                    break;
                }
                break;
            case 17:
                pl.e3(new uu8(this.b, (Object) tLObject, this.c, this.d, (byte) 27));
                break;
            case 18:
                pl.e3(new zt7((c3b) this.b, tL_error, (jic) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 29));
                break;
            case 19:
                pl.e3(new zt7((c3b) this.b, tL_error, (sy4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                break;
            case 20:
                pl.e3(new zt7((c3b) this.b, tL_error, (hg2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 25));
                break;
            case 21:
                a7b a7bVar = (a7b) this.b;
                String str2 = (String) this.c;
                o7b o7bVar = (o7b) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        b7b b7bVar = a7bVar.r;
                        ql1Var = p7b.f0(jSONObject, b7bVar.i, b7bVar == a7bVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(a7bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                pl.e3(new aya((Object) a7bVar, (Object) ql1Var, (Object) str2, (Object) o7bVar, (byte) 2));
                break;
            case 22:
                pl.e3(new m2b((nab) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d, (byte) 2));
                break;
            case 23:
                pl.e3(new m2b((nfb) this.b, (qd) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 4));
                break;
            case 24:
                pl.e3(new m2b((rkb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 5));
                break;
            case 25:
                pl.e3(new aya(tLObject, (utb) this.b, (vtb) this.c, (TLRPC.TL_theme) this.d));
                break;
            case 26:
                pl.e3(new aya(this.b, tLObject, this.c, this.d, (byte) 14));
                break;
            case 27:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    pl.e3(new cac(twoStepVerificationActivity, tL_error, b));
                    break;
                } else {
                    Utilities.e.b(new aya((Object) twoStepVerificationActivity, (Object) bArr, (Object) tLObject, (Object) bArr2, (byte) 19));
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
