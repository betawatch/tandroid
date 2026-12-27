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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l39 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ l39(boolean[] zArr, pw0 pw0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = pw0Var;
        this.c = userFull;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hh7 hh7Var = null;
        r1 = null;
        r1 = null;
        nn1 nn1Var = null;
        hh7Var = null;
        char c = 1;
        switch (this.a) {
            case 0:
                an.h3(new cs7((m39) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 11));
                break;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                df dfVar = (df) this.c;
                xsc xscVar = (xsc) this.d;
                privacySettingsActivity.getClass();
                an.h3(new cb7(privacySettingsActivity, dfVar, tLObject, xscVar, (byte) 27));
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                uec uecVar = (uec) this.c;
                a79 a79Var = (a79) this.d;
                RectF rectF = ProfileActivity.o7;
                an.h3(new cs7(profileActivity, tLObject, uecVar, a79Var, tL_error, (byte) 14));
                break;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.o7;
                an.h3(new cs7(profileActivity2, tLObject, str, user, tL_error, (byte) 13));
                break;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.o7;
                an.h3(new cs7(profileActivity3, tLObject, userFull, tL_birthday, tL_error, (byte) 15));
                break;
            case 5:
                an.h3(new m59(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 6:
                an.h3(new cs7((qh9) this.b, tLObject, (ArrayList) this.c, (s9d) this.d, tL_error, (byte) 18));
                break;
            case 7:
                an.h3(new cs7((fja) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 21));
                break;
            case 8:
                an.h3(new cs7((fma) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (jbd) this.d, (byte) 23));
                break;
            case 9:
                an.h3(new m59((m28) this.b, tLObject, this.c, (String) this.d, (byte) 16));
                break;
            case 10:
                xoa xoaVar = (xoa) this.b;
                e eVar = (e) this.c;
                s3d s3dVar = (s3d) this.d;
                if (tL_error != null) {
                    an.h3(new eoa(xoaVar, tL_error, eVar, s3dVar, (byte) 1));
                    break;
                } else {
                    xoaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 11:
                an.h3(new cna((xoa) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                df dfVar2 = (df) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                an.h3(new m59((Object) sessionsActivity, (Object) dfVar2, (Object) tL_error, (Object) tL_authorization, (byte) 20));
                break;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                df dfVar3 = (df) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                an.h3(new m59((Object) sessionsActivity2, (Object) dfVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 19));
                break;
            case 14:
                an.h3(new m59((Object) tLObject, this.b, this.d, this.c, (byte) 23));
                break;
            case 15:
                Utilities.d.b(new cs7((f3b) this.b, tLObject, tL_error, (HashSet) this.c, (hxa) this.d, (byte) 27));
                break;
            case 16:
                hdb hdbVar = (hdb) this.b;
                e31 e31Var = (e31) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            an.h3(new hxa((Object) hdbVar, (Object) e31Var, (Object) tL_error, (byte) 13));
                            break;
                        } else {
                            an.h3(new oxa(hdbVar, e31Var, Long.parseLong(tL_error.text.substring(26)), (byte) 1));
                            break;
                        }
                    }
                } else {
                    wp7.w1(hdbVar.a).f4((TLRPC.Updates) tLObject, false);
                    an.h3(new hxa((Object) hdbVar, (Object) e31Var, (Object) tL_starGiftUnique, (byte) 12));
                    break;
                }
                break;
            case 17:
                hdb hdbVar2 = (hdb) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                df dfVar4 = (df) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    wp7.w1(hdbVar2.a).q4(messages_messages.users, false);
                    wp7.w1(hdbVar2.a).j4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                hh7Var = new hh7(hdbVar2.a, message, false, false);
                                hh7Var.Z5();
                            }
                        }
                    }
                }
                if (hh7Var == null) {
                    an.h3(new ge(dfVar4, (byte) 7));
                    break;
                } else {
                    an.h3(new hxa((Object) hdbVar2, (Object) dfVar4, (Object) hh7Var, (byte) 17));
                    break;
                }
                break;
            case 18:
                an.h3(new m59((m28) this.b, tLObject, this.c, (String) this.d, (byte) 28));
                break;
            case 19:
                an.h3(new qeb((tfb) this.b, tL_error, (xfe) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d));
                break;
            case 20:
                an.h3(new cs7((tfb) this.b, tL_error, (a55) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 29));
                break;
            case 21:
                an.h3(new cs7((tfb) this.b, tL_error, (ui2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 28));
                break;
            case 22:
                rjb rjbVar = (rjb) this.b;
                String str2 = (String) this.c;
                jz jzVar = (jz) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        sjb sjbVar = rjbVar.r;
                        nn1Var = fkb.n0(jSONObject, sjbVar.i, sjbVar == rjbVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(rjbVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                an.h3(new nab((Object) rjbVar, (Object) nn1Var, (Object) str2, (Object) jzVar, (byte) 4));
                break;
            case 23:
                an.h3(new qeb((cnb) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                break;
            case 24:
                an.h3(new qeb((lsb) this.b, (df) this.c, tLObject, (ved) this.d, tL_error, (byte) 7));
                break;
            case 25:
                an.h3(new qeb((qxb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 8));
                break;
            case 26:
                an.h3(new nab(tLObject, (dqd) this.b, (eqd) this.c, (TLRPC.TL_theme) this.d));
                break;
            case 27:
                an.h3(new nab(this.b, (Object) tLObject, this.c, this.d, (byte) 16));
                break;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    an.h3(new vvd((Object) twoStepVerificationActivity, (Object) tL_error, (byte) 15));
                    break;
                } else {
                    Utilities.e.b(new nab((Object) twoStepVerificationActivity, (Object) bArr, tLObject, (Object) bArr2, (byte) 20));
                    break;
                }
            default:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (ped) this.d, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ l39(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
