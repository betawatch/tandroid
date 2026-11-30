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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qg2(wg2 wg2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = wg2Var;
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
                wg2 wg2Var = (wg2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                TLRPC.User user = (TLRPC.User) this.f;
                wg2Var.getClass();
                hl.d3(new v9a(wg2Var, tL_error, tLObject, iArr, arrayList, z, user));
                break;
            case 1:
                wv2 wv2Var = (wv2) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    wv2Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    uh7 messagesStorage = wv2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.c(new r41(messagesStorage, arrayList2, (byte) 18));
                    }
                    Utilities.h.c(new kv2(wv2Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        TLRPC.User user2 = (TLRPC.User) arrayList3.get(i);
                        if (!TextUtils.isEmpty(user2.phone)) {
                            wv2Var.getMessagesStorage().e(user2.phone, "");
                            tv2 tv2Var = (tv2) wv2Var.a0.get(user2.phone);
                            if (tv2Var != null && (indexOf = tv2Var.g.indexOf(user2.phone)) != -1) {
                                tv2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    hl.d3(new lg((Object) wv2Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                k37 k37Var = (k37) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z3 = this.c;
                TLRPC.User user3 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    ef7.s1(k37Var.k).Y3((TLRPC.TL_updates) tLObject, false);
                }
                hl.d3(new v9a(k37Var, tL_error, tLObject, tL_chatInviteImporter, z3, user3, tL_messages_hideChatJoinRequest));
                break;
            case 3:
                hl.d3(new qaa(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                kba kbaVar = (kba) this.d;
                boolean z4 = this.c;
                a77 a77Var = (a77) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && a77Var != null) {
                        a77Var.A2 = true;
                    }
                    kbaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new et1(kbaVar, a77Var));
                    break;
                } else {
                    if (zd4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        fd7 fd7Var = new fd7(kbaVar, tL_messages_editMessage, a77Var, eVar, z4);
                        if (a77Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                            ArrayList arrayList4 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                            arrayList4.addAll(tL_inputRichMessage.photos);
                            arrayList4.addAll(tL_inputRichMessage.documents);
                            if (!arrayList4.isEmpty()) {
                                int c = zd4.c(str2);
                                if (c < 0 || c >= arrayList4.size()) {
                                    c = 0;
                                }
                                kbaVar.getFileRefController().u(new Object[]{arrayList4.get(c), fd7Var}, a77Var);
                                break;
                            }
                        }
                    }
                    hl.d3(new fp9(kbaVar, a77Var, (byte) 29));
                    if (eVar != null) {
                        hl.d3(new raa(kbaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                        break;
                    }
                }
                break;
            default:
                hl.d3(new v9a((nbc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                break;
        }
    }

    public /* synthetic */ qg2(wv2 wv2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = wv2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public /* synthetic */ qg2(k37 k37Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = k37Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public /* synthetic */ qg2(kba kbaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, cv1 cv1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = kbaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = cv1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ qg2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
