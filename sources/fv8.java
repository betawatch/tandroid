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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fv8(boolean[] zArr, hv0 hv0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 15;
        this.b = zArr;
        this.d = hv0Var;
        this.c = userFull;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ca7 ca7Var = null;
        r1 = null;
        r1 = null;
        xl1 xl1Var = null;
        ca7Var = null;
        char c = 1;
        char c2 = 1;
        byte b = 0;
        switch (this.a) {
            case 0:
                am.f3(new w78(this.b, tLObject, this.c, this.d, tL_error, (byte) 8));
                break;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                ce ceVar = (ce) this.c;
                TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                am.f3(new u37(privacySettingsActivity, ceVar, tLObject, setaccountttl, (byte) 27));
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                sy8 sy8Var = (sy8) this.d;
                RectF rectF = ProfileActivity.s7;
                am.f3(new w78((Object) profileActivity, tLObject, (Object) tL_username, (Object) sy8Var, tL_error, (byte) 11));
                break;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.s7;
                am.f3(new w78((Object) profileActivity2, tLObject, (Object) str, (Object) user, tL_error, (byte) 10));
                break;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.s7;
                am.f3(new w78((Object) profileActivity3, tLObject, (Object) userFull, (Object) tL_birthday, tL_error, (byte) 12));
                break;
            case 5:
                am.f3(new ex8(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 6:
                am.f3(new w78(this.b, tLObject, this.c, this.d, tL_error, (byte) 15));
                break;
            case 7:
                am.f3(new ex8((Object) tLObject, this.b, this.c, this.d, (byte) 11));
                break;
            case 8:
                am.f3(new w78(this.b, (Object) tL_error, (Object) tLObject, this.c, this.d, (byte) 19));
                break;
            case 9:
                am.f3(new w78((rca) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d));
                break;
            case 10:
                am.f3(new ex8((nu7) this.b, tLObject, this.c, (String) this.d, (byte) 17));
                break;
            case 11:
                ifa ifaVar = (ifa) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error != null) {
                    am.f3(new qea(ifaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    break;
                } else {
                    ifaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 12:
                am.f3(new oda((ifa) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 13:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                ce ceVar2 = (ce) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                am.f3(new ex8((Object) sessionsActivity, (Object) ceVar2, (Object) tL_error, (Object) tL_authorization, (byte) 21));
                break;
            case 14:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                ce ceVar3 = (ce) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                am.f3(new ex8((Object) sessionsActivity2, (Object) ceVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 20));
                break;
            case 15:
                am.f3(new ex8((Object) tLObject, this.b, this.d, this.c, (byte) 24));
                break;
            case 16:
                Utilities.d.b(new w78((byte) 25, this.b, (Object) tLObject, this.c, this.d, tL_error));
                break;
            case 17:
                d3b d3bVar = (d3b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                ce ceVar4 = (ce) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    li7.s1(d3bVar.a).k4(messages_messages.users, false);
                    li7.s1(d3bVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                ca7Var = new ca7(d3bVar.a, message, false, false);
                                ca7Var.N5();
                            }
                        }
                    }
                }
                if (ca7Var == null) {
                    am.f3(new ed(ceVar4, (byte) 7));
                    break;
                } else {
                    am.f3(new j0b((Object) d3bVar, (Object) ceVar4, (Object) ca7Var, (byte) 5));
                    break;
                }
                break;
            case 18:
                d3b d3bVar2 = (d3b) this.b;
                u11 u11Var = (u11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            am.f3(new j0b((Object) d3bVar2, (Object) u11Var, (Object) tL_error, (byte) (c2 == true ? 1 : 0)));
                            break;
                        } else {
                            am.f3(new jv6((Object) d3bVar2, (Object) u11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                            break;
                        }
                    }
                } else {
                    li7.s1(d3bVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    am.f3(new j0b(d3bVar2, u11Var, tL_starGiftUnique, b));
                    break;
                }
                break;
            case 19:
                am.f3(new ex8((nu7) this.b, tLObject, this.c, (String) this.d, (byte) 27));
                break;
            case 20:
                am.f3(new y4b(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 0));
                break;
            case 21:
                am.f3(new w78(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 27));
                break;
            case 22:
                am.f3(new w78(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 26));
                break;
            case 23:
                n9b n9bVar = (n9b) this.b;
                String str2 = (String) this.c;
                bab babVar = (bab) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        o9b o9bVar = n9bVar.r;
                        xl1Var = cab.g0(jSONObject, o9bVar.i, o9bVar == n9bVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(n9bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                am.f3(new p0b((Object) n9bVar, (Object) xl1Var, (Object) str2, (Object) babVar, (byte) 2));
                break;
            case 24:
                am.f3(new y4b(this.b, this.c, (TLObject) tL_error, tLObject, (KeyEvent.Callback) this.d, (byte) 3));
                break;
            case 25:
                am.f3(new y4b((zhb) this.b, (ce) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error));
                break;
            case 26:
                am.f3(new y4b((enb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error));
                break;
            case 27:
                am.f3(new p0b(tLObject, (hwb) this.b, (iwb) this.c, (TLRPC.TL_theme) this.d));
                break;
            case 28:
                am.f3(new p0b(this.b, tLObject, this.c, this.d, (byte) 14));
                break;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    am.f3(new nqb((Object) twoStepVerificationActivity, (Object) tL_error, (byte) 23));
                    break;
                } else {
                    Utilities.e.b(new p0b((Object) twoStepVerificationActivity, (Object) bArr, (Object) tLObject, (Object) bArr2, (byte) 18));
                    break;
                }
        }
    }

    public /* synthetic */ fv8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
