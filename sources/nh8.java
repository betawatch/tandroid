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
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nh8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nh8(r18 r18Var, Object obj, String str, byte b) {
        this.a = b;
        this.b = r18Var;
        this.d = obj;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ug7 ug7Var = null;
        r1 = null;
        r1 = null;
        wm1 wm1Var = null;
        ug7Var = null;
        char c = 1;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                String str = (String) this.c;
                TL_account.getPassword getpassword = (TL_account.getPassword) this.d;
                pVar.getClass();
                cm.f3(new uf8((Object) pVar, (Object) tL_error, (Object) tLObject, (Object) str, (Object) getpassword, (byte) 2));
                break;
            case 1:
                cm.f3(new j37(this.b, (Object) tLObject, this.c, this.d, (byte) 21));
                break;
            case 2:
                cm.f3(new j37(this.b, (Object) tLObject, this.c, this.d, (byte) 25));
                break;
            case 3:
                cm.f3(new uf8(this.b, tLObject, this.c, this.d, tL_error, (byte) 8));
                break;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                ee eeVar = (ee) this.c;
                TL_account.setAccountTTL setaccountttl = (TL_account.setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                cm.f3(new j37((Object) privacySettingsActivity, (Object) eeVar, (Object) tLObject, (Object) setaccountttl, (byte) 29));
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                s69 s69Var = (s69) this.d;
                RectF rectF = ProfileActivity.v7;
                cm.f3(new uf8((Object) profileActivity, tLObject, (Object) tL_username, (Object) s69Var, tL_error, (byte) 11));
                break;
            case 6:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str2 = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.v7;
                cm.f3(new uf8((Object) profileActivity2, tLObject, (Object) str2, (Object) user, tL_error, (byte) 10));
                break;
            case 7:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.v7;
                cm.f3(new uf8((Object) profileActivity3, tLObject, (Object) userFull, (Object) tL_birthday, tL_error, (byte) 12));
                break;
            case 8:
                cm.f3(new y49(this.b, (Object) tLObject, this.c, this.d, (byte) 5, (byte) 0));
                break;
            case 9:
                cm.f3(new uf8(this.b, tLObject, this.c, this.d, tL_error, (byte) 15));
                break;
            case 10:
                cm.f3(new y49((byte) 13, this.b, this.c, this.d, tLObject));
                break;
            case 11:
                cm.f3(new uf8(this.b, (Object) tL_error, (Object) tLObject, this.c, this.d, (byte) 19));
                break;
            case 12:
                cm.f3(new uf8((wla) this.b, tLObject, (TLRPC.TL_inputStorePaymentGiftPremium) this.c, tL_error, (TLRPC.TL_payments_canPurchaseStore) this.d));
                break;
            case 13:
                cm.f3(new y49(this.b, (Object) tLObject, this.d, this.c, (byte) 19, (byte) 0));
                break;
            case 14:
                noa noaVar = (noa) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.d;
                if (tL_error != null) {
                    cm.f3(new vna(noaVar, tL_error, eVar, tL_messages_editMessage, (byte) 1));
                    break;
                } else {
                    noaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 15:
                cm.f3(new tma((noa) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 16:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                ee eeVar2 = (ee) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                cm.f3(new y49((Object) sessionsActivity, (Object) eeVar2, (Object) tL_error, (Object) tL_authorization, (byte) 23, (byte) 0));
                break;
            case 17:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                ee eeVar3 = (ee) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                cm.f3(new y49((Object) sessionsActivity2, (Object) eeVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 22, (byte) 0));
                break;
            case 18:
                cm.f3(new y49((byte) 26, this.b, this.c, this.d, tLObject));
                break;
            case 19:
                Utilities.d.b(new uf8((byte) 25, this.b, (Object) tLObject, this.c, this.d, tL_error));
                break;
            case 20:
                pcb pcbVar = (pcb) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                ee eeVar4 = (ee) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ep7.s1(pcbVar.a).k4(messages_messages.users, false);
                    ep7.s1(pcbVar.a).d4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                ug7Var = new ug7(pcbVar.a, message, false, false);
                                ug7Var.S5();
                            }
                        }
                    }
                }
                if (ug7Var == null) {
                    cm.f3(new fd(eeVar4, (byte) 7));
                    break;
                } else {
                    cm.f3(new eza((Object) pcbVar, (Object) eeVar4, (Object) ug7Var, (byte) 10));
                    break;
                }
                break;
            case 21:
                pcb pcbVar2 = (pcb) this.b;
                k21 k21Var = (k21) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            cm.f3(new eza((Object) pcbVar2, (Object) k21Var, (Object) tL_error, (byte) 6));
                            break;
                        } else {
                            cm.f3(new exa(pcbVar2, k21Var, Long.parseLong(tL_error.text.substring(26)), (byte) 1));
                            break;
                        }
                    }
                } else {
                    ep7.s1(pcbVar2.a).Z3((TLRPC.Updates) tLObject, false);
                    cm.f3(new eza((Object) pcbVar2, (Object) k21Var, (Object) tL_starGiftUnique, (byte) 5));
                    break;
                }
                break;
            case 22:
                cm.f3(new y49(this.b, (Object) tLObject, this.d, this.c, (byte) 29, (byte) 0));
                break;
            case 23:
                cm.f3(new keb(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 0));
                break;
            case 24:
                cm.f3(new uf8(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 27));
                break;
            case 25:
                cm.f3(new uf8(this.b, (Object) tL_error, this.c, (Object) tLObject, this.d, (byte) 26));
                break;
            case 26:
                zib zibVar = (zib) this.b;
                String str3 = (String) this.c;
                ly lyVar = (ly) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        ajb ajbVar = zibVar.r;
                        wm1Var = njb.m0(jSONObject, ajbVar.i, ajbVar == zibVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(zibVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                cm.f3(new r9b((Object) zibVar, (Object) wm1Var, (Object) str3, (Object) lyVar, (byte) 4));
                break;
            case 27:
                cm.f3(new keb(this.b, this.c, (TLObject) tL_error, tLObject, (KeyEvent.Callback) this.d, (byte) 3));
                break;
            case 28:
                cm.f3(new keb((prb) this.b, (ee) this.c, tLObject, (TL_phone.getGroupCallStreamRtmpUrl) this.d, tL_error));
                break;
            default:
                cm.f3(new keb((bxb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error));
                break;
        }
    }

    public /* synthetic */ nh8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
