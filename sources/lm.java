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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lm(String str, ArrayList arrayList) {
        this.a = (byte) 4;
        this.c = arrayList;
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        byte b = 13;
        byte b2 = 2;
        byte b3 = 18;
        byte b4 = 27;
        byte b5 = 16;
        byte b6 = 28;
        switch (this.a) {
            case 0:
                nm nmVar = (nm) this.b;
                v18.f(nmVar.e).d(new mm(nmVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                cm.f3(new e47(this.b, this.c, (Object) tLObject, (byte) 10));
                break;
            case 2:
                cm.f3(new e47(tLObject, (ep7) this.b, (lja) this.c));
                break;
            case 3:
                ep7 ep7Var = (ep7) this.b;
                cd5 cd5Var = (cd5) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    ep7Var.k4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_contacts_found.users.size(); i++) {
                        TLRPC.User user = tL_contacts_found.users.get(i);
                        if (!user.self && !muc.z(user) && !muc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    cm.f3(new n40(cd5Var, arrayList, b));
                    break;
                }
                break;
            case 4:
                cm.f3(new tl7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                cm.f3(new e47(this.b, tLObject, this.c, (byte) 25));
                break;
            case 6:
                cm.f3(new tl7((wu0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                cm.f3(new e47(this.b, tLObject, this.c, (byte) 26));
                break;
            case 8:
                cm.f3(new lx0((r61) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 6));
                break;
            case 9:
                cm.f3(new tl7((pa1) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                ti1 ti1Var = (ti1) this.b;
                ee eeVar = (ee) this.c;
                ti1Var.getClass();
                cm.f3(new lx0(ti1Var, tLObject, eeVar, (byte) 17));
                break;
            case 11:
                cm.f3(new lx0((ak1) this.b, tLObject, (i6c) this.c, b3));
                break;
            case 12:
                cm.f3(new lx0((rl1) this.b, tLObject, (Activity) this.c, (byte) 21));
                break;
            case 13:
                zw1 zw1Var = (zw1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                zw1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    cm.f3(new yn1(zw1Var, !messages_messages.messages.isEmpty() ? ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset : ((TLRPC.messages_Messages) tLObject2).offset_id_offset, (byte) 5));
                    break;
                }
                break;
            case 14:
                cm.f3(new lx0((zw1) this.b, tLObject, (TLRPC.User) this.c, b4));
                break;
            case 15:
                cm.f3(new tl7((zw1) this.b, tLObject, tL_error, (sr7) this.c, (byte) 29));
                break;
            case 16:
                zw1 zw1Var2 = (zw1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                zw1Var2.getClass();
                if (tL_error == null) {
                    zw1Var2.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    cm.f3(new bl1(zw1Var2, tL_messages_sendScheduledMessages, (byte) 12));
                    break;
                } else if (tL_error.text != null) {
                    cm.f3(new bl1(zw1Var2, tL_error, b));
                    break;
                }
                break;
            case 17:
                cm.f3(new hq1((bv1) this.b, tLObject, (ug7) this.c, b2));
                break;
            case 18:
                cm.f3(new e02((d42) this.b, (s32) this.c, (byte) 7));
                break;
            case 19:
                cm.f3(new e02((d42) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 8));
                break;
            case 20:
                ic2 ic2Var = (ic2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = ic2Var.H0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    ic2Var.getMessagesStorage().p2(ic2Var.H0, false);
                }
                cm.f3(new cc2(ic2Var, b2));
                break;
            case 21:
                cm.f3(new e02((sd2) this.b, (ee[]) this.c, b6));
                break;
            case 22:
                ah2 ah2Var = (ah2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                ah2Var.getClass();
                cm.f3(new eq1((Object) ah2Var, (Object) tL_error, (Object) tLObject, (Object) twoStepVerificationActivity, (byte) 9));
                break;
            case 23:
                cm.f3(new hq1((wh2) this.b, tLObject, (i6c) this.c, b3));
                break;
            case 24:
                cm.f3(new nd2((qj2) this.b, (do7) this.c, b5));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (rvc) this.c, tLObject, tL_error);
                break;
            case 26:
                gz2 gz2Var = (gz2) this.b;
                f39 f39Var = (f39) this.c;
                if (tL_error == null) {
                    gz2Var.d0.clear();
                    gz2Var.c0.clear();
                    gz2Var.q0 = 0;
                    gz2Var.s = false;
                    gz2Var.e = false;
                    gz2Var.h = false;
                    gz2Var.b = false;
                    gz2Var.r = false;
                    gz2Var.w = "";
                    cm.f3(new nd2(gz2Var, f39Var, b6));
                    break;
                } else {
                    cm.f3(f39Var);
                    break;
                }
            case 27:
                gz2 gz2Var2 = (gz2) this.b;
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
                    gz2Var2.getMessagesController().Z3(updates, false);
                    for (int i3 = 0; i3 < updates.users.size(); i3++) {
                        TLRPC.User user3 = updates.users.get(i3);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new nd2(gz2Var2, user3, (byte) 29));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            gz2Var2.getMessagesStorage().g1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                gz2.m(0, user3.first_name, user3.last_name);
                                gz2Var2.getMessagesStorage().e(user3.phone, "");
                                dz2 dz2Var = (dz2) gz2Var2.d0.get(user3.phone);
                                if (dz2Var != null && (indexOf = dz2Var.g.indexOf(user3.phone)) != -1) {
                                    dz2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    cm.f3(new hq1(gz2Var2, updates, user2, b4));
                    break;
                }
                break;
            case 28:
                gz2 gz2Var3 = (gz2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    cm.f3(new hq1(gz2Var3, editor, (Vector) tLObject, b6));
                    break;
                }
                break;
            default:
                cm.f3(new l43((q14) this.b, tLObject, (ug7) this.c, b5));
                break;
        }
    }

    public /* synthetic */ lm(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
