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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ du8(boolean[] zArr, xu0 xu0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = xu0Var;
        this.c = userFull;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        e97 e97Var = null;
        r1 = null;
        r1 = null;
        pl1 pl1Var = null;
        e97Var = null;
        char c = 1;
        char c2 = 1;
        byte b = 0;
        switch (this.a) {
            case 0:
                pl.e3(new kv7((eu8) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 9));
                break;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                qd qdVar = (qd) this.c;
                TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                pl.e3(new w27(privacySettingsActivity, qdVar, tLObject, setaccountttl, (byte) 27));
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                kx8 kx8Var = (kx8) this.d;
                RectF rectF = ProfileActivity.a7;
                pl.e3(new kv7(profileActivity, tLObject, tL_username, kx8Var, tL_error, (byte) 11));
                break;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.a7;
                pl.e3(new kv7(profileActivity2, tLObject, str, user, tL_error, (byte) 12));
                break;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.a7;
                pl.e3(new kv7(profileActivity3, tLObject, userFull, tL_birthday, tL_error, (byte) 13));
                break;
            case 5:
                pl.e3(new bw8(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 6:
                pl.e3(new kv7((u79) this.b, tLObject, (ArrayList) this.c, (TLRPC.TL_messages_sendQuickReplyMessages) this.d, tL_error));
                break;
            case 7:
                pl.e3(new kv7((u8a) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                break;
            case 8:
                pl.e3(new kv7((tba) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 21));
                break;
            case 9:
                pl.e3(new bw8(this.b, (Object) tLObject, this.c, this.d, (byte) 17));
                break;
            case 10:
                kea keaVar = (kea) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error != null) {
                    pl.e3(new sda(keaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    break;
                } else {
                    keaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 11:
                pl.e3(new qca((kea) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                qd qdVar2 = (qd) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                pl.e3(new bw8((Object) sessionsActivity, (Object) qdVar2, tL_error, (Object) tL_authorization, (byte) 21));
                break;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                qd qdVar3 = (qd) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                pl.e3(new bw8((Object) sessionsActivity2, (Object) qdVar3, tL_error, (Object) tL_webAuthorization, (byte) 20));
                break;
            case 14:
                pl.e3(new bw8(tLObject, (boolean[]) this.b, (xu0) this.d, (TLRPC.UserFull) this.c));
                break;
            case 15:
                Utilities.d.b(new kv7((gsa) this.b, tLObject, tL_error, (HashSet) this.c, (ts9) this.d, (byte) 25));
                break;
            case 16:
                d2b d2bVar = (d2b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                qd qdVar4 = (qd) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    kh7.s1(d2bVar.a).k4(messages_messages.users, false);
                    kh7.s1(d2bVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                e97Var = new e97(d2bVar.a, message, false, false);
                                e97Var.M5();
                            }
                        }
                    }
                }
                if (e97Var == null) {
                    pl.e3(new cd(qdVar4, (byte) 6));
                    break;
                } else {
                    pl.e3(new mza((Object) d2bVar, (Object) qdVar4, (Object) e97Var, (byte) 4));
                    break;
                }
            case 17:
                d2b d2bVar2 = (d2b) this.b;
                k11 k11Var = (k11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            pl.e3(new mza((Object) d2bVar2, (Object) k11Var, (Object) tL_error, (byte) (c2 == true ? 1 : 0)));
                            break;
                        } else {
                            pl.e3(new ku6((Object) d2bVar2, (Object) k11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                            break;
                        }
                    }
                } else {
                    kh7.s1(d2bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new mza(d2bVar2, k11Var, tL_starGiftUnique, b));
                    break;
                }
                break;
            case 18:
                pl.e3(new bw8(this.b, (Object) tLObject, this.c, this.d, (byte) 27));
                break;
            case 19:
                pl.e3(new y3b(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 0));
                break;
            case 20:
                pl.e3(new kv7((o4b) this.b, tL_error, (az4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 27));
                break;
            case 21:
                pl.e3(new kv7((o4b) this.b, tL_error, (gg2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                break;
            case 22:
                n8b n8bVar = (n8b) this.b;
                String str2 = (String) this.c;
                b9b b9bVar = (b9b) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        o8b o8bVar = n8bVar.r;
                        pl1Var = c9b.f0(jSONObject, o8bVar.i, o8bVar == n8bVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(n8bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                pl.e3(new qza((Object) n8bVar, (Object) pl1Var, (Object) str2, (Object) b9bVar, (byte) 2));
                break;
            case 23:
                pl.e3(new y3b(this.b, this.c, (TLObject) tL_error, tLObject, (KeyEvent.Callback) this.d, (byte) 3));
                break;
            case 24:
                pl.e3(new y3b((ahb) this.b, (qd) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error));
                break;
            case 25:
                pl.e3(new y3b((emb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error));
                break;
            case 26:
                pl.e3(new qza(tLObject, (jvb) this.b, (kvb) this.c, (TLRPC.TL_theme) this.d));
                break;
            case 27:
                pl.e3(new qza(this.b, tLObject, this.c, this.d, (byte) 14));
                break;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    pl.e3(new q0c((Object) twoStepVerificationActivity, (Object) tL_error, (byte) 13));
                    break;
                } else {
                    Utilities.e.b(new qza((Object) twoStepVerificationActivity, (Object) bArr, (Object) tLObject, (Object) bArr2, (byte) 19));
                    break;
                }
            default:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.d, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ du8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
