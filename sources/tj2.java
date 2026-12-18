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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tj2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tj2(zj2 zj2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = zj2Var;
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
                zj2 zj2Var = (zj2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                TLRPC.User user = (TLRPC.User) this.f;
                zj2Var.getClass();
                cm.f3(new zma(zj2Var, tL_error, tLObject, iArr, arrayList, z, user));
                break;
            case 1:
                gz2 gz2Var = (gz2) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    gz2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    sr7 messagesStorage = gz2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.b(new q61(messagesStorage, arrayList2, (byte) 22));
                    }
                    Utilities.h.b(new vy2(gz2Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        TLRPC.User user2 = (TLRPC.User) arrayList3.get(i);
                        if (!TextUtils.isEmpty(user2.phone)) {
                            gz2Var.getMessagesStorage().e(user2.phone, "");
                            dz2 dz2Var = (dz2) gz2Var.d0.get(user2.phone);
                            if (dz2Var != null && (indexOf = dz2Var.g.indexOf(user2.phone)) != -1) {
                                dz2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    cm.f3(new gh((Object) gz2Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                cd7 cd7Var = (cd7) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z3 = this.c;
                TLRPC.User user3 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    ep7.s1(cd7Var.k).Z3((TLRPC.TL_updates) tLObject, false);
                }
                cm.f3(new zma(cd7Var, tL_error, tLObject, tL_chatInviteImporter, z3, user3, tL_messages_hideChatJoinRequest));
                break;
            case 3:
                cm.f3(new una(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                noa noaVar = (noa) this.d;
                boolean z4 = this.c;
                ug7 ug7Var = (ug7) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && ug7Var != null) {
                        ug7Var.A2 = true;
                    }
                    noaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    cm.f3(new av1(noaVar, ug7Var));
                    break;
                } else {
                    byte b2 = 2;
                    if (mk4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        bn7 bn7Var = new bn7(noaVar, tL_messages_editMessage, ug7Var, eVar, z4);
                        if (ug7Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                            ArrayList arrayList4 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                            arrayList4.addAll(tL_inputRichMessage.photos);
                            arrayList4.addAll(tL_inputRichMessage.documents);
                            if (!arrayList4.isEmpty()) {
                                int c = mk4.c(str2);
                                if (c < 0 || c >= arrayList4.size()) {
                                    c = 0;
                                }
                                noaVar.getFileRefController().u(new Object[]{arrayList4.get(c), bn7Var}, ug7Var);
                                break;
                            }
                        }
                    }
                    cm.f3(new gka(noaVar, ug7Var, b2));
                    if (eVar != null) {
                        cm.f3(new vna(noaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                        break;
                    }
                }
                break;
            default:
                cm.f3(new zma((mqc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                break;
        }
    }

    public /* synthetic */ tj2(gz2 gz2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = gz2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public /* synthetic */ tj2(cd7 cd7Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = cd7Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public /* synthetic */ tj2(noa noaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, zw1 zw1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = noaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = zw1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ tj2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
