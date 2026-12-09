// default package

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ov8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ov8(boolean[] zArr, hv0 hv0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 15;
        this.b = zArr;
        this.d = hv0Var;
        this.c = userFull;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pa7 pa7Var = null;
        r1 = null;
        r1 = null;
        am1 am1Var = null;
        pa7Var = null;
        char c = 1;
        char c2 = 1;
        byte b = 0;
        switch (this.a) {
            case 0:
                bm.f3(new ww7((pv8) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 9));
                break;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                de deVar = (de) this.c;
                TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                bm.f3(new g47(privacySettingsActivity, deVar, tLObject, setaccountttl, (byte) 27));
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                bz8 bz8Var = (bz8) this.d;
                RectF rectF = ProfileActivity.s7;
                bm.f3(new ww7(profileActivity, tLObject, tL_username, bz8Var, tL_error, (byte) 12));
                break;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.s7;
                bm.f3(new ww7(profileActivity2, tLObject, str, user, tL_error, (byte) 11));
                break;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.s7;
                bm.f3(new ww7(profileActivity3, tLObject, userFull, tL_birthday, tL_error, (byte) 13));
                break;
            case 5:
                bm.f3(new nx8(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 6:
                bm.f3(new ww7((i99) this.b, tLObject, (ArrayList) this.c, (TLRPC.TL_messages_sendQuickReplyMessages) this.d, tL_error));
                break;
            case 7:
                bm.f3(new nx8((Object) tLObject, this.b, this.c, this.d, (byte) 11));
                break;
            case 8:
                bm.f3(new ww7((aaa) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 21));
                break;
            case 9:
                bm.f3(new ww7((yca) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 23));
                break;
            case 10:
                bm.f3(new nx8((zu7) this.b, tLObject, this.c, (String) this.d, (byte) 17));
                break;
            case 11:
                qfa qfaVar = (qfa) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error != null) {
                    bm.f3(new yea(qfaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    break;
                } else {
                    qfaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 12:
                bm.f3(new vda((qfa) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 13:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                de deVar2 = (de) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                bm.f3(new nx8((Object) sessionsActivity, (Object) deVar2, (Object) tL_error, (Object) tL_authorization, (byte) 21));
                break;
            case 14:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                de deVar3 = (de) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                bm.f3(new nx8((Object) sessionsActivity2, (Object) deVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 20));
                break;
            case 15:
                bm.f3(new nx8((Object) tLObject, this.b, this.d, this.c, (byte) 24));
                break;
            case 16:
                Utilities.d.b(new ww7((qta) this.b, tLObject, tL_error, (HashSet) this.c, (zt9) this.d, (byte) 27));
                break;
            case 17:
                h3b h3bVar = (h3b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                de deVar4 = (de) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    xi7.s1(h3bVar.a).k4(messages_messages.users, false);
                    xi7.s1(h3bVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                pa7Var = new pa7(h3bVar.a, message, false, false);
                                pa7Var.M5();
                            }
                        }
                    }
                }
                if (pa7Var == null) {
                    bm.f3(new fd(deVar4, (byte) 7));
                    break;
                } else {
                    bm.f3(new n0b((Object) h3bVar, (Object) deVar4, (Object) pa7Var, (byte) 4));
                    break;
                }
                break;
            case 18:
                h3b h3bVar2 = (h3b) this.b;
                u11 u11Var = (u11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            bm.f3(new n0b((Object) h3bVar2, (Object) u11Var, (Object) tL_error, (byte) (c2 == true ? 1 : 0)));
                            break;
                        } else {
                            bm.f3(new vv6((Object) h3bVar2, (Object) u11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 26));
                            break;
                        }
                    }
                } else {
                    xi7.s1(h3bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new n0b(h3bVar2, u11Var, tL_starGiftUnique, b));
                    break;
                }
                break;
            case 19:
                bm.f3(new nx8((zu7) this.b, tLObject, this.c, (String) this.d, (byte) 27));
                break;
            case 20:
                bm.f3(new q4b((s5b) this.b, tL_error, (zkc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d));
                break;
            case 21:
                bm.f3(new ww7((s5b) this.b, tL_error, (kz4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 29));
                break;
            case 22:
                bm.f3(new ww7((s5b) this.b, tL_error, (pg2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 28));
                break;
            case 23:
                s9b s9bVar = (s9b) this.b;
                String str2 = (String) this.c;
                gab gabVar = (gab) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        t9b t9bVar = s9bVar.r;
                        am1Var = hab.f0(jSONObject, t9bVar.i, t9bVar == s9bVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(s9bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                bm.f3(new x0b((Object) s9bVar, (Object) am1Var, (Object) str2, (Object) gabVar, (byte) 2));
                break;
            case 24:
                bm.f3(new q4b((fdb) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                break;
            case 25:
                bm.f3(new q4b((fib) this.b, (de) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 7));
                break;
            case 26:
                bm.f3(new q4b((inb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 8));
                break;
            case 27:
                bm.f3(new x0b(tLObject, (lwb) this.b, (mwb) this.c, (TLRPC.TL_theme) this.d));
                break;
            case 28:
                bm.f3(new x0b(this.b, tLObject, this.c, this.d, (byte) 14));
                break;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    bm.f3(new rqb((Object) twoStepVerificationActivity, (Object) tL_error, (byte) 23));
                    break;
                } else {
                    Utilities.e.b(new x0b((Object) twoStepVerificationActivity, (Object) bArr, (Object) tLObject, (Object) bArr2, (byte) 19));
                    break;
                }
        }
    }

    public /* synthetic */ ov8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
