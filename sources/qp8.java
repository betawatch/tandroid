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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qp8(boolean[] zArr, yt0 yt0Var, TLRPC.UserFull userFull) {
        this.a = (byte) 14;
        this.b = zArr;
        this.d = yt0Var;
        this.c = userFull;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        y57 y57Var = null;
        r1 = null;
        r1 = null;
        qk1 qk1Var = null;
        y57Var = null;
        char c = 1;
        byte b = 0;
        switch (this.a) {
            case 0:
                gl.d3(new xq7(this.b, (Object) tLObject, this.c, this.d, (Object) tL_error, (byte) 9));
                break;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                hd hdVar = (hd) this.c;
                TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                gl.d3(new sz6(privacySettingsActivity, hdVar, tLObject, setaccountttl, (byte) 27));
                break;
            case 2:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                at8 at8Var = (at8) this.d;
                RectF rectF = ProfileActivity.Z6;
                gl.d3(new xq7((Object) profileActivity, (Object) tLObject, (Object) tL_username, (Object) at8Var, (Object) tL_error, (byte) 11));
                break;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.Z6;
                gl.d3(new xq7((Object) profileActivity2, (Object) tLObject, (Object) str, (Object) user, (Object) tL_error, (byte) 12));
                break;
            case 4:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.Z6;
                gl.d3(new xq7((Object) profileActivity3, (Object) tLObject, (Object) userFull, (Object) tL_birthday, (Object) tL_error, (byte) 13));
                break;
            case 5:
                gl.d3(new rr8(this.b, (Object) tLObject, this.c, this.d, (byte) 3));
                break;
            case 6:
                gl.d3(new xq7(this.b, (Object) tLObject, (ArrayList) this.c, this.d, (Object) tL_error, (byte) 16));
                break;
            case 7:
                gl.d3(new xq7(this.b, (Object) tL_error, (Object) tLObject, this.c, this.d, (byte) 19));
                break;
            case 8:
                gl.d3(new xq7(this.b, (Object) tLObject, this.c, (Object) tL_error, this.d, (byte) 21));
                break;
            case 9:
                gl.d3(new rr8(this.b, (Object) tLObject, this.c, this.d, (byte) 17));
                break;
            case 10:
                eaa eaaVar = (eaa) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error != null) {
                    gl.d3(new l9a(eaaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    break;
                } else {
                    eaaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 11:
                gl.d3(new i8a((eaa) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                hd hdVar2 = (hd) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                gl.d3(new rr8((Object) sessionsActivity, (Object) hdVar2, (Object) tL_error, (Object) tL_authorization, (byte) 21));
                break;
            case 13:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                hd hdVar3 = (hd) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                gl.d3(new rr8((Object) sessionsActivity2, (Object) hdVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 20));
                break;
            case 14:
                gl.d3(new rr8(tLObject, (boolean[]) this.b, (yt0) this.d, (TLRPC.UserFull) this.c));
                break;
            case 15:
                kxa kxaVar = (kxa) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                hd hdVar4 = (hd) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ce7.s1(kxaVar.a).j4(messages_messages.users, false);
                    ce7.s1(kxaVar.a).c4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                y57Var = new y57(kxaVar.a, message, false, false);
                                y57Var.K5();
                            }
                        }
                    }
                }
                if (y57Var == null) {
                    gl.d3(new tc(hdVar4, (byte) 6));
                    break;
                } else {
                    gl.d3(new dva((Object) kxaVar, (Object) hdVar4, (Object) y57Var, (byte) 2));
                    break;
                }
                break;
            case 16:
                kxa kxaVar2 = (kxa) this.b;
                m01 m01Var = (m01) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            gl.d3(new hp9((Object) kxaVar2, (Object) m01Var, (Object) tL_error, (byte) 29));
                            break;
                        } else {
                            gl.d3(new fr6((Object) kxaVar2, (Object) m01Var, Long.parseLong(tL_error.text.substring(26)), (byte) 27));
                            break;
                        }
                    }
                } else {
                    ce7.s1(kxaVar2.a).Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new hp9((Object) kxaVar2, (Object) m01Var, (Object) tL_starGiftUnique, (byte) 28));
                    break;
                }
                break;
            case 17:
                gl.d3(new rr8(this.b, (Object) tLObject, this.c, this.d, (byte) 27));
                break;
            case 18:
                gl.d3(new xq7(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 29));
                break;
            case 19:
                gl.d3(new xq7(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 26));
                break;
            case 20:
                gl.d3(new xq7(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 25));
                break;
            case 21:
                v3b v3bVar = (v3b) this.b;
                String str2 = (String) this.c;
                j4b j4bVar = (j4b) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        w3b w3bVar = v3bVar.r;
                        qk1Var = k4b.d0(jSONObject, w3bVar.i, w3bVar == v3bVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(v3bVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                gl.d3(new uua((Object) v3bVar, (Object) qk1Var, (Object) str2, (Object) j4bVar, (byte) 2));
                break;
            case 22:
                gl.d3(new hza((i7b) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d, (byte) 2));
                break;
            case 23:
                gl.d3(new hza((jcb) this.b, (hd) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 4));
                break;
            case 24:
                gl.d3(new hza((lhb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 5));
                break;
            case 25:
                gl.d3(new uua(tLObject, (nqb) this.b, (oqb) this.c, (TLRPC.TL_theme) this.d));
                break;
            case 26:
                gl.d3(new uua(this.b, tLObject, this.c, this.d, (byte) 14));
                break;
            case 27:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    gl.d3(new n9c(twoStepVerificationActivity, tL_error, b));
                    break;
                } else {
                    Utilities.e.c(new uua((Object) twoStepVerificationActivity, (Object) bArr, (Object) tLObject, (Object) bArr2, (byte) 19));
                    break;
                }
            case 28:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.d, tLObject, tL_error);
                break;
            default:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (ioc) this.d, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ qp8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
