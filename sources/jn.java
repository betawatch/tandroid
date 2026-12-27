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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                e38.f(lnVar.e).d(new kn(lnVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                an.h3(new h57(this.b, this.c, (Object) tLObject, (byte) 10));
                break;
            case 2:
                an.h3(new h57(tLObject, (kq7) this.b, (wka) this.c));
                break;
            case 3:
                kq7 kq7Var = (kq7) this.b;
                ee5 ee5Var = (ee5) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    kq7Var.q4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_contacts_found.users.size(); i++) {
                        TLRPC.User user = tL_contacts_found.users.get(i);
                        if (!user.self && !zfe.z(user) && !zfe.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    an.h3(new y20(ee5Var, arrayList, (byte) 14));
                    break;
                }
                break;
            case 4:
                an.h3(new dm7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                an.h3(new h57((byte) 25, this.b, this.c, tLObject));
                break;
            case 6:
                an.h3(new dm7((qv0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                an.h3(new h57((byte) 26, this.b, this.c, tLObject));
                break;
            case 8:
                an.h3(new fy0((l71) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 6));
                break;
            case 9:
                an.h3(new dm7((ib1) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                lj1 lj1Var = (lj1) this.b;
                df dfVar = (df) this.c;
                lj1Var.getClass();
                an.h3(new fy0(lj1Var, tLObject, dfVar, (byte) 16));
                break;
            case 11:
                an.h3(new fy0((sk1) this.b, tLObject, (nrd) this.c, (byte) 18));
                break;
            case 12:
                an.h3(new fy0((jm1) this.b, tLObject, (Activity) this.c, (byte) 21));
                break;
            case 13:
                rx1 rx1Var = (rx1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                rx1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    an.h3(new qo1(rx1Var, !messages_messages.messages.isEmpty() ? ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset : ((TLRPC.messages_Messages) tLObject2).offset_id_offset, (byte) 5));
                    break;
                }
                break;
            case 14:
                an.h3(new fy0((rx1) this.b, tLObject, (TLRPC.User) this.c, (byte) 27));
                break;
            case 15:
                an.h3(new dm7((rx1) this.b, tLObject, tL_error, (at7) this.c, (byte) 29));
                break;
            case 16:
                rx1 rx1Var2 = (rx1) this.b;
                ebd ebdVar = (ebd) this.c;
                rx1Var2.getClass();
                if (tL_error == null) {
                    rx1Var2.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.h3(new xk1(rx1Var2, ebdVar, (byte) 12));
                    break;
                } else if (tL_error.text != null) {
                    an.h3(new xk1(rx1Var2, tL_error, (byte) 13));
                    break;
                }
                break;
            case 17:
                an.h3(new dr1((sv1) this.b, tLObject, (vh7) this.c, (byte) 2));
                break;
            case 18:
                an.h3(new v02((t42) this.b, (i42) this.c, (byte) 8));
                break;
            case 19:
                an.h3(new v02((t42) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 9));
                break;
            case 20:
                cd2 cd2Var = (cd2) this.b;
                sxc sxcVar = (sxc) this.c;
                TLRPC.UserFull userFull = cd2Var.I0;
                if (userFull != null) {
                    userFull.about = sxcVar.about;
                    cd2Var.getMessagesStorage().q2(cd2Var.I0, false);
                }
                an.h3(new vc2(cd2Var, (byte) 1));
                break;
            case 21:
                an.h3(new v02((le2) this.b, (df[]) this.c, b2));
                break;
            case 22:
                uh2 uh2Var = (uh2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                uh2Var.getClass();
                an.h3(new xq1(uh2Var, tL_error, tLObject, twoStepVerificationActivity, (byte) 9));
                break;
            case 23:
                an.h3(new dr1((ri2) this.b, tLObject, (nrd) this.c, (byte) 19));
                break;
            case 24:
                an.h3(new ce2((lk2) this.b, (xr7) this.c, b));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$2((Executor) this.b, (jhe) this.c, tLObject, tL_error);
                break;
            case 26:
                b03 b03Var = (b03) this.b;
                o49 o49Var = (o49) this.c;
                if (tL_error == null) {
                    b03Var.d0.clear();
                    b03Var.c0.clear();
                    b03Var.q0 = 0;
                    b03Var.s = false;
                    b03Var.e = false;
                    b03Var.h = false;
                    b03Var.b = false;
                    b03Var.r = false;
                    b03Var.w = "";
                    an.h3(new ce2(b03Var, o49Var, b2));
                    break;
                } else {
                    an.h3(o49Var);
                    break;
                }
            case 27:
                b03 b03Var2 = (b03) this.b;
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
                    b03Var2.getMessagesController().f4(updates, false);
                    for (int i3 = 0; i3 < updates.users.size(); i3++) {
                        TLRPC.User user3 = updates.users.get(i3);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new sz2((Object) b03Var2, (Object) user3, (byte) (null == true ? 1 : 0)));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            b03Var2.getMessagesStorage().h1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                b03.m(0, user3.first_name, user3.last_name);
                                b03Var2.getMessagesStorage().e(user3.phone, "");
                                yz2 yz2Var = (yz2) b03Var2.d0.get(user3.phone);
                                if (yz2Var != null && (indexOf = yz2Var.g.indexOf(user3.phone)) != -1) {
                                    yz2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    an.h3(new dr1(b03Var2, updates, user2, (byte) 28));
                    break;
                }
                break;
            case 28:
                b03 b03Var3 = (b03) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    an.h3(new dr1(b03Var3, editor, (Vector) tLObject, b2));
                    break;
                }
                break;
            default:
                an.h3(new p33((t24) this.b, tLObject, (vh7) this.c, b));
                break;
        }
    }

    public /* synthetic */ jn(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
