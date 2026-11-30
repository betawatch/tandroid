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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        byte b3 = 22;
        byte b4 = 29;
        byte b5 = 19;
        switch (this.a) {
            case 0:
                rl rlVar = (rl) this.b;
                ep7.f(rlVar.e).d(new ql(rlVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                gl.d3(new ht6(this.b, this.c, (Object) tLObject, (byte) 10));
                break;
            case 2:
                gl.d3(new ht6(tLObject, (ce7) this.b, (c5a) this.c));
                break;
            case 3:
                ce7 ce7Var = (ce7) this.b;
                s45 s45Var = (s45) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    ce7Var.j4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_contacts_found.users.size(); i++) {
                        TLRPC.User user = tL_contacts_found.users.get(i);
                        if (!user.self && !cec.z(user) && !cec.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    gl.d3(new z20(s45Var, arrayList, b));
                    break;
                }
                break;
            case 4:
                gl.d3(new va7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                gl.d3(new ht6((byte) 26, this.b, this.c, tLObject));
                break;
            case 6:
                gl.d3(new va7((zs0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                gl.d3(new ht6((byte) 27, this.b, this.c, tLObject));
                break;
            case 8:
                gl.d3(new tu0((s41) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, b2));
                break;
            case 9:
                gl.d3(new va7((l81) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                pg1 pg1Var = (pg1) this.b;
                hd hdVar = (hd) this.c;
                pg1Var.getClass();
                gl.d3(new tu0(pg1Var, tLObject, hdVar, (byte) 18));
                break;
            case 11:
                gl.d3(new tu0((wh1) this.b, tLObject, (oqb) this.c, b5));
                break;
            case 12:
                gl.d3(new tu0((kj1) this.b, tLObject, (Activity) this.c, b3));
                break;
            case 13:
                cv1 cv1Var = (cv1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                cv1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    gl.d3(new wl1(cv1Var, !messages_messages.messages.isEmpty() ? ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset : ((TLRPC.messages_Messages) tLObject2).offset_id_offset, (byte) 4));
                    break;
                }
                break;
            case 14:
                gl.d3(new qn1((cv1) this.b, tLObject, (TLRPC.User) this.c, null == true ? 1 : 0));
                break;
            case 15:
                gl.d3(new co1((cv1) this.b, tLObject, tL_error, (rg7) this.c, (byte) 0));
                break;
            case 16:
                cv1 cv1Var2 = (cv1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                cv1Var2.getClass();
                if (tL_error == null) {
                    cv1Var2.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new lj1(cv1Var2, tL_messages_sendScheduledMessages, b));
                    break;
                } else if (tL_error.text != null) {
                    gl.d3(new lj1(cv1Var2, tL_error, (byte) 12));
                    break;
                }
                break;
            case 17:
                gl.d3(new qn1((ft1) this.b, tLObject, (y57) this.c, (byte) 5));
                break;
            case 18:
                gl.d3(new gy1((s12) this.b, (l12) this.c, b2));
                break;
            case 19:
                gl.d3(new gy1((s12) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 8));
                break;
            case 20:
                m92 m92Var = (m92) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = m92Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    m92Var.getMessagesStorage().l2(m92Var.E0, false);
                }
                gl.d3(new h92(m92Var, (byte) 2));
                break;
            case 21:
                gl.d3(new gy1((ua2) this.b, (hd[]) this.c, b4));
                break;
            case 22:
                yd2 yd2Var = (yd2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                yd2Var.getClass();
                gl.d3(new co1(yd2Var, tL_error, tLObject, twoStepVerificationActivity, false, (byte) 9));
                break;
            case 23:
                gl.d3(new qn1((ve2) this.b, tLObject, (oqb) this.c, b3));
                break;
            case 24:
                gl.d3(new la2((mg2) this.b, (vf7) this.c, (byte) 17));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (zec) this.c, tLObject, tL_error);
                break;
            case 26:
                uv2 uv2Var = (uv2) this.b;
                tp8 tp8Var = (tp8) this.c;
                if (tL_error == null) {
                    uv2Var.a0.clear();
                    uv2Var.Z.clear();
                    uv2Var.n0 = 0;
                    uv2Var.s = false;
                    uv2Var.e = false;
                    uv2Var.h = false;
                    uv2Var.b = false;
                    uv2Var.r = false;
                    uv2Var.w = "";
                    gl.d3(new la2(uv2Var, tp8Var, b4));
                    break;
                } else {
                    gl.d3(tp8Var);
                    break;
                }
            case 27:
                uv2 uv2Var2 = (uv2) this.b;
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
                    uv2Var2.getMessagesController().Y3(updates, false);
                    for (int i3 = 0; i3 < updates.users.size(); i3++) {
                        TLRPC.User user3 = updates.users.get(i3);
                        if (user3.id == user2.id) {
                            Utilities.h.c(new kv2((Object) uv2Var2, (Object) user3, (byte) (null == true ? 1 : 0)));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            uv2Var2.getMessagesStorage().d1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                uv2.m(0, user3.first_name, user3.last_name);
                                uv2Var2.getMessagesStorage().e(user3.phone, "");
                                rv2 rv2Var = (rv2) uv2Var2.a0.get(user3.phone);
                                if (rv2Var != null && (indexOf = rv2Var.g.indexOf(user3.phone)) != -1) {
                                    rv2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    gl.d3(new lv2(uv2Var2, updates, user2, null == true ? 1 : 0));
                    break;
                }
                break;
            case 28:
                uv2 uv2Var3 = (uv2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    gl.d3(new lv2(uv2Var3, editor, (Vector) tLObject, (byte) 1));
                    break;
                }
                break;
            default:
                gl.d3(new lv2((cw3) this.b, tLObject, (y57) this.c, b5));
                break;
        }
    }

    public /* synthetic */ pl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
