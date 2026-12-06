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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dm(String str, ArrayList arrayList) {
        this.a = (byte) 4;
        this.c = arrayList;
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        byte b = 11;
        byte b2 = 5;
        byte b3 = 7;
        byte b4 = 2;
        byte b5 = 28;
        byte b6 = 18;
        switch (this.a) {
            case 0:
                fm fmVar = (fm) this.b;
                yt7.f(fmVar.e).d(new em(fmVar, (ArrayList) this.c, tLObject, null == true ? 1 : 0));
                break;
            case 1:
                ul.e3(new rw6(this.b, this.c, (Object) tLObject, (byte) 10));
                break;
            case 2:
                ul.e3(new rw6(tLObject, (qh7) this.b, (u9a) this.c));
                break;
            case 3:
                qh7 qh7Var = (qh7) this.b;
                j75 j75Var = (j75) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    qh7Var.k4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_contacts_found.users.size(); i++) {
                        TLRPC.User user = tL_contacts_found.users.get(i);
                        if (!user.self && !ijc.z(user) && !ijc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    ul.e3(new c40(j75Var, arrayList, b));
                    break;
                }
                break;
            case 4:
                ul.e3(new ie7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                break;
            case 5:
                ul.e3(new rw6(this.b, tLObject, this.c, (byte) 26));
                break;
            case 6:
                ul.e3(new ie7((du0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                break;
            case 7:
                ul.e3(new rw6(this.b, tLObject, this.c, (byte) 27));
                break;
            case 8:
                ul.e3(new xv0((v51) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, b3));
                break;
            case 9:
                ul.e3(new ie7((p91) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                break;
            case 10:
                uh1 uh1Var = (uh1) this.b;
                wd wdVar = (wd) this.c;
                uh1Var.getClass();
                ul.e3(new xv0(uh1Var, tLObject, wdVar, b6));
                break;
            case 11:
                ul.e3(new xv0((bj1) this.b, tLObject, (rvb) this.c, (byte) 19));
                break;
            case 12:
                ul.e3(new xv0((pk1) this.b, tLObject, (Activity) this.c, (byte) 22));
                break;
            case 13:
                gw1 gw1Var = (gw1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                gw1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ul.e3(new cn1(gw1Var, !messages_messages.messages.isEmpty() ? ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset : ((TLRPC.messages_Messages) tLObject2).offset_id_offset, b2));
                    break;
                }
                break;
            case 14:
                ul.e3(new to1((gw1) this.b, tLObject, (TLRPC.User) this.c, b4));
                break;
            case 15:
                gw1 gw1Var2 = (gw1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                gw1Var2.getClass();
                if (tL_error == null) {
                    gw1Var2.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new qk1(gw1Var2, tL_messages_sendScheduledMessages, b));
                    break;
                } else if (tL_error.text != null) {
                    ul.e3(new qk1(gw1Var2, tL_error, (byte) 12));
                    break;
                }
                break;
            case 16:
                ul.e3(new jp1((gw1) this.b, tLObject, tL_error, (gk7) this.c, (byte) 0));
                break;
            case 17:
                ul.e3(new to1((ju1) this.b, tLObject, (k97) this.c, b2));
                break;
            case 18:
                ul.e3(new kz1((b32) this.b, (q22) this.c, b3));
                break;
            case 19:
                ul.e3(new kz1((b32) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 8));
                break;
            case 20:
                za2 za2Var = (za2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = za2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    za2Var.getMessagesStorage().m2(za2Var.E0, false);
                }
                ul.e3(new ua2(za2Var, b4));
                break;
            case 21:
                ul.e3(new kz1((hc2) this.b, (wd[]) this.c, b5));
                break;
            case 22:
                lf2 lf2Var = (lf2) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.c;
                lf2Var.getClass();
                ul.e3(new jp1(lf2Var, tL_error, tLObject, twoStepVerificationActivity, false, (byte) 9));
                break;
            case 23:
                ul.e3(new to1((hg2) this.b, tLObject, (rvb) this.c, (byte) 21));
                break;
            case 24:
                ul.e3(new cc2((yh2) this.b, (ej7) this.c, (byte) 16));
                break;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (fkc) this.c, tLObject, tL_error);
                break;
            case 26:
                nx2 nx2Var = (nx2) this.b;
                mu8 mu8Var = (mu8) this.c;
                if (tL_error == null) {
                    nx2Var.a0.clear();
                    nx2Var.Z.clear();
                    nx2Var.n0 = 0;
                    nx2Var.s = false;
                    nx2Var.e = false;
                    nx2Var.h = false;
                    nx2Var.b = false;
                    nx2Var.r = false;
                    nx2Var.w = "";
                    ul.e3(new cc2(nx2Var, mu8Var, b5));
                    break;
                } else {
                    ul.e3(mu8Var);
                    break;
                }
            case 27:
                nx2 nx2Var2 = (nx2) this.b;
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
                    nx2Var2.getMessagesController().Z3(updates, false);
                    int i3 = 0;
                    while (true) {
                        byte b7 = 29;
                        if (i3 >= updates.users.size()) {
                            ul.e3(new to1(nx2Var2, updates, user2, b7));
                            break;
                        } else {
                            TLRPC.User user3 = updates.users.get(i3);
                            if (user3.id == user2.id) {
                                Utilities.h.b(new cc2(nx2Var2, user3, b7));
                                TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                                tL_contact.user_id = user3.id;
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(tL_contact);
                                nx2Var2.getMessagesStorage().e1(arrayList2, false);
                                if (!TextUtils.isEmpty(user3.phone)) {
                                    nx2.m(0, user3.first_name, user3.last_name);
                                    nx2Var2.getMessagesStorage().e(user3.phone, "");
                                    kx2 kx2Var = (kx2) nx2Var2.a0.get(user3.phone);
                                    if (kx2Var != null && (indexOf = kx2Var.g.indexOf(user3.phone)) != -1) {
                                        kx2Var.h.set(indexOf, 0);
                                    }
                                }
                            }
                            i3++;
                        }
                    }
                }
                break;
            case 28:
                nx2 nx2Var3 = (nx2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    ul.e3(new ix2(nx2Var3, editor, (Vector) tLObject, null == true ? 1 : 0));
                    break;
                }
                break;
            default:
                ul.e3(new ix2((cy3) this.b, tLObject, (k97) this.c, b6));
                break;
        }
    }

    public /* synthetic */ dm(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
