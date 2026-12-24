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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_account_setAccountTTL;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lc8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lc8(tw7 tw7Var, Object obj, String str, byte b) {
        this.a = b;
        this.b = tw7Var;
        this.d = obj;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        fc7 fc7Var = null;
        r1 = null;
        r1 = null;
        xl1 xl1Var = null;
        fc7Var = null;
        char c = 1;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                String str = (String) this.c;
                TLMethod_account_getPassword tLMethod_account_getPassword = (TLMethod_account_getPassword) this.d;
                pVar.getClass();
                bm.g3(new ht7((Object) pVar, tL_error, (Object) tLObject, (Object) str, (TLObject) tLMethod_account_getPassword, (byte) 4));
                break;
            case 1:
                bm.g3(new h67((qg8) this.b, tLObject, (TL_stories.StoryItem) this.c, (cqc) this.d, (byte) 18));
                break;
            case 2:
                bm.g3(new h67((pl8) this.b, tLObject, (znc) this.c, (TLRPC.Photo) this.d, (byte) 22));
                break;
            case 3:
                bm.g3(new ht7(this.b, tLObject, this.c, this.d, tL_error, (byte) 10));
                break;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                de deVar = (de) this.c;
                TLMethod_account_setAccountTTL tLMethod_account_setAccountTTL = (TLMethod_account_setAccountTTL) this.d;
                privacySettingsActivity.getClass();
                bm.g3(new h67(privacySettingsActivity, deVar, tLObject, tLMethod_account_setAccountTTL, (byte) 26));
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                l19 l19Var = (l19) this.d;
                RectF rectF = ProfileActivity.g7;
                bm.g3(new ht7((Object) profileActivity, tLObject, (Object) tL_username, (Object) l19Var, tL_error, (byte) 13));
                break;
            case 6:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str2 = (String) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                RectF rectF2 = ProfileActivity.g7;
                bm.g3(new ht7((Object) profileActivity2, tLObject, (Object) str2, (Object) user, tL_error, (byte) 12));
                break;
            case 7:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.d;
                RectF rectF3 = ProfileActivity.g7;
                bm.g3(new ht7((Object) profileActivity3, tLObject, (Object) userFull, (Object) tL_birthday, tL_error, (byte) 14));
                break;
            case 8:
                bm.g3(new zz8(this.b, (Object) tLObject, this.c, this.d, (byte) 2));
                break;
            case 9:
                bm.g3(new ht7(this.b, tLObject, this.c, this.d, tL_error, (byte) 17));
                break;
            case 10:
                bm.g3(new zz8((byte) 10, this.b, this.c, this.d, tLObject));
                break;
            case 11:
                bm.g3(new ht7(this.b, tL_error, (Object) tLObject, this.c, (TLObject) this.d, (byte) 21));
                break;
            case 12:
                bm.g3(new ht7(this.b, (Object) tLObject, this.c, (Object) tL_error, this.d, (byte) 23));
                break;
            case 13:
                bm.g3(new zz8(this.b, (Object) tLObject, this.d, this.c, (byte) 16));
                break;
            case 14:
                pia piaVar = (pia) this.b;
                e eVar = (e) this.c;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.d;
                if (tL_error != null) {
                    bm.g3(new wha(piaVar, tL_error, eVar, tLMethod_messages_editMessage, (byte) 1));
                    break;
                } else {
                    piaVar.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    break;
                }
            case 15:
                bm.g3(new tga((pia) this.b, (String) this.c, (List) this.d, c == true ? 1 : 0));
                break;
            case 16:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                de deVar2 = (de) this.c;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity.getClass();
                bm.g3(new zz8((Object) sessionsActivity, (Object) deVar2, (Object) tL_error, (Object) tL_authorization, (byte) 20));
                break;
            case 17:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                de deVar3 = (de) this.c;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity2.getClass();
                bm.g3(new zz8((Object) sessionsActivity2, (Object) deVar3, (Object) tL_error, (Object) tL_webAuthorization, (byte) 19));
                break;
            case 18:
                bm.g3(new zz8((byte) 23, this.b, this.c, this.d, tLObject));
                break;
            case 19:
                Utilities.d.b(new ht7((byte) 27, this.b, (Object) tLObject, this.c, this.d, tL_error));
                break;
            case 20:
                o6b o6bVar = (o6b) this.b;
                r11 r11Var = (r11) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!tL_error.text.startsWith("STARGIFT_RESELL_TOO_EARLY_")) {
                            bm.g3(new dra((Object) o6bVar, (Object) r11Var, (Object) tL_error, (byte) 12));
                            break;
                        } else {
                            bm.g3(new kx6((Object) o6bVar, (Object) r11Var, Long.parseLong(tL_error.text.substring(26)), (byte) 26));
                            break;
                        }
                    }
                } else {
                    pk7.u1(o6bVar.a).b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new dra((Object) o6bVar, (Object) r11Var, (Object) tL_starGiftUnique, (byte) 11));
                    break;
                }
                break;
            case 21:
                o6b o6bVar2 = (o6b) this.b;
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) this.c;
                de deVar4 = (de) this.d;
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    pk7.u1(o6bVar2.a).m4(messages_messages.users, false);
                    pk7.u1(o6bVar2.a).f4(messages_messages.chats, false);
                    int i = 0;
                    while (true) {
                        if (i < messages_messages.messages.size()) {
                            TLRPC.Message message = messages_messages.messages.get(i);
                            if (message == null || (message instanceof TLRPC.TL_messageEmpty) || message.id != tL_messageActionStarGift.upgrade_msg_id) {
                                i++;
                            } else {
                                fc7Var = new fc7(o6bVar2.a, message, false, false);
                                fc7Var.X5();
                            }
                        }
                    }
                }
                if (fc7Var == null) {
                    bm.g3(new fd(deVar4, (byte) 7));
                    break;
                } else {
                    bm.g3(new dra((Object) o6bVar2, (Object) deVar4, (Object) fc7Var, (byte) 16));
                    break;
                }
            case 22:
                bm.g3(new zz8(this.b, (Object) tLObject, this.d, this.c, (byte) 28));
                break;
            case 23:
                bm.g3(new y7b((a9b) this.b, tL_error, (vpc) this.c, tLObject, (TLRPC.TL_inputInvoiceStars) this.d));
                break;
            case 24:
                bm.g3(new ht7(this.b, tL_error, this.c, (Object) tLObject, (TLObject) this.d, (byte) 29));
                break;
            case 25:
                bm.g3(new ht7(this.b, tL_error, this.c, (Object) tLObject, (TLObject) this.d, (byte) 28));
                break;
            case 26:
                adb adbVar = (adb) this.b;
                String str3 = (String) this.c;
                odb odbVar = (odb) this.d;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        JSONObject jSONObject = new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data);
                        bdb bdbVar = adbVar.r;
                        xl1Var = pdb.f0(jSONObject, bdbVar.i, bdbVar == adbVar.x.x);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(adbVar.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                bm.g3(new x3b((Object) adbVar, (Object) xl1Var, (Object) str3, (Object) odbVar, (byte) 4));
                break;
            case 27:
                bm.g3(new y7b((ngb) this.b, (String) this.c, tL_error, tLObject, (TextView) this.d));
                break;
            case 28:
                bm.g3(new y7b((vlb) this.b, (de) this.c, tLObject, (TLMethod_phone_getGroupCallStreamRtmpUrl) this.d, tL_error, (byte) 7));
                break;
            default:
                bm.g3(new y7b((irb) this.b, tLObject, (TLRPC.UserFull) this.c, (TL_account.TL_birthday) this.d, tL_error, (byte) 8));
                break;
        }
    }

    public /* synthetic */ lc8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
