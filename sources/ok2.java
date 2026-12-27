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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ok2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ok2(b03 b03Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = b03Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        TL_iv.TL_inputRichMessage tL_inputRichMessage;
        byte b = 1;
        switch (this.a) {
            case 0:
                uk2 uk2Var = (uk2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                TLRPC.User user = (TLRPC.User) this.f;
                uk2Var.getClass();
                an.h3(new hoa(uk2Var, tL_error, tLObject, iArr, arrayList, z, user));
                break;
            case 1:
                b03 b03Var = (b03) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    b03Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    at7 messagesStorage = b03Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.b(new k71(messagesStorage, arrayList2, (byte) 22));
                    }
                    Utilities.h.b(new qz2(b03Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        TLRPC.User user2 = (TLRPC.User) arrayList3.get(i);
                        if (!TextUtils.isEmpty(user2.phone)) {
                            b03Var.getMessagesStorage().e(user2.phone, "");
                            yz2 yz2Var = (yz2) b03Var.d0.get(user2.phone);
                            if (yz2Var != null && (indexOf = yz2Var.g.indexOf(user2.phone)) != -1) {
                                yz2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    an.h3(new fi((Object) b03Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                ie7 ie7Var = (ie7) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z3 = this.c;
                TLRPC.User user3 = (TLRPC.User) this.f;
                v8d v8dVar = (v8d) this.b;
                if (tL_error == null) {
                    kq7.w1(ie7Var.k).f4((TLRPC.TL_updates) tLObject, false);
                }
                an.h3(new hoa(ie7Var, tL_error, tLObject, tL_chatInviteImporter, z3, user3, v8dVar));
                break;
            case 3:
                an.h3(new roa(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                wpa wpaVar = (wpa) this.d;
                boolean z4 = this.c;
                vh7 vh7Var = (vh7) this.e;
                a5d a5dVar = (a5d) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && vh7Var != null) {
                        vh7Var.B2 = true;
                    }
                    wpaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.h3(new rv1(wpaVar, vh7Var));
                    break;
                } else {
                    if (jl4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        io7 io7Var = new io7(wpaVar, a5dVar, vh7Var, eVar, z4);
                        if (vh7Var != null && (tL_inputRichMessage = a5dVar.rich_message) != null) {
                            ArrayList arrayList4 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                            arrayList4.addAll(tL_inputRichMessage.photos);
                            arrayList4.addAll(tL_inputRichMessage.documents);
                            if (!arrayList4.isEmpty()) {
                                int c = jl4.c(str2);
                                if (c < 0 || c >= arrayList4.size()) {
                                    c = 0;
                                }
                                wpaVar.getFileRefController().u(new Object[]{arrayList4.get(c), io7Var}, vh7Var);
                                break;
                            }
                        }
                    }
                    an.h3(new tja((Object) wpaVar, (Object) vh7Var, (byte) 4));
                    if (eVar != null) {
                        an.h3(new dpa(wpaVar, tL_error, eVar, a5dVar, (byte) 0));
                        break;
                    }
                }
                break;
            case 5:
                Utilities.d.b(new hoa((c4b) this.d, tLObject, (TL_account.inputSimStatus) this.e, (rx9) this.b, tL_error, this.c, (String) this.f));
                break;
            default:
                an.h3(new hoa((ybe) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                break;
        }
    }

    public /* synthetic */ ok2(ie7 ie7Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, v8d v8dVar) {
        this.a = (byte) 2;
        this.d = ie7Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = v8dVar;
    }

    public /* synthetic */ ok2(wpa wpaVar, jad jadVar, rx1 rx1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = wpaVar;
        this.e = jadVar;
        this.b = rx1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ ok2(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = obj3;
        this.c = z;
        this.f = obj4;
    }

    public /* synthetic */ ok2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
