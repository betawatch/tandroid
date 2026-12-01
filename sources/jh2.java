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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ jh2(oh2 oh2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = oh2Var;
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
                oh2 oh2Var = (oh2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                TLRPC.User user = (TLRPC.User) this.f;
                oh2Var.getClass();
                gl.d3(new yaa(oh2Var, tL_error, tLObject, iArr, arrayList, z, user));
                break;
            case 1:
                pw2 pw2Var = (pw2) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    pw2Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    vi7 messagesStorage = pw2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.c(new c51(messagesStorage, arrayList2, (byte) 18));
                    }
                    Utilities.h.c(new dw2(pw2Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        TLRPC.User user2 = (TLRPC.User) arrayList3.get(i);
                        if (!TextUtils.isEmpty(user2.phone)) {
                            pw2Var.getMessagesStorage().e(user2.phone, "");
                            mw2 mw2Var = (mw2) pw2Var.a0.get(user2.phone);
                            if (mw2Var != null && (indexOf = mw2Var.g.indexOf(user2.phone)) != -1) {
                                mw2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    gl.d3(new kg((Object) pw2Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                j47 j47Var = (j47) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z3 = this.c;
                TLRPC.User user3 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    fg7.s1(j47Var.k).Y3((TLRPC.TL_updates) tLObject, false);
                }
                gl.d3(new yaa(j47Var, tL_error, tLObject, tL_chatInviteImporter, z3, user3, tL_messages_hideChatJoinRequest));
                break;
            case 3:
                gl.d3(new tba(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                nca ncaVar = (nca) this.d;
                boolean z4 = this.c;
                a87 a87Var = (a87) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && a87Var != null) {
                        a87Var.A2 = true;
                    }
                    ncaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new qt1(ncaVar, a87Var));
                    break;
                } else {
                    if (ve4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        ge7 ge7Var = new ge7(ncaVar, tL_messages_editMessage, a87Var, eVar, z4);
                        if (a87Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                            ArrayList arrayList4 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                            arrayList4.addAll(tL_inputRichMessage.photos);
                            arrayList4.addAll(tL_inputRichMessage.documents);
                            if (!arrayList4.isEmpty()) {
                                int c = ve4.c(str2);
                                if (c < 0 || c >= arrayList4.size()) {
                                    c = 0;
                                }
                                ncaVar.getFileRefController().u(new Object[]{arrayList4.get(c), ge7Var}, a87Var);
                                break;
                            }
                        }
                    }
                    gl.d3(new iq9(ncaVar, a87Var, (byte) 29));
                    if (eVar != null) {
                        gl.d3(new uba(ncaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                        break;
                    }
                }
                break;
            default:
                gl.d3(new yaa((scc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                break;
        }
    }

    public /* synthetic */ jh2(pw2 pw2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = pw2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public /* synthetic */ jh2(j47 j47Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = j47Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public /* synthetic */ jh2(nca ncaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, ov1 ov1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = ncaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = ov1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ jh2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
