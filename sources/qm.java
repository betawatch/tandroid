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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qm(String str, ArrayList arrayList) {
        this.a = (byte) 4;
        this.c = arrayList;
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        byte b = 12;
        byte b2 = 22;
        byte b3 = 18;
        byte b4 = 19;
        byte b5 = 1;
        switch (this.a) {
            case 0:
                sm smVar = (sm) this.b;
                op7.f(smVar.e).d(new rm(smVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                hm.c3(new bu6(this.b, this.c, (Object) tLObject, (byte) 10));
                break;
            case 2:
                hm.c3(new bu6(tLObject, (ye7) this.b, (j5a) this.c));
                break;
            case 3:
                ye7 ye7Var = (ye7) this.b;
                i45 i45Var = (i45) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    ye7Var.k4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_contacts_found.users.size(); i++) {
                        TLRPC.User user = tL_contacts_found.users.get(i);
                        if (!user.self && !nec.z(user) && !nec.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    hm.c3(new x30(i45Var, arrayList, b));
                    break;
                }
                break;
            case 4:
                hm.c3(new rb7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                hm.c3(new bu6(this.b, tLObject, this.c, (byte) 26));
                break;
            case 6:
                hm.c3(new rb7((zt0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                hm.c3(new bu6(this.b, tLObject, this.c, (byte) 27));
                break;
            case 8:
                hm.c3(new tv0((r51) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 7));
                break;
            case 9:
                hm.c3(new rb7((m91) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                nh1 nh1Var = (nh1) this.b;
                ie ieVar = (ie) this.c;
                nh1Var.getClass();
                hm.c3(new tv0(nh1Var, tLObject, ieVar, b3));
                break;
            case 11:
                hm.c3(new tv0((ui1) this.b, tLObject, (arb) this.c, b4));
                break;
            case 12:
                hm.c3(new tv0((jk1) this.b, tLObject, (Activity) this.c, b2));
                break;
            case 13:
                zv1 zv1Var = (zv1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                zv1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    hm.c3(new um1(zv1Var, !messages_messages.messages.isEmpty() ? ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset : ((TLRPC.messages_Messages) tLObject2).offset_id_offset, (byte) 4));
                    break;
                }
                break;
            case 14:
                hm.c3(new oo1((zv1) this.b, tLObject, (TLRPC.User) this.c, null == true ? 1 : 0));
                break;
            case 15:
                hm.c3(new bp1((zv1) this.b, tLObject, tL_error, (nh7) this.c, (byte) 0));
                break;
            case 16:
                zv1 zv1Var2 = (zv1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                zv1Var2.getClass();
                if (tL_error == null) {
                    zv1Var2.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new vj1(zv1Var2, tL_messages_sendScheduledMessages, b));
                    break;
                } else if (tL_error.text != null) {
                    hm.c3(new vj1(zv1Var2, tL_error, (byte) 13));
                    break;
                }
                break;
            case 17:
                hm.c3(new oo1((cu1) this.b, tLObject, (s67) this.c, (byte) 5));
                break;
            case 18:
                hm.c3(new zy1((o22) this.b, (h22) this.c, (byte) 8));
                break;
            case 19:
                hm.c3(new zy1((o22) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 9));
                break;
            case 20:
                ja2 ja2Var = (ja2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = ja2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    ja2Var.getMessagesStorage().l2(ja2Var.E0, false);
                }
                hm.c3(new ea2(ja2Var, (byte) 2));
                break;
            case 21:
                hm.c3(new hb2((rb2) this.b, (ie[]) this.c, null == true ? 1 : 0));
                break;
            case 22:
                we2 we2Var = (we2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                we2Var.getClass();
                hm.c3(new bp1(we2Var, tL_error, tLObject, twoStepVerificationActivity, false, (byte) 9));
                break;
            case 23:
                hm.c3(new oo1((sf2) this.b, tLObject, (arb) this.c, b2));
                break;
            case 24:
                hm.c3(new hb2((jh2) this.b, (rg7) this.c, b3));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (kfc) this.c, tLObject, tL_error);
                break;
            case 26:
                rw2 rw2Var = (rw2) this.b;
                bq8 bq8Var = (bq8) this.c;
                if (tL_error == null) {
                    rw2Var.a0.clear();
                    rw2Var.Z.clear();
                    rw2Var.n0 = 0;
                    rw2Var.s = false;
                    rw2Var.e = false;
                    rw2Var.h = false;
                    rw2Var.b = false;
                    rw2Var.r = false;
                    rw2Var.w = "";
                    hm.c3(new hw2((Object) rw2Var, (Object) bq8Var, (byte) (null == true ? 1 : 0)));
                    break;
                } else {
                    hm.c3(bq8Var);
                    break;
                }
            case 27:
                rw2 rw2Var2 = (rw2) this.b;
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
                    rw2Var2.getMessagesController().Z3(updates, false);
                    for (int i3 = 0; i3 < updates.users.size(); i3++) {
                        TLRPC.User user3 = updates.users.get(i3);
                        if (user3.id == user2.id) {
                            Utilities.h.c(new hw2(rw2Var2, user3, b5));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            rw2Var2.getMessagesStorage().d1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                rw2.m(0, user3.first_name, user3.last_name);
                                rw2Var2.getMessagesStorage().e(user3.phone, "");
                                ow2 ow2Var = (ow2) rw2Var2.a0.get(user3.phone);
                                if (ow2Var != null && (indexOf = ow2Var.g.indexOf(user3.phone)) != -1) {
                                    ow2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    hm.c3(new iw2(rw2Var2, updates, user2, null == true ? 1 : 0));
                    break;
                }
                break;
            case 28:
                rw2 rw2Var3 = (rw2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    hm.c3(new iw2(rw2Var3, editor, (Vector) tLObject, b5));
                    break;
                }
                break;
            default:
                hm.c3(new iw2((yw3) this.b, tLObject, (s67) this.c, b4));
                break;
        }
    }

    public /* synthetic */ qm(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
