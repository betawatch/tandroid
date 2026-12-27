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
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jn(String str, ArrayList arrayList) {
        this.a = (byte) 4;
        this.c = arrayList;
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        byte b = 17;
        byte b2 = 29;
        switch (this.a) {
            case 0:
                ln lnVar = (ln) this.b;
                q28.f(lnVar.e).d(new kn(lnVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                an.h3(new t47(this.b, this.c, (Object) tLObject, (byte) 10));
                break;
            case 2:
                an.h3(new t47(tLObject, (wp7) this.b, (wja) this.c));
                break;
            case 3:
                wp7 wp7Var = (wp7) this.b;
                de5 de5Var = (de5) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    wp7Var.q4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_contacts_found.users.size(); i++) {
                        TLRPC.User user = tL_contacts_found.users.get(i);
                        if (!user.self && !nee.z(user) && !nee.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    an.h3(new y20(de5Var, arrayList, (byte) 14));
                    break;
                }
                break;
            case 4:
                an.h3(new ol7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                an.h3(new t47(this.b, tLObject, this.c, (byte) 25));
                break;
            case 6:
                an.h3(new ol7((qv0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                an.h3(new t47(this.b, tLObject, this.c, (byte) 26));
                break;
            case 8:
                an.h3(new fy0((k71) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 6));
                break;
            case 9:
                an.h3(new ol7((hb1) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                kj1 kj1Var = (kj1) this.b;
                df dfVar = (df) this.c;
                kj1Var.getClass();
                an.h3(new fy0(kj1Var, tLObject, dfVar, (byte) 16));
                break;
            case 11:
                an.h3(new fy0((rk1) this.b, tLObject, (eqd) this.c, (byte) 18));
                break;
            case 12:
                an.h3(new fy0((im1) this.b, tLObject, (Activity) this.c, (byte) 21));
                break;
            case 13:
                qx1 qx1Var = (qx1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                qx1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    an.h3(new po1(qx1Var, !messages_messages.messages.isEmpty() ? ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset : ((TLRPC.messages_Messages) tLObject2).offset_id_offset, (byte) 5));
                    break;
                }
                break;
            case 14:
                an.h3(new fy0((qx1) this.b, tLObject, (TLRPC.User) this.c, (byte) 27));
                break;
            case 15:
                an.h3(new ol7((qx1) this.b, tLObject, tL_error, (ms7) this.c, (byte) 29));
                break;
            case 16:
                qx1 qx1Var2 = (qx1) this.b;
                u9d u9dVar = (u9d) this.c;
                qx1Var2.getClass();
                if (tL_error == null) {
                    qx1Var2.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.h3(new wk1(qx1Var2, u9dVar, (byte) 12));
                    break;
                } else if (tL_error.text != null) {
                    an.h3(new wk1(qx1Var2, tL_error, (byte) 13));
                    break;
                }
                break;
            case 17:
                an.h3(new cr1((rv1) this.b, tLObject, (hh7) this.c, (byte) 2));
                break;
            case 18:
                an.h3(new u02((s42) this.b, (h42) this.c, (byte) 8));
                break;
            case 19:
                an.h3(new u02((s42) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 9));
                break;
            case 20:
                bd2 bd2Var = (bd2) this.b;
                kwc kwcVar = (kwc) this.c;
                TLRPC.UserFull userFull = bd2Var.I0;
                if (userFull != null) {
                    userFull.about = kwcVar.about;
                    bd2Var.getMessagesStorage().q2(bd2Var.I0, false);
                }
                an.h3(new uc2(bd2Var, (byte) 1));
                break;
            case 21:
                an.h3(new u02((ke2) this.b, (df[]) this.c, b2));
                break;
            case 22:
                th2 th2Var = (th2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                th2Var.getClass();
                an.h3(new wq1(th2Var, tL_error, tLObject, twoStepVerificationActivity, (byte) 9));
                break;
            case 23:
                an.h3(new cr1((qi2) this.b, tLObject, (eqd) this.c, (byte) 19));
                break;
            case 24:
                an.h3(new be2((kk2) this.b, (jr7) this.c, b));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$2((Executor) this.b, (xfe) this.c, tLObject, tL_error);
                break;
            case 26:
                a03 a03Var = (a03) this.b;
                o39 o39Var = (o39) this.c;
                if (tL_error == null) {
                    a03Var.d0.clear();
                    a03Var.c0.clear();
                    a03Var.q0 = 0;
                    a03Var.s = false;
                    a03Var.e = false;
                    a03Var.h = false;
                    a03Var.b = false;
                    a03Var.r = false;
                    a03Var.w = "";
                    an.h3(new be2(a03Var, o39Var, b2));
                    break;
                } else {
                    an.h3(o39Var);
                    break;
                }
            case 27:
                a03 a03Var2 = (a03) this.b;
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
                    a03Var2.getMessagesController().f4(updates, false);
                    for (int i3 = 0; i3 < updates.users.size(); i3++) {
                        TLRPC.User user3 = updates.users.get(i3);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new rz2((Object) a03Var2, (Object) user3, (byte) (null == true ? 1 : 0)));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            a03Var2.getMessagesStorage().h1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                a03.m(0, user3.first_name, user3.last_name);
                                a03Var2.getMessagesStorage().e(user3.phone, "");
                                xz2 xz2Var = (xz2) a03Var2.d0.get(user3.phone);
                                if (xz2Var != null && (indexOf = xz2Var.g.indexOf(user3.phone)) != -1) {
                                    xz2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    an.h3(new cr1(a03Var2, updates, user2, (byte) 28));
                    break;
                }
                break;
            case 28:
                a03 a03Var3 = (a03) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    an.h3(new cr1(a03Var3, editor, (Vector) tLObject, b2));
                    break;
                }
                break;
            default:
                an.h3(new o33((s24) this.b, tLObject, (hh7) this.c, b));
                break;
        }
    }

    public /* synthetic */ jn(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
