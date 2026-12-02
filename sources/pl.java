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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pl(String str, ArrayList arrayList) {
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
        byte b3 = 28;
        byte b4 = 18;
        switch (this.a) {
            case 0:
                rl rlVar = (rl) this.b;
                or7.f(rlVar.e).d(new ql(rlVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                gl.d3(new gv6(this.b, this.c, (Object) tLObject, (byte) 10));
                break;
            case 2:
                gl.d3(new gv6(tLObject, (fg7) this.b, (n7a) this.c));
                break;
            case 3:
                fg7 fg7Var = (fg7) this.b;
                z55 z55Var = (z55) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    fg7Var.j4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_contacts_found.users.size(); i++) {
                        TLRPC.User user = tL_contacts_found.users.get(i);
                        if (!user.self && !rgc.z(user) && !rgc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    gl.d3(new j30(z55Var, arrayList, b));
                    break;
                }
                break;
            case 4:
                gl.d3(new yc7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                gl.d3(new gv6((byte) 26, this.b, this.c, tLObject));
                break;
            case 6:
                gl.d3(new yc7((lt0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                gl.d3(new gv6((byte) 27, this.b, this.c, tLObject));
                break;
            case 8:
                gl.d3(new fv0((d51) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, b2));
                break;
            case 9:
                gl.d3(new yc7((x81) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                bh1 bh1Var = (bh1) this.b;
                hd hdVar = (hd) this.c;
                bh1Var.getClass();
                gl.d3(new fv0(bh1Var, tLObject, hdVar, b4));
                break;
            case 11:
                gl.d3(new fv0((ii1) this.b, tLObject, (dtb) this.c, (byte) 19));
                break;
            case 12:
                gl.d3(new fv0((wj1) this.b, tLObject, (Activity) this.c, (byte) 22));
                break;
            case 13:
                ov1 ov1Var = (ov1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ov1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    gl.d3(new im1(ov1Var, !messages_messages.messages.isEmpty() ? ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset : ((TLRPC.messages_Messages) tLObject2).offset_id_offset, (byte) 4));
                    break;
                }
                break;
            case 14:
                gl.d3(new co1((ov1) this.b, tLObject, (TLRPC.User) this.c, null == true ? 1 : 0));
                break;
            case 15:
                gl.d3(new po1((ov1) this.b, tLObject, tL_error, (vi7) this.c, (byte) 0));
                break;
            case 16:
                ov1 ov1Var2 = (ov1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                ov1Var2.getClass();
                if (tL_error == null) {
                    ov1Var2.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new xj1(ov1Var2, tL_messages_sendScheduledMessages, b));
                    break;
                } else if (tL_error.text != null) {
                    gl.d3(new xj1(ov1Var2, tL_error, (byte) 12));
                    break;
                }
                break;
            case 17:
                gl.d3(new co1((rt1) this.b, tLObject, (z77) this.c, (byte) 5));
                break;
            case 18:
                gl.d3(new sy1((j22) this.b, (y12) this.c, b2));
                break;
            case 19:
                gl.d3(new sy1((j22) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 8));
                break;
            case 20:
                ha2 ha2Var = (ha2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = ha2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    ha2Var.getMessagesStorage().l2(ha2Var.E0, false);
                }
                gl.d3(new ca2(ha2Var, (byte) 2));
                break;
            case 21:
                gl.d3(new sy1((pb2) this.b, (hd[]) this.c, b3));
                break;
            case 22:
                te2 te2Var = (te2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                te2Var.getClass();
                gl.d3(new po1(te2Var, tL_error, tLObject, twoStepVerificationActivity, false, (byte) 9));
                break;
            case 23:
                gl.d3(new co1((pf2) this.b, tLObject, (dtb) this.c, (byte) 21));
                break;
            case 24:
                gl.d3(new kb2((gh2) this.b, (xh7) this.c, (byte) 16));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (ohc) this.c, tLObject, tL_error);
                break;
            case 26:
                pw2 pw2Var = (pw2) this.b;
                hs8 hs8Var = (hs8) this.c;
                if (tL_error == null) {
                    pw2Var.a0.clear();
                    pw2Var.Z.clear();
                    pw2Var.n0 = 0;
                    pw2Var.s = false;
                    pw2Var.e = false;
                    pw2Var.h = false;
                    pw2Var.b = false;
                    pw2Var.r = false;
                    pw2Var.w = "";
                    gl.d3(new kb2(pw2Var, hs8Var, b3));
                    break;
                } else {
                    gl.d3(hs8Var);
                    break;
                }
            case 27:
                pw2 pw2Var2 = (pw2) this.b;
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
                    pw2Var2.getMessagesController().Y3(updates, false);
                    int i3 = 0;
                    while (true) {
                        byte b5 = 29;
                        if (i3 >= updates.users.size()) {
                            gl.d3(new co1(pw2Var2, updates, user2, b5));
                            break;
                        } else {
                            TLRPC.User user3 = updates.users.get(i3);
                            if (user3.id == user2.id) {
                                Utilities.h.c(new kb2(pw2Var2, user3, b5));
                                TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                                tL_contact.user_id = user3.id;
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(tL_contact);
                                pw2Var2.getMessagesStorage().d1(arrayList2, false);
                                if (!TextUtils.isEmpty(user3.phone)) {
                                    pw2.m(0, user3.first_name, user3.last_name);
                                    pw2Var2.getMessagesStorage().e(user3.phone, "");
                                    mw2 mw2Var = (mw2) pw2Var2.a0.get(user3.phone);
                                    if (mw2Var != null && (indexOf = mw2Var.g.indexOf(user3.phone)) != -1) {
                                        mw2Var.h.set(indexOf, 0);
                                    }
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 28:
                pw2 pw2Var3 = (pw2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    gl.d3(new kw2(pw2Var3, editor, (Vector) tLObject, null == true ? 1 : 0));
                    break;
                }
                break;
            default:
                gl.d3(new kw2((dx3) this.b, tLObject, (z77) this.c, b4));
                break;
        }
    }

    public /* synthetic */ pl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
