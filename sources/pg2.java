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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pg2(vg2 vg2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = vg2Var;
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
                vg2 vg2Var = (vg2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                TLRPC.User user = (TLRPC.User) this.f;
                vg2Var.getClass();
                gl.d3(new o8a(vg2Var, tL_error, tLObject, iArr, arrayList, z, user));
                break;
            case 1:
                uv2 uv2Var = (uv2) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    uv2Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    rg7 messagesStorage = uv2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.c(new r41(messagesStorage, arrayList2, (byte) 18));
                    }
                    Utilities.h.c(new iv2(uv2Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        TLRPC.User user2 = (TLRPC.User) arrayList3.get(i);
                        if (!TextUtils.isEmpty(user2.phone)) {
                            uv2Var.getMessagesStorage().e(user2.phone, "");
                            rv2 rv2Var = (rv2) uv2Var.a0.get(user2.phone);
                            if (rv2Var != null && (indexOf = rv2Var.g.indexOf(user2.phone)) != -1) {
                                rv2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    gl.d3(new kg((Object) uv2Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                i27 i27Var = (i27) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z3 = this.c;
                TLRPC.User user3 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    ce7.s1(i27Var.k).Y3((TLRPC.TL_updates) tLObject, false);
                }
                gl.d3(new o8a(i27Var, tL_error, tLObject, tL_chatInviteImporter, z3, user3, tL_messages_hideChatJoinRequest));
                break;
            case 3:
                gl.d3(new k9a(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                eaa eaaVar = (eaa) this.d;
                boolean z4 = this.c;
                y57 y57Var = (y57) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && y57Var != null) {
                        y57Var.A2 = true;
                    }
                    eaaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new et1(eaaVar, y57Var));
                    break;
                } else {
                    if (td4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        dc7 dc7Var = new dc7(eaaVar, tL_messages_editMessage, y57Var, eVar, z4);
                        if (y57Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                            ArrayList arrayList4 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                            arrayList4.addAll(tL_inputRichMessage.photos);
                            arrayList4.addAll(tL_inputRichMessage.documents);
                            if (!arrayList4.isEmpty()) {
                                int c = td4.c(str2);
                                if (c < 0 || c >= arrayList4.size()) {
                                    c = 0;
                                }
                                eaaVar.getFileRefController().u(new Object[]{arrayList4.get(c), dc7Var}, y57Var);
                                break;
                            }
                        }
                    }
                    gl.d3(new ep9(eaaVar, y57Var, (byte) 28));
                    if (eVar != null) {
                        gl.d3(new l9a(eaaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                        break;
                    }
                }
                break;
            default:
                gl.d3(new o8a((gac) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                break;
        }
    }

    public /* synthetic */ pg2(uv2 uv2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = uv2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public /* synthetic */ pg2(i27 i27Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = i27Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public /* synthetic */ pg2(eaa eaaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, cv1 cv1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = eaaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = cv1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ pg2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
