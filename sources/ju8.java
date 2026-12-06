// default package

import android.graphics.RectF;
import android.view.KeyEvent;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ju8(boolean[] zArr, cv0 cv0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = cv0Var;
        this.c = userFull;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        k97 k97Var = null;
        r1 = null;
        r1 = null;
        vl1 vl1Var = null;
        k97Var = null;
        char c = 1;
        char c2 = 1;
        byte b = 0;
        switch (this.a) {
            case 0:
                ul.e3(new rv7((ku8) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 9));
                break;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                wd wdVar = (wd) this.c;
                TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                ul.e3(new c37(privacySettingsActivity, wdVar, tLObject, setaccountttl, (byte) 27));
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                vx8 vx8Var = (vx8) this.d;
                RectF rectF = ProfileActivity.s7;
                ul.e3(new rv7(profileActivity, tLObject, tL_username, vx8Var, tL_error, (byte) 12));
                break;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.s7;
                ul.e3(new rv7(profileActivity2, tLObject, str, user, tL_error, (byte) 11));
                break;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.s7;
                ul.e3(new rv7(profileActivity3, tLObject, userFull, tL_birthday, tL_error, (byte) 13));
                break;
            case 5:
                ul.e3(new iw8(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 6:
                ul.e3(new rv7((d89) this.b, tLObject, (ArrayList) this.c, (TLRPC.TL_messages_sendQuickReplyMessages) this.d, tL_error));
                break;
            case 7:
                ul.e3(new rv7((f9a) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                break;
            case 8:
                ul.e3(new rv7((eca) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 21));
                break;
            case 9:
                ul.e3(new iw8((ut7) this.b, tLObject, this.c, (String) this.d, (byte) 17));
                break;
            case 10:
                vea veaVar = (vea) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error != null) {
                    ul.e3(new dea(veaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    break;
                } else {
                    veaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 11:
                ul.e3(new bda((vea) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                wd wdVar2 = (wd) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                ul.e3(new iw8((Object) sessionsActivity, (Object) wdVar2, (Object) tL_error, (Object) tL_authorization, (byte) 21));
                break;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                wd wdVar3 = (wd) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                ul.e3(new iw8((Object) sessionsActivity2, (Object) wdVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 20));
                break;
            case 14:
                ul.e3(new iw8((Object) tLObject, this.b, this.d, this.c, (byte) 24));
                break;
            case 15:
                Utilities.d.b(new rv7((tsa) this.b, tLObject, tL_error, (HashSet) this.c, (et9) this.d, (byte) 25));
                break;
            case 16:
                m2b m2bVar = (m2b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                wd wdVar4 = (wd) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    qh7.s1(m2bVar.a).k4(messages_messages.users, false);
                    qh7.s1(m2bVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                k97Var = new k97(m2bVar.a, message, false, false);
                                k97Var.M5();
                            }
                        }
                    }
                }
                if (k97Var == null) {
                    ul.e3(new ed(wdVar4, (byte) 9));
                    break;
                } else {
                    ul.e3(new vza((Object) m2bVar, (Object) wdVar4, (Object) k97Var, (byte) 4));
                    break;
                }
            case 17:
                m2b m2bVar2 = (m2b) this.b;
                p11 p11Var = (p11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            ul.e3(new vza((Object) m2bVar2, (Object) p11Var, (Object) tL_error, (byte) (c2 == true ? 1 : 0)));
                            break;
                        } else {
                            ul.e3(new qu6((Object) m2bVar2, (Object) p11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                            break;
                        }
                    }
                } else {
                    qh7.s1(m2bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new vza(m2bVar2, p11Var, tL_starGiftUnique, b));
                    break;
                }
                break;
            case 18:
                ul.e3(new iw8((ut7) this.b, tLObject, this.c, (String) this.d, (byte) 27));
                break;
            case 19:
                ul.e3(new h4b(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 0));
                break;
            case 20:
                ul.e3(new rv7((x4b) this.b, tL_error, (gz4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 27));
                break;
            case 21:
                ul.e3(new rv7((x4b) this.b, tL_error, (lg2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                break;
            case 22:
                w8b w8bVar = (w8b) this.b;
                String str2 = (String) this.c;
                k9b k9bVar = (k9b) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        x8b x8bVar = w8bVar.r;
                        vl1Var = l9b.f0(jSONObject, x8bVar.i, x8bVar == w8bVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(w8bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                ul.e3(new zza((Object) w8bVar, (Object) vl1Var, (Object) str2, (Object) k9bVar, (byte) 2));
                break;
            case 23:
                ul.e3(new h4b(this.b, this.c, (TLObject) tL_error, tLObject, (KeyEvent.Callback) this.d, (byte) 3));
                break;
            case 24:
                ul.e3(new h4b((jhb) this.b, (wd) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error));
                break;
            case 25:
                ul.e3(new h4b((mmb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error));
                break;
            case 26:
                ul.e3(new zza(tLObject, (qvb) this.b, (rvb) this.c, (TLRPC.TL_theme) this.d));
                break;
            case 27:
                ul.e3(new zza(this.b, tLObject, this.c, this.d, (byte) 14));
                break;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    ul.e3(new x0c((Object) twoStepVerificationActivity, (Object) tL_error, (byte) 13));
                    break;
                } else {
                    Utilities.e.b(new zza((Object) twoStepVerificationActivity, (Object) bArr, (Object) tLObject, (Object) bArr2, (byte) 19));
                    break;
                }
            default:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.d, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ ju8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
