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
import org.telegram.tlgen.TLMethod_bots_setBotInfo;
import org.telegram.tlgen.TLMethod_messages_sendScheduledMessages;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ln(String str, ArrayList arrayList) {
        this.a = (byte) 4;
        this.c = arrayList;
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        byte b = 29;
        byte b2 = 17;
        switch (this.a) {
            case 0:
                nn nnVar = (nn) this.b;
                j38.f(nnVar.e).d(new mn(nnVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                cn.g3(new o57(this.b, this.c, (Object) tLObject, (byte) 10));
                break;
            case 2:
                cn.g3(new o57(tLObject, (pq7) this.b, (ela) this.c));
                break;
            case 3:
                pq7 pq7Var = (pq7) this.b;
                je5 je5Var = (je5) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    pq7Var.o4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_contacts_found.users.size(); i++) {
                        TLRPC.User user = tL_contacts_found.users.get(i);
                        if (!user.self && !uwc.z(user) && !uwc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    cn.g3(new a30(je5Var, arrayList, (byte) 14));
                    break;
                }
                break;
            case 4:
                cn.g3(new om7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                cn.g3(new o57((byte) 25, this.b, this.c, tLObject));
                break;
            case 6:
                cn.g3(new om7((vv0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                cn.g3(new o57((byte) 26, this.b, this.c, tLObject));
                break;
            case 8:
                cn.g3(new ky0((r71) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 6));
                break;
            case 9:
                cn.g3(new om7((ob1) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                rj1 rj1Var = (rj1) this.b;
                ef efVar = (ef) this.c;
                rj1Var.getClass();
                cn.g3(new ky0(rj1Var, tLObject, efVar, b2));
                break;
            case 11:
                cn.g3(new ky0((yk1) this.b, tLObject, (k8c) this.c, (byte) 18));
                break;
            case 12:
                cn.g3(new ky0((pm1) this.b, tLObject, (Activity) this.c, (byte) 21));
                break;
            case 13:
                yx1 yx1Var = (yx1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                yx1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    cn.g3(new wo1(yx1Var, !messages_messages.messages.isEmpty() ? ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset : ((TLRPC.messages_Messages) tLObject2).offset_id_offset, (byte) 5));
                    break;
                }
                break;
            case 14:
                cn.g3(new ky0((yx1) this.b, tLObject, (TLRPC.User) this.c, (byte) 27));
                break;
            case 15:
                cn.g3(new om7((yx1) this.b, tLObject, tL_error, (et7) this.c, (byte) 29));
                break;
            case 16:
                yx1 yx1Var2 = (yx1) this.b;
                TLMethod_messages_sendScheduledMessages tLMethod_messages_sendScheduledMessages = (TLMethod_messages_sendScheduledMessages) this.c;
                yx1Var2.getClass();
                if (tL_error == null) {
                    yx1Var2.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new dl1(yx1Var2, tLMethod_messages_sendScheduledMessages, (byte) 12));
                    break;
                } else if (tL_error.text != null) {
                    cn.g3(new dl1(yx1Var2, tL_error, (byte) 13));
                    break;
                }
                break;
            case 17:
                cn.g3(new jr1((zv1) this.b, tLObject, (fi7) this.c, (byte) 2));
                break;
            case 18:
                cn.g3(new c12((a52) this.b, (p42) this.c, (byte) 8));
                break;
            case 19:
                cn.g3(new c12((a52) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 9));
                break;
            case 20:
                jd2 jd2Var = (jd2) this.b;
                TLMethod_bots_setBotInfo tLMethod_bots_setBotInfo = (TLMethod_bots_setBotInfo) this.c;
                TLRPC.UserFull userFull = jd2Var.I0;
                if (userFull != null) {
                    userFull.about = tLMethod_bots_setBotInfo.about;
                    jd2Var.getMessagesStorage().p2(jd2Var.I0, false);
                }
                cn.g3(new dd2(jd2Var, (byte) 1));
                break;
            case 21:
                cn.g3(new c12((te2) this.b, (ef[]) this.c, b));
                break;
            case 22:
                di2 di2Var = (di2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                di2Var.getClass();
                cn.g3(new dr1(di2Var, tL_error, tLObject, twoStepVerificationActivity, (byte) 9));
                break;
            case 23:
                cn.g3(new jr1((aj2) this.b, tLObject, (k8c) this.c, (byte) 19));
                break;
            case 24:
                cn.g3(new ke2((uk2) this.b, (ds7) this.c, b2));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (dyc) this.c, tLObject, tL_error);
                break;
            case 26:
                j03 j03Var = (j03) this.b;
                t49 t49Var = (t49) this.c;
                if (tL_error == null) {
                    j03Var.d0.clear();
                    j03Var.c0.clear();
                    j03Var.q0 = 0;
                    j03Var.s = false;
                    j03Var.e = false;
                    j03Var.h = false;
                    j03Var.b = false;
                    j03Var.r = false;
                    j03Var.w = "";
                    cn.g3(new ke2(j03Var, t49Var, b));
                    break;
                } else {
                    cn.g3(t49Var);
                    break;
                }
            case 27:
                j03 j03Var2 = (j03) this.b;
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
                    j03Var2.getMessagesController().d4(updates, false);
                    for (int i3 = 0; i3 < updates.users.size(); i3++) {
                        TLRPC.User user3 = updates.users.get(i3);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new a03((Object) j03Var2, (Object) user3, (byte) (null == true ? 1 : 0)));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            j03Var2.getMessagesStorage().g1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                j03.m(0, user3.first_name, user3.last_name);
                                j03Var2.getMessagesStorage().e(user3.phone, "");
                                g03 g03Var = (g03) j03Var2.d0.get(user3.phone);
                                if (g03Var != null && (indexOf = g03Var.g.indexOf(user3.phone)) != -1) {
                                    g03Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    cn.g3(new jr1(j03Var2, updates, user2, (byte) 28));
                    break;
                }
                break;
            case 28:
                j03 j03Var3 = (j03) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    cn.g3(new jr1(j03Var3, editor, (Vector) tLObject, b));
                    break;
                }
                break;
            default:
                cn.g3(new x33((y24) this.b, tLObject, (fi7) this.c, b2));
                break;
        }
    }

    public /* synthetic */ ln(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
