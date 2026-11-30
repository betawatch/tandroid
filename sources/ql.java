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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ql implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ql(String str, ArrayList arrayList) {
        this.a = (byte) 4;
        this.c = arrayList;
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        byte b = 11;
        byte b2 = 7;
        byte b3 = 22;
        byte b4 = 29;
        byte b5 = 19;
        switch (this.a) {
            case 0:
                sl slVar = (sl) this.b;
                lq7.f(slVar.e).d(new rl(slVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                hl.d3(new ju6(this.b, this.c, (Object) tLObject, (byte) 10));
                break;
            case 2:
                hl.d3(new ju6(tLObject, (ef7) this.b, (j6a) this.c));
                break;
            case 3:
                ef7 ef7Var = (ef7) this.b;
                c55 c55Var = (c55) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    ef7Var.j4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_contacts_found.users.size(); i++) {
                        TLRPC.User user = tL_contacts_found.users.get(i);
                        if (!user.self && !jfc.z(user) && !jfc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    hl.d3(new z20(c55Var, arrayList, b));
                    break;
                }
                break;
            case 4:
                hl.d3(new xb7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                hl.d3(new ju6((byte) 26, this.b, this.c, tLObject));
                break;
            case 6:
                hl.d3(new xb7((zs0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                hl.d3(new ju6((byte) 27, this.b, this.c, tLObject));
                break;
            case 8:
                hl.d3(new tu0((s41) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, b2));
                break;
            case 9:
                hl.d3(new xb7((l81) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                pg1 pg1Var = (pg1) this.b;
                id idVar = (id) this.c;
                pg1Var.getClass();
                hl.d3(new tu0(pg1Var, tLObject, idVar, (byte) 18));
                break;
            case 11:
                hl.d3(new tu0((wh1) this.b, tLObject, (wrb) this.c, b5));
                break;
            case 12:
                hl.d3(new tu0((kj1) this.b, tLObject, (Activity) this.c, b3));
                break;
            case 13:
                cv1 cv1Var = (cv1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                cv1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    hl.d3(new wl1(cv1Var, !messages_messages.messages.isEmpty() ? ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset : ((TLRPC.messages_Messages) tLObject2).offset_id_offset, (byte) 4));
                    break;
                }
                break;
            case 14:
                hl.d3(new qn1((cv1) this.b, tLObject, (TLRPC.User) this.c, null == true ? 1 : 0));
                break;
            case 15:
                hl.d3(new co1((cv1) this.b, tLObject, tL_error, (uh7) this.c, (byte) 0));
                break;
            case 16:
                cv1 cv1Var2 = (cv1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                cv1Var2.getClass();
                if (tL_error == null) {
                    cv1Var2.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new lj1(cv1Var2, tL_messages_sendScheduledMessages, b));
                    break;
                } else if (tL_error.text != null) {
                    hl.d3(new lj1(cv1Var2, tL_error, (byte) 12));
                    break;
                }
                break;
            case 17:
                hl.d3(new qn1((ft1) this.b, tLObject, (a77) this.c, (byte) 5));
                break;
            case 18:
                hl.d3(new gy1((s12) this.b, (l12) this.c, b2));
                break;
            case 19:
                hl.d3(new gy1((s12) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 8));
                break;
            case 20:
                n92 n92Var = (n92) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = n92Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    n92Var.getMessagesStorage().l2(n92Var.E0, false);
                }
                hl.d3(new i92(n92Var, (byte) 2));
                break;
            case 21:
                hl.d3(new gy1((va2) this.b, (id[]) this.c, b4));
                break;
            case 22:
                zd2 zd2Var = (zd2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                zd2Var.getClass();
                hl.d3(new co1(zd2Var, tL_error, tLObject, twoStepVerificationActivity, false, (byte) 9));
                break;
            case 23:
                hl.d3(new qn1((we2) this.b, tLObject, (wrb) this.c, b3));
                break;
            case 24:
                hl.d3(new ma2((ng2) this.b, (yg7) this.c, (byte) 17));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (ggc) this.c, tLObject, tL_error);
                break;
            case 26:
                wv2 wv2Var = (wv2) this.b;
                br8 br8Var = (br8) this.c;
                if (tL_error == null) {
                    wv2Var.a0.clear();
                    wv2Var.Z.clear();
                    wv2Var.n0 = 0;
                    wv2Var.s = false;
                    wv2Var.e = false;
                    wv2Var.h = false;
                    wv2Var.b = false;
                    wv2Var.r = false;
                    wv2Var.w = "";
                    hl.d3(new ma2(wv2Var, br8Var, b4));
                    break;
                } else {
                    hl.d3(br8Var);
                    break;
                }
            case 27:
                wv2 wv2Var2 = (wv2) this.b;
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
                    wv2Var2.getMessagesController().Y3(updates, false);
                    for (int i3 = 0; i3 < updates.users.size(); i3++) {
                        TLRPC.User user3 = updates.users.get(i3);
                        if (user3.id == user2.id) {
                            Utilities.h.c(new mv2((Object) wv2Var2, (Object) user3, (byte) (null == true ? 1 : 0)));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            wv2Var2.getMessagesStorage().d1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                wv2.m(0, user3.first_name, user3.last_name);
                                wv2Var2.getMessagesStorage().e(user3.phone, "");
                                tv2 tv2Var = (tv2) wv2Var2.a0.get(user3.phone);
                                if (tv2Var != null && (indexOf = tv2Var.g.indexOf(user3.phone)) != -1) {
                                    tv2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    hl.d3(new nv2(wv2Var2, updates, user2, null == true ? 1 : 0));
                    break;
                }
                break;
            case 28:
                wv2 wv2Var3 = (wv2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    hl.d3(new nv2(wv2Var3, editor, (Vector) tLObject, (byte) 1));
                    break;
                }
                break;
            default:
                hl.d3(new nv2((fw3) this.b, tLObject, (a77) this.c, b5));
                break;
        }
    }

    public /* synthetic */ ql(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
