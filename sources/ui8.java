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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ui8(a38 a38Var, Object obj, String str, byte b) {
        this.a = b;
        this.b = a38Var;
        this.d = obj;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        vh7 vh7Var = null;
        r1 = null;
        r1 = null;
        on1 on1Var = null;
        vh7Var = null;
        char c = 1;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                String str = (String) this.c;
                psc pscVar = (psc) this.d;
                pVar.getClass();
                an.h3(new qs7(pVar, tL_error, tLObject, str, pscVar, (byte) 5));
                break;
            case 1:
                an.h3(new qb7((an8) this.b, tLObject, (TL_stories.StoryItem) this.c, (qhe) this.d, (byte) 19));
                break;
            case 2:
                an.h3(new qb7((yr8) this.b, tLObject, (mfe) this.c, (TLRPC.Photo) this.d, (byte) 23));
                break;
            case 3:
                an.h3(new qs7((m49) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 11));
                break;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                df dfVar = (df) this.c;
                fuc fucVar = (fuc) this.d;
                privacySettingsActivity.getClass();
                an.h3(new qb7(privacySettingsActivity, dfVar, tLObject, fucVar, (byte) 27));
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                cgc cgcVar = (cgc) this.c;
                z79 z79Var = (z79) this.d;
                RectF rectF = ProfileActivity.o7;
                an.h3(new qs7(profileActivity, tLObject, cgcVar, z79Var, tL_error, (byte) 14));
                break;
            case 6:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str2 = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.o7;
                an.h3(new qs7(profileActivity2, tLObject, str2, user, tL_error, (byte) 13));
                break;
            case 7:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.o7;
                an.h3(new qs7(profileActivity3, tLObject, userFull, tL_birthday, tL_error, (byte) 15));
                break;
            case 8:
                an.h3(new l69(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 9:
                an.h3(new qs7((pi9) this.b, tLObject, (ArrayList) this.c, (cbd) this.d, tL_error, (byte) 18));
                break;
            case 10:
                an.h3(new qs7((gka) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 21));
                break;
            case 11:
                an.h3(new qs7((fna) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (tcd) this.d, (byte) 23));
                break;
            case 12:
                an.h3(new l69((a38) this.b, tLObject, this.d, (String) this.c, (byte) 16));
                break;
            case 13:
                wpa wpaVar = (wpa) this.b;
                e eVar = (e) this.c;
                a5d a5dVar = (a5d) this.d;
                if (tL_error != null) {
                    an.h3(new dpa(wpaVar, tL_error, eVar, a5dVar, (byte) 1));
                    break;
                } else {
                    wpaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 14:
                an.h3(new boa((wpa) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 15:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                df dfVar2 = (df) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                an.h3(new l69((Object) sessionsActivity, (Object) dfVar2, (Object) tL_error, (Object) tL_authorization, (byte) 20));
                break;
            case 16:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                df dfVar3 = (df) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                an.h3(new l69((Object) sessionsActivity2, (Object) dfVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 19));
                break;
            case 17:
                an.h3(new l69((Object) tLObject, this.b, this.c, this.d, (byte) 23));
                break;
            case 18:
                Utilities.d.b(new qs7((e4b) this.b, tLObject, tL_error, (HashSet) this.c, (kta) this.d, (byte) 27));
                break;
            case 19:
                geb gebVar = (geb) this.b;
                f31 f31Var = (f31) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            an.h3(new kta((Object) gebVar, (Object) f31Var, (Object) tL_error, (byte) 14));
                            break;
                        } else {
                            an.h3(new nya(gebVar, f31Var, Long.parseLong(tL_error.text.substring(26)), (byte) 1));
                            break;
                        }
                    }
                } else {
                    kq7.w1(gebVar.a).f4((TLRPC.Updates) tLObject, false);
                    an.h3(new kta((Object) gebVar, (Object) f31Var, (Object) tL_starGiftUnique, (byte) 13));
                    break;
                }
                break;
            case 20:
                geb gebVar2 = (geb) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                df dfVar4 = (df) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    kq7.w1(gebVar2.a).q4(messages_messages.users, false);
                    kq7.w1(gebVar2.a).j4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                vh7Var = new vh7(gebVar2.a, message, false, false);
                                vh7Var.Z5();
                            }
                        }
                    }
                }
                if (vh7Var == null) {
                    an.h3(new ge(dfVar4, (byte) 7));
                    break;
                } else {
                    an.h3(new kta((Object) gebVar2, (Object) dfVar4, (Object) vh7Var, (byte) 18));
                    break;
                }
                break;
            case 21:
                an.h3(new l69((a38) this.b, tLObject, this.d, (String) this.c, (byte) 28));
                break;
            case 22:
                an.h3(new pfb((sgb) this.b, tL_error, (jhe) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d));
                break;
            case 23:
                an.h3(new qs7((sgb) this.b, tL_error, (b55) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 29));
                break;
            case 24:
                an.h3(new qs7((sgb) this.b, tL_error, (vi2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 28));
                break;
            case 25:
                qkb qkbVar = (qkb) this.b;
                String str3 = (String) this.c;
                jz jzVar = (jz) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        rkb rkbVar = qkbVar.r;
                        on1Var = elb.n0(jSONObject, rkbVar.i, rkbVar == qkbVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(qkbVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                an.h3(new nbb((Object) qkbVar, (Object) on1Var, (Object) str3, (Object) jzVar, (byte) 4));
                break;
            case 26:
                an.h3(new pfb((bob) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                break;
            case 27:
                an.h3(new pfb((ktb) this.b, (df) this.c, tLObject, (fgd) this.d, tL_error, (byte) 7));
                break;
            case 28:
                an.h3(new pfb((xyb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 8));
                break;
            default:
                an.h3(new nbb(tLObject, (mrd) this.b, (nrd) this.c, (TLRPC.TL_theme) this.d));
                break;
        }
    }

    public /* synthetic */ ui8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
