// default package

import android.graphics.RectF;
import android.view.KeyEvent;
import android.widget.Toast;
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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iw8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ iw8(boolean[] zArr, hv0 hv0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 15;
        this.b = zArr;
        this.d = hv0Var;
        this.c = userFull;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bb7 bb7Var = null;
        r1 = null;
        r1 = null;
        am1 am1Var = null;
        bb7Var = null;
        char c = 1;
        switch (this.a) {
            case 0:
                bm.f3(new c98(this.b, tLObject, this.c, this.d, tL_error, (byte) 8));
                break;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                de deVar = (de) this.c;
                TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                bm.f3(new y37(privacySettingsActivity, deVar, tLObject, setaccountttl, (byte) 28));
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                yz8 yz8Var = (yz8) this.d;
                RectF rectF = ProfileActivity.s7;
                bm.f3(new c98((Object) profileActivity, tLObject, (Object) tL_username, (Object) yz8Var, tL_error, (byte) 11));
                break;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.s7;
                bm.f3(new c98((Object) profileActivity2, tLObject, (Object) str, (Object) user, tL_error, (byte) 10));
                break;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.s7;
                bm.f3(new c98((Object) profileActivity3, tLObject, (Object) userFull, (Object) tL_birthday, tL_error, (byte) 12));
                break;
            case 5:
                bm.f3(new gy8(this.b, (Object) tLObject, this.c, this.d, (byte) 4));
                break;
            case 6:
                bm.f3(new c98(this.b, tLObject, this.c, this.d, tL_error, (byte) 15));
                break;
            case 7:
                bm.f3(new gy8(tLObject, this.b, this.c, this.d, (byte) 12));
                break;
            case 8:
                bm.f3(new c98(this.b, (Object) tL_error, (Object) tLObject, this.c, this.d, (byte) 19));
                break;
            case 9:
                bm.f3(new c98((zda) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d));
                break;
            case 10:
                bm.f3(new gy8(this.b, (Object) tLObject, this.c, this.d, (byte) 18));
                break;
            case 11:
                rga rgaVar = (rga) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error != null) {
                    bm.f3(new zfa(rgaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    break;
                } else {
                    rgaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 12:
                bm.f3(new wea((rga) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 13:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                de deVar2 = (de) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                bm.f3(new gy8((Object) sessionsActivity, (Object) deVar2, tL_error, (Object) tL_authorization, (byte) 22));
                break;
            case 14:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                de deVar3 = (de) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                bm.f3(new gy8((Object) sessionsActivity2, (Object) deVar3, tL_error, (Object) tL_webAuthorization, (byte) 21));
                break;
            case 15:
                bm.f3(new gy8(tLObject, this.b, this.d, this.c, (byte) 25));
                break;
            case 16:
                Utilities.d.b(new c98((byte) 25, this.b, (Object) tLObject, this.c, this.d, tL_error));
                break;
            case 17:
                t4b t4bVar = (t4b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                de deVar4 = (de) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    mj7.s1(t4bVar.a).k4(messages_messages.users, false);
                    mj7.s1(t4bVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                bb7Var = new bb7(t4bVar.a, message, false, false);
                                bb7Var.P5();
                            }
                        }
                    }
                }
                byte b = 7;
                if (bb7Var == null) {
                    bm.f3(new fd(deVar4, b));
                    break;
                } else {
                    bm.f3(new kza(t4bVar, deVar4, bb7Var, b));
                    break;
                }
                break;
            case 18:
                t4b t4bVar2 = (t4b) this.b;
                u11 u11Var = (u11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            bm.f3(new kza((Object) t4bVar2, (Object) u11Var, (Object) tL_error, (byte) 3));
                            break;
                        } else {
                            bm.f3(new iw6((Object) t4bVar2, (Object) u11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 26));
                            break;
                        }
                    }
                } else {
                    mj7.s1(t4bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new kza((Object) t4bVar2, (Object) u11Var, (Object) tL_starGiftUnique, (byte) 2));
                    break;
                }
                break;
            case 19:
                bm.f3(new gy8(this.b, (Object) tLObject, this.c, this.d, (byte) 27));
                break;
            case 20:
                bm.f3(new o6b(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 0));
                break;
            case 21:
                bm.f3(new c98(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 27));
                break;
            case 22:
                bm.f3(new c98(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 26));
                break;
            case 23:
                ebb ebbVar = (ebb) this.b;
                String str2 = (String) this.c;
                sbb sbbVar = (sbb) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        fbb fbbVar = ebbVar.r;
                        am1Var = tbb.g0(jSONObject, fbbVar.i, fbbVar == ebbVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(ebbVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                bm.f3(new b2b((Object) ebbVar, (Object) am1Var, (Object) str2, (Object) sbbVar, (byte) 3));
                break;
            case 24:
                bm.f3(new o6b(this.b, this.c, (TLObject) tL_error, tLObject, (KeyEvent.Callback) this.d, (byte) 3));
                break;
            case 25:
                bm.f3(new o6b((vjb) this.b, (de) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error));
                break;
            case 26:
                bm.f3(new o6b((zob) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error));
                break;
            case 27:
                bm.f3(new b2b((Object) tLObject, this.b, this.c, this.d, (byte) 13));
                break;
            case 28:
                bm.f3(new b2b(this.b, (Object) tLObject, this.c, this.d, (byte) 15));
                break;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    bm.f3(new apb((Object) twoStepVerificationActivity, (Object) tL_error, (byte) 24));
                    break;
                } else {
                    Utilities.e.b(new b2b((Object) twoStepVerificationActivity, (Object) bArr, (Object) tLObject, (Object) bArr2, (byte) 19));
                    break;
                }
        }
    }

    public /* synthetic */ iw8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
