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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class qi2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qi2(wi2 wi2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = wi2Var;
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
                wi2 wi2Var = (wi2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                TLRPC.User user = (TLRPC.User) this.f;
                wi2Var.getClass();
                bm.f3(new zea(wi2Var, tL_error, tLObject, iArr, arrayList, z, user));
                break;
            case 1:
                by2 by2Var = (by2) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    by2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    wl7 messagesStorage = by2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.b(new z51(messagesStorage, arrayList2, (byte) 20));
                    }
                    Utilities.h.b(new rx2(by2Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        TLRPC.User user2 = (TLRPC.User) arrayList3.get(i);
                        if (!TextUtils.isEmpty(user2.phone)) {
                            by2Var.getMessagesStorage().e(user2.phone, "");
                            yx2 yx2Var = (yx2) by2Var.a0.get(user2.phone);
                            if (yx2Var != null && (indexOf = yx2Var.g.indexOf(user2.phone)) != -1) {
                                yx2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    bm.f3(new fh((Object) by2Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                g77 g77Var = (g77) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z3 = this.c;
                TLRPC.User user3 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    ij7.s1(g77Var.k).Z3((TLRPC.TL_updates) tLObject, false);
                }
                bm.f3(new zea(g77Var, tL_error, tLObject, tL_chatInviteImporter, z3, user3, tL_messages_hideChatJoinRequest));
                break;
            case 3:
                bm.f3(new ufa(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                nga ngaVar = (nga) this.d;
                boolean z4 = this.c;
                xa7 xa7Var = (xa7) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && xa7Var != null) {
                        xa7Var.A2 = true;
                    }
                    ngaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new iu1(ngaVar, xa7Var));
                    break;
                } else {
                    if (vg4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        fh7 fh7Var = new fh7(ngaVar, tL_messages_editMessage, xa7Var, eVar, z4);
                        if (xa7Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                            ArrayList arrayList4 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                            arrayList4.addAll(tL_inputRichMessage.photos);
                            arrayList4.addAll(tL_inputRichMessage.documents);
                            if (!arrayList4.isEmpty()) {
                                int c = vg4.c(str2);
                                if (c < 0 || c >= arrayList4.size()) {
                                    c = 0;
                                }
                                ngaVar.getFileRefController().u(new Object[]{arrayList4.get(c), fh7Var}, xa7Var);
                                break;
                            }
                        }
                    }
                    bm.f3(new ty9((Object) ngaVar, (Object) xa7Var, (byte) 18));
                    if (eVar != null) {
                        bm.f3(new vfa(ngaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                        break;
                    }
                }
                break;
            default:
                bm.f3(new zea((mhc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                break;
        }
    }

    public /* synthetic */ qi2(by2 by2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = by2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public /* synthetic */ qi2(g77 g77Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = g77Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public /* synthetic */ qi2(nga ngaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, gw1 gw1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = ngaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = gw1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ qi2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
