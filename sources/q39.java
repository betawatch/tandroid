// default package

import android.graphics.RectF;
import android.widget.TextView;
import android.widget.Toast;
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
import org.telegram.tlgen.TLMethod_account_setAccountTTL;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class q39 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q39(boolean[] zArr, tw0 tw0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 15;
        this.b = zArr;
        this.d = tw0Var;
        this.c = userFull;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        qh7 qh7Var = null;
        r1 = null;
        r1 = null;
        sn1 sn1Var = null;
        qh7Var = null;
        char c = 1;
        switch (this.a) {
            case 0:
                cn.g3(new fz7(this.b, tLObject, this.c, this.d, tL_error, (byte) 10));
                break;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                ef efVar = (ef) this.c;
                TLMethod_account_setAccountTTL tLMethod_account_setAccountTTL = (TLMethod_account_setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                cn.g3(new jb7(privacySettingsActivity, efVar, tLObject, tLMethod_account_setAccountTTL, (byte) 27));
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                f79 f79Var = (f79) this.d;
                RectF rectF = ProfileActivity.o7;
                cn.g3(new fz7((Object) profileActivity, tLObject, (Object) tL_username, (Object) f79Var, tL_error, (byte) 13));
                break;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.o7;
                cn.g3(new fz7((Object) profileActivity2, tLObject, (Object) str, (Object) user, tL_error, (byte) 12));
                break;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.o7;
                cn.g3(new fz7((Object) profileActivity3, tLObject, (Object) userFull, (Object) tL_birthday, tL_error, (byte) 14));
                break;
            case 5:
                cn.g3(new r59(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 6:
                cn.g3(new fz7(this.b, tLObject, this.c, this.d, tL_error, (byte) 17));
                break;
            case 7:
                cn.g3(new r59((Object) tLObject, this.b, this.c, this.d, (byte) 11));
                break;
            case 8:
                cn.g3(new fz7(this.b, tL_error, (Object) tLObject, this.c, (TLObject) this.d, (byte) 21));
                break;
            case 9:
                cn.g3(new fz7(this.b, (Object) tLObject, this.c, (Object) tL_error, this.d, (byte) 23));
                break;
            case 10:
                cn.g3(new r59((r28) this.b, tLObject, this.c, (String) this.d, (byte) 17));
                break;
            case 11:
                epa epaVar = (epa) this.b;
                e eVar = (e) this.c;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.d;
                if (tL_error != null) {
                    cn.g3(new loa(epaVar, tL_error, eVar, tLMethod_messages_editMessage, (byte) 1));
                    break;
                } else {
                    epaVar.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 12:
                cn.g3(new jna((epa) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 13:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                ef efVar2 = (ef) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                cn.g3(new r59((Object) sessionsActivity, (Object) efVar2, (Object) tL_error, (Object) tL_authorization, (byte) 21));
                break;
            case 14:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                ef efVar3 = (ef) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                cn.g3(new r59((Object) sessionsActivity2, (Object) efVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 20));
                break;
            case 15:
                cn.g3(new r59((Object) tLObject, this.b, this.d, this.c, (byte) 24));
                break;
            case 16:
                Utilities.d.b(new fz7((byte) 27, this.b, (Object) tLObject, this.c, this.d, tL_error));
                break;
            case 17:
                ndb ndbVar = (ndb) this.b;
                j31 j31Var = (j31) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            cn.g3(new pxa((Object) ndbVar, (Object) j31Var, (Object) tL_error, (byte) 13));
                            break;
                        } else {
                            cn.g3(new wxa(ndbVar, j31Var, Long.parseLong(tL_error.text.substring(26)), (byte) 1));
                            break;
                        }
                    }
                } else {
                    cq7.w1(ndbVar.a).e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new pxa((Object) ndbVar, (Object) j31Var, (Object) tL_starGiftUnique, (byte) 12));
                    break;
                }
                break;
            case 18:
                ndb ndbVar2 = (ndb) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                ef efVar4 = (ef) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    cq7.w1(ndbVar2.a).p4(messages_messages.users, false);
                    cq7.w1(ndbVar2.a).i4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                qh7Var = new qh7(ndbVar2.a, message, false, false);
                                qh7Var.Z5();
                            }
                        }
                    }
                }
                if (qh7Var == null) {
                    cn.g3(new ge(efVar4, (byte) 7));
                    break;
                } else {
                    cn.g3(new pxa((Object) ndbVar2, (Object) efVar4, (Object) qh7Var, (byte) 17));
                    break;
                }
                break;
            case 19:
                cn.g3(new r59((r28) this.b, tLObject, this.c, (String) this.d, (byte) 29));
                break;
            case 20:
                cn.g3(new web((zfb) this.b, tL_error, (vwc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d));
                break;
            case 21:
                cn.g3(new fz7(this.b, tL_error, this.c, (Object) tLObject, (TLObject) this.d, (byte) 29));
                break;
            case 22:
                cn.g3(new fz7(this.b, tL_error, this.c, (Object) tLObject, (TLObject) this.d, (byte) 28));
                break;
            case 23:
                yjb yjbVar = (yjb) this.b;
                String str2 = (String) this.c;
                lz lzVar = (lz) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        zjb zjbVar = yjbVar.r;
                        sn1Var = mkb.m0(jSONObject, zjbVar.i, zjbVar == yjbVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(yjbVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                cn.g3(new bab(yjbVar, sn1Var, str2, lzVar, (byte) 5));
                break;
            case 24:
                cn.g3(new web((jnb) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                break;
            case 25:
                cn.g3(new web((ssb) this.b, (ef) this.c, tLObject, (TLMethod_phone_getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 7));
                break;
            case 26:
                cn.g3(new web((xxb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 8));
                break;
            case 27:
                cn.g3(new bab(tLObject, (b7c) this.b, (c7c) this.c, (TLRPC.TL_theme) this.d, (byte) 15));
                break;
            case 28:
                cn.g3(new bab((ihc) this.b, tLObject, (String) this.c, (ef) this.d, (byte) 17));
                break;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    cn.g3(new wbc((Object) twoStepVerificationActivity, (Object) tL_error, (byte) 16));
                    break;
                } else {
                    Utilities.e.b(new bab(twoStepVerificationActivity, bArr, tLObject, bArr2, (byte) 21));
                    break;
                }
        }
    }

    public /* synthetic */ q39(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
