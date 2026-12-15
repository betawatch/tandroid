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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        byte b = 10;
        byte b2 = 6;
        byte b3 = 2;
        byte b4 = 18;
        byte b5 = 28;
        byte b6 = 27;
        switch (this.a) {
            case 0:
                mm mmVar = (mm) this.b;
                sv7.f(mmVar.e).d(new lm(mmVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                bm.f3(new jy6((p30) this.b, (de) this.c, tLObject, b));
                break;
            case 2:
                bm.f3(new jy6(tLObject, (mj7) this.b, (qba) this.c));
                break;
            case 3:
                mj7 mj7Var = (mj7) this.b;
                m85 m85Var = (m85) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    mj7Var.k4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_contacts_found.users.size(); i++) {
                        TLRPC.User user = tL_contacts_found.users.get(i);
                        if (!user.self && !tlc.z(user) && !tlc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    bm.f3(new d40(m85Var, arrayList, (byte) 12));
                    break;
                }
                break;
            case 4:
                bm.f3(new cg7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                bm.f3(new jy6((byte) 25, this.b, this.c, tLObject));
                break;
            case 6:
                bm.f3(new cg7((iu0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                bm.f3(new jy6((byte) 26, this.b, this.c, tLObject));
                break;
            case 8:
                bm.f3(new xw0((a61) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, b2));
                break;
            case 9:
                bm.f3(new cg7((y91) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                zh1 zh1Var = (zh1) this.b;
                de deVar = (de) this.c;
                zh1Var.getClass();
                bm.f3(new xw0(zh1Var, tLObject, deVar, (byte) 17));
                break;
            case 11:
                bm.f3(new xw0((gj1) this.b, tLObject, (dyb) this.c, b4));
                break;
            case 12:
                bm.f3(new xw0((vk1) this.b, tLObject, (Activity) this.c, (byte) 21));
                break;
            case 13:
                gw1 gw1Var = (gw1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                gw1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    bm.f3(new dn1(gw1Var, !messages_messages.messages.isEmpty() ? ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset : ((TLRPC.messages_Messages) tLObject2).offset_id_offset, (byte) 5));
                    break;
                }
                break;
            case 14:
                bm.f3(new xw0((gw1) this.b, tLObject, (TLRPC.User) this.c, (byte) 29));
                break;
            case 15:
                gw1 gw1Var2 = (gw1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                gw1Var2.getClass();
                if (tL_error == null) {
                    gw1Var2.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new hk1(gw1Var2, tL_messages_sendScheduledMessages, b));
                    break;
                } else if (tL_error.text != null) {
                    bm.f3(new hk1(gw1Var2, tL_error, (byte) 11));
                    break;
                }
                break;
            case 16:
                bm.f3(new kp1((gw1) this.b, tLObject, tL_error, (am7) this.c, (byte) 0));
                break;
            case 17:
                bm.f3(new ip1((ju1) this.b, tLObject, (bb7) this.c, b3));
                break;
            case 18:
                bm.f3(new kz1((b32) this.b, (q22) this.c, b2));
                break;
            case 19:
                bm.f3(new kz1((b32) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 7));
                break;
            case 20:
                fb2 fb2Var = (fb2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = fb2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    fb2Var.getMessagesStorage().p2(fb2Var.E0, false);
                }
                bm.f3(new za2(fb2Var, b3));
                break;
            case 21:
                bm.f3(new kz1((pc2) this.b, (de[]) this.c, b6));
                break;
            case 22:
                xf2 xf2Var = (xf2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                xf2Var.getClass();
                bm.f3(new kp1(xf2Var, tL_error, tLObject, twoStepVerificationActivity, false, (byte) 9));
                break;
            case 23:
                bm.f3(new ip1((tg2) this.b, tLObject, (dyb) this.c, b4));
                break;
            case 24:
                bm.f3(new kc2((ni2) this.b, (ki7) this.c, (byte) 15));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (smc) this.c, tLObject, tL_error);
                break;
            case 26:
                by2 by2Var = (by2) this.b;
                lw8 lw8Var = (lw8) this.c;
                if (tL_error == null) {
                    by2Var.a0.clear();
                    by2Var.Z.clear();
                    by2Var.n0 = 0;
                    by2Var.s = false;
                    by2Var.e = false;
                    by2Var.h = false;
                    by2Var.b = false;
                    by2Var.r = false;
                    by2Var.w = "";
                    bm.f3(new kc2(by2Var, lw8Var, b6));
                    break;
                } else {
                    bm.f3(lw8Var);
                    break;
                }
            case 27:
                by2 by2Var2 = (by2) this.b;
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
                    by2Var2.getMessagesController().Z3(updates, false);
                    for (int i3 = 0; i3 < updates.users.size(); i3++) {
                        TLRPC.User user3 = updates.users.get(i3);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new kc2(by2Var2, user3, b5));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            by2Var2.getMessagesStorage().g1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                by2.m(0, user3.first_name, user3.last_name);
                                by2Var2.getMessagesStorage().e(user3.phone, "");
                                yx2 yx2Var = (yx2) by2Var2.a0.get(user3.phone);
                                if (yx2Var != null && (indexOf = yx2Var.g.indexOf(user3.phone)) != -1) {
                                    yx2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    bm.f3(new ip1(by2Var2, updates, user2, b6));
                    break;
                }
                break;
            case 28:
                by2 by2Var3 = (by2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    bm.f3(new ip1(by2Var3, editor, (Vector) tLObject, b5));
                    break;
                }
                break;
            default:
                bm.f3(new g33((vy3) this.b, tLObject, (bb7) this.c, (byte) 16));
                break;
        }
    }

    public /* synthetic */ km(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
