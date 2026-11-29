// default package

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mh2(sh2 sh2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = sh2Var;
        this.e = iArr;
        this.b = arrayList;
        this.c = z;
        this.f = user;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        TL_iv.TL_inputRichMessage tL_inputRichMessage;
        byte b = 1;
        switch (this.a) {
            case 0:
                sh2 sh2Var = (sh2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                TLRPC.User user = (TLRPC.User) this.f;
                sh2Var.getClass();
                hm.c3(new v8a(sh2Var, tL_error, tLObject, iArr, arrayList, z, user));
                break;
            case 1:
                rw2 rw2Var = (rw2) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    rw2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    nh7 messagesStorage = rw2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.c(new q51(messagesStorage, arrayList2, (byte) 18));
                    }
                    Utilities.h.c(new fw2(rw2Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        TLRPC.User user2 = (TLRPC.User) arrayList3.get(i);
                        if (!TextUtils.isEmpty(user2.phone)) {
                            rw2Var.getMessagesStorage().e(user2.phone, "");
                            ow2 ow2Var = (ow2) rw2Var.a0.get(user2.phone);
                            if (ow2Var != null && (indexOf = ow2Var.g.indexOf(user2.phone)) != -1) {
                                ow2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    hm.c3(new lh((Object) rw2Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                c37 c37Var = (c37) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z3 = this.c;
                TLRPC.User user3 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    ye7.t1(c37Var.k).Z3((TLRPC.TL_updates) tLObject, false);
                }
                hm.c3(new v8a(c37Var, tL_error, tLObject, tL_chatInviteImporter, z3, user3, tL_messages_hideChatJoinRequest));
                break;
            case 3:
                hm.c3(new q9a(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                jaa jaaVar = (jaa) this.d;
                boolean z4 = this.c;
                s67 s67Var = (s67) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && s67Var != null) {
                        s67Var.A2 = true;
                    }
                    jaaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new bu1(jaaVar, s67Var));
                    break;
                } else {
                    if (ae4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        zc7 zc7Var = new zc7(jaaVar, tL_messages_editMessage, s67Var, eVar, z4);
                        if (s67Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                            ArrayList arrayList4 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                            arrayList4.addAll(tL_inputRichMessage.photos);
                            arrayList4.addAll(tL_inputRichMessage.documents);
                            if (!arrayList4.isEmpty()) {
                                int c = ae4.c(str2);
                                if (c < 0 || c >= arrayList4.size()) {
                                    c = 0;
                                }
                                jaaVar.getFileRefController().u(new Object[]{arrayList4.get(c), zc7Var}, s67Var);
                                break;
                            }
                        }
                    }
                    hm.c3(new op9(jaaVar, s67Var, (byte) 26));
                    if (eVar != null) {
                        hm.c3(new r9a(jaaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                        break;
                    }
                }
                break;
            default:
                hm.c3(new v8a((rac) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                break;
        }
    }

    public /* synthetic */ mh2(rw2 rw2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = rw2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public /* synthetic */ mh2(c37 c37Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = c37Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public /* synthetic */ mh2(jaa jaaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, zv1 zv1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = jaaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = zv1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ mh2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
