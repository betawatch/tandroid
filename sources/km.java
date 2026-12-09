// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.Executor;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ km(String str, ArrayList arrayList) {
        this.a = (byte) 4;
        this.c = arrayList;
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        byte b = 12;
        byte b2 = 5;
        byte b3 = 2;
        byte b4 = 18;
        byte b5 = 29;
        switch (this.a) {
            case 0:
                mm mmVar = (mm) this.b;
                dv7.f(mmVar.e).d(new lm(mmVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                bm.f3(new wx6(this.b, this.c, (Object) tLObject, (byte) 10));
                break;
            case 2:
                bm.f3(new wx6(tLObject, (xi7) this.b, (paa) this.c));
                break;
            case 3:
                xi7 xi7Var = (xi7) this.b;
                u75 u75Var = (u75) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    xi7Var.k4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_contacts_found.users.size(); i++) {
                        TLRPC.User user = tL_contacts_found.users.get(i);
                        if (!user.self && !bkc.z(user) && !bkc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    bm.f3(new f40(u75Var, arrayList, b));
                    break;
                }
                break;
            case 4:
                bm.f3(new nf7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                bm.f3(new wx6((byte) 26, this.b, this.c, tLObject));
                break;
            case 6:
                bm.f3(new nf7((iu0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                bm.f3(new wx6((byte) 27, this.b, this.c, tLObject));
                break;
            case 8:
                bm.f3(new cw0((a61) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 7));
                break;
            case 9:
                bm.f3(new nf7((v91) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                yh1 yh1Var = (yh1) this.b;
                de deVar = (de) this.c;
                yh1Var.getClass();
                bm.f3(new cw0(yh1Var, tLObject, deVar, b4));
                break;
            case 11:
                bm.f3(new cw0((fj1) this.b, tLObject, (mwb) this.c, (byte) 19));
                break;
            case 12:
                bm.f3(new cw0((vk1) this.b, tLObject, (Activity) this.c, (byte) 22));
                break;
            case 13:
                kw1 kw1Var = (kw1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                kw1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    bm.f3(new hn1(kw1Var, !messages_messages.messages.isEmpty() ? ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset : ((TLRPC.messages_Messages) tLObject2).offset_id_offset, b2));
                    break;
                }
                break;
            case 14:
                bm.f3(new yo1((kw1) this.b, tLObject, (TLRPC.User) this.c, b3));
                break;
            case 15:
                kw1 kw1Var2 = (kw1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                kw1Var2.getClass();
                if (tL_error == null) {
                    kw1Var2.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new hk1(kw1Var2, tL_messages_sendScheduledMessages, b));
                    break;
                } else if (tL_error.text != null) {
                    bm.f3(new hk1(kw1Var2, tL_error, (byte) 13));
                    break;
                }
                break;
            case 16:
                bm.f3(new np1((kw1) this.b, tLObject, tL_error, (ml7) this.c, (byte) 0));
                break;
            case 17:
                bm.f3(new yo1((nu1) this.b, tLObject, (pa7) this.c, b2));
                break;
            case 18:
                bm.f3(new kz1((f32) this.b, (u22) this.c, (byte) 8));
                break;
            case 19:
                bm.f3(new kz1((f32) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 9));
                break;
            case 20:
                eb2 eb2Var = (eb2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = eb2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    eb2Var.getMessagesStorage().m2(eb2Var.E0, false);
                }
                bm.f3(new ya2(eb2Var, b3));
                break;
            case 21:
                bm.f3(new kz1((mc2) this.b, (de[]) this.c, b5));
                break;
            case 22:
                pf2 pf2Var = (pf2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                pf2Var.getClass();
                bm.f3(new np1(pf2Var, tL_error, tLObject, twoStepVerificationActivity, false, (byte) 9));
                break;
            case 23:
                bm.f3(new yo1((lg2) this.b, tLObject, (mwb) this.c, (byte) 21));
                break;
            case 24:
                bm.f3(new dc2((ci2) this.b, (xh7) this.c, (byte) 17));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (zkc) this.c, tLObject, tL_error);
                break;
            case 26:
                sx2 sx2Var = (sx2) this.b;
                rv8 rv8Var = (rv8) this.c;
                if (tL_error == null) {
                    sx2Var.a0.clear();
                    sx2Var.Z.clear();
                    sx2Var.n0 = 0;
                    sx2Var.s = false;
                    sx2Var.e = false;
                    sx2Var.h = false;
                    sx2Var.b = false;
                    sx2Var.r = false;
                    sx2Var.w = "";
                    bm.f3(new dc2(sx2Var, rv8Var, b5));
                    break;
                } else {
                    bm.f3(rv8Var);
                    break;
                }
            case 27:
                sx2 sx2Var2 = (sx2) this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    TLRPC.UserProfilePhoto userProfilePhoto = user2.photo;
                    if (userProfilePhoto != null && userProfilePhoto.personal) {
                        for (int i2 = 0; i2 < updates.users.size(); i2++) {
                            if (updates.users.get(i2).id == user2.id) {
                                updates.users.get(i2).photo = user2.photo;
                            }
                        }
                    }
                    sx2Var2.getMessagesController().Z3(updates, false);
                    for (int i3 = 0; i3 < updates.users.size(); i3++) {
                        TLRPC.User user3 = updates.users.get(i3);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new ix2((Object) sx2Var2, (Object) user3, (byte) (null == true ? 1 : 0)));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            sx2Var2.getMessagesStorage().e1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                sx2.m(0, user3.first_name, user3.last_name);
                                sx2Var2.getMessagesStorage().e(user3.phone, "");
                                px2 px2Var = (px2) sx2Var2.a0.get(user3.phone);
                                if (px2Var != null && (indexOf = px2Var.g.indexOf(user3.phone)) != -1) {
                                    px2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    bm.f3(new yo1(sx2Var2, updates, user2, b5));
                    break;
                }
                break;
            case 28:
                sx2 sx2Var3 = (sx2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    bm.f3(new nx2(sx2Var3, editor, (Vector) tLObject, null == true ? 1 : 0));
                    break;
                }
                break;
            default:
                bm.f3(new nx2((hy3) this.b, tLObject, (pa7) this.c, b4));
                break;
        }
    }

    public /* synthetic */ km(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
