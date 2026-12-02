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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class es8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ es8(boolean[] zArr, ku0 ku0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = ku0Var;
        this.c = userFull;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        z77 z77Var = null;
        r1 = null;
        r1 = null;
        cl1 cl1Var = null;
        z77Var = null;
        byte b = 2;
        char c = 1;
        switch (this.a) {
            case 0:
                gl.d3(new jt7((fs8) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 9));
                break;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                hd hdVar = (hd) this.c;
                TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                gl.d3(new r17(privacySettingsActivity, hdVar, tLObject, setaccountttl, (byte) 27));
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                nv8 nv8Var = (nv8) this.d;
                RectF rectF = ProfileActivity.Z6;
                gl.d3(new jt7(profileActivity, tLObject, tL_username, nv8Var, tL_error, (byte) 11));
                break;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.Z6;
                gl.d3(new jt7(profileActivity2, tLObject, str, user, tL_error, (byte) 12));
                break;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.Z6;
                gl.d3(new jt7(profileActivity3, tLObject, userFull, tL_birthday, tL_error, (byte) 13));
                break;
            case 5:
                gl.d3(new eu8(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 6:
                gl.d3(new jt7((t59) this.b, tLObject, (ArrayList) this.c, (TLRPC.TL_messages_sendQuickReplyMessages) this.d, tL_error));
                break;
            case 7:
                gl.d3(new jt7((x6a) this.b, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (TLRPC.User) this.d, (byte) 19));
                break;
            case 8:
                gl.d3(new jt7((w9a) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d, (byte) 21));
                break;
            case 9:
                gl.d3(new eu8(this.b, (Object) tLObject, this.c, this.d, (byte) 17));
                break;
            case 10:
                oca ocaVar = (oca) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error != null) {
                    gl.d3(new wba(ocaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    break;
                } else {
                    ocaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 11:
                gl.d3(new taa((oca) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                hd hdVar2 = (hd) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                gl.d3(new eu8((Object) sessionsActivity, (Object) hdVar2, (Object) tL_error, (Object) tL_authorization, (byte) 21));
                break;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                hd hdVar3 = (hd) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                gl.d3(new eu8((Object) sessionsActivity2, (Object) hdVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 20));
                break;
            case 14:
                gl.d3(new eu8(tLObject, (boolean[]) this.b, (ku0) this.d, (TLRPC.UserFull) this.c));
                break;
            case 15:
                xza xzaVar = (xza) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                hd hdVar4 = (hd) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    fg7.s1(xzaVar.a).j4(messages_messages.users, false);
                    fg7.s1(xzaVar.a).c4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                z77Var = new z77(xzaVar.a, message, false, false);
                                z77Var.K5();
                            }
                        }
                    }
                }
                if (z77Var == null) {
                    gl.d3(new tc(hdVar4, (byte) 6));
                    break;
                } else {
                    gl.d3(new qxa(xzaVar, hdVar4, z77Var, b));
                    break;
                }
                break;
            case 16:
                xza xzaVar2 = (xza) this.b;
                x01 x01Var = (x01) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            gl.d3(new sr9((Object) xzaVar2, (Object) x01Var, (Object) tL_error, (byte) 29));
                            break;
                        } else {
                            gl.d3(new ft6((Object) xzaVar2, (Object) x01Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                            break;
                        }
                    }
                } else {
                    fg7.s1(xzaVar2.a).Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new sr9((Object) xzaVar2, (Object) x01Var, (Object) tL_starGiftUnique, (byte) 28));
                    break;
                }
                break;
            case 17:
                gl.d3(new eu8(this.b, (Object) tLObject, this.c, this.d, (byte) 27));
                break;
            case 18:
                gl.d3(new jt7((j2b) this.b, tL_error, (ohc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 29));
                break;
            case 19:
                gl.d3(new jt7((j2b) this.b, tL_error, (wx4) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 26));
                break;
            case 20:
                gl.d3(new jt7((j2b) this.b, tL_error, (tf2) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d, (byte) 25));
                break;
            case 21:
                h6b h6bVar = (h6b) this.b;
                String str2 = (String) this.c;
                v6b v6bVar = (v6b) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        i6b i6bVar = h6bVar.r;
                        cl1Var = w6b.f0(jSONObject, i6bVar.i, i6bVar == h6bVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(h6bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                gl.d3(new hxa((Object) h6bVar, (Object) cl1Var, (Object) str2, (Object) v6bVar, (byte) 2));
                break;
            case 22:
                gl.d3(new t1b((u9b) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d, (byte) 2));
                break;
            case 23:
                gl.d3(new t1b((ueb) this.b, (hd) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 4));
                break;
            case 24:
                gl.d3(new t1b((yjb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 5));
                break;
            case 25:
                gl.d3(new hxa(tLObject, (ctb) this.b, (dtb) this.c, (TLRPC.TL_theme) this.d));
                break;
            case 26:
                gl.d3(new hxa(this.b, tLObject, this.c, this.d, (byte) 14));
                break;
            case 27:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    gl.d3(new j9c(twoStepVerificationActivity, tL_error, b));
                    break;
                } else {
                    Utilities.e.c(new hxa((Object) twoStepVerificationActivity, (Object) bArr, (Object) tLObject, (Object) bArr2, (byte) 19));
                    break;
                }
            case 28:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.d, tLObject, tL_error);
                break;
            default:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (yqc) this.d, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ es8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
