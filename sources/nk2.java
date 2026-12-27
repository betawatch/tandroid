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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nk2(a03 a03Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = a03Var;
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
                tk2 tk2Var = (tk2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                TLRPC.User user = (TLRPC.User) this.f;
                tk2Var.getClass();
                an.h3(new ina(tk2Var, tL_error, tLObject, iArr, arrayList, z, user));
                break;
            case 1:
                a03 a03Var = (a03) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    a03Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    ms7 messagesStorage = a03Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.b(new j71(messagesStorage, arrayList2, (byte) 22));
                    }
                    Utilities.h.b(new pz2(a03Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        TLRPC.User user2 = (TLRPC.User) arrayList3.get(i);
                        if (!TextUtils.isEmpty(user2.phone)) {
                            a03Var.getMessagesStorage().e(user2.phone, "");
                            xz2 xz2Var = (xz2) a03Var.d0.get(user2.phone);
                            if (xz2Var != null && (indexOf = xz2Var.g.indexOf(user2.phone)) != -1) {
                                xz2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    an.h3(new fi((Object) a03Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                ud7 ud7Var = (ud7) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z3 = this.c;
                TLRPC.User user3 = (TLRPC.User) this.f;
                l7d l7dVar = (l7d) this.b;
                if (tL_error == null) {
                    wp7.w1(ud7Var.k).f4((TLRPC.TL_updates) tLObject, false);
                }
                an.h3(new ina(ud7Var, tL_error, tLObject, tL_chatInviteImporter, z3, user3, l7dVar));
                break;
            case 3:
                an.h3(new sna(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                xoa xoaVar = (xoa) this.d;
                boolean z4 = this.c;
                hh7 hh7Var = (hh7) this.e;
                s3d s3dVar = (s3d) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && hh7Var != null) {
                        hh7Var.B2 = true;
                    }
                    xoaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.h3(new qv1(xoaVar, hh7Var));
                    break;
                } else {
                    if (il4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        un7 un7Var = new un7(xoaVar, s3dVar, hh7Var, eVar, z4);
                        if (hh7Var != null && (tL_inputRichMessage = s3dVar.rich_message) != null) {
                            ArrayList arrayList4 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                            arrayList4.addAll(tL_inputRichMessage.photos);
                            arrayList4.addAll(tL_inputRichMessage.documents);
                            if (!arrayList4.isEmpty()) {
                                int c = il4.c(str2);
                                if (c < 0 || c >= arrayList4.size()) {
                                    c = 0;
                                }
                                xoaVar.getFileRefController().u(new Object[]{arrayList4.get(c), un7Var}, hh7Var);
                                break;
                            }
                        }
                    }
                    an.h3(new oma(xoaVar, hh7Var, b));
                    if (eVar != null) {
                        an.h3(new eoa(xoaVar, tL_error, eVar, s3dVar, (byte) 0));
                        break;
                    }
                }
                break;
            case 5:
                Utilities.d.b(new ina((d3b) this.d, tLObject, (TL_account.inputSimStatus) this.e, (sw9) this.b, tL_error, this.c, (String) this.f));
                break;
            default:
                an.h3(new ina((mae) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                break;
        }
    }

    public /* synthetic */ nk2(ud7 ud7Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, l7d l7dVar) {
        this.a = (byte) 2;
        this.d = ud7Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = l7dVar;
    }

    public /* synthetic */ nk2(xoa xoaVar, z8d z8dVar, qx1 qx1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = xoaVar;
        this.e = z8dVar;
        this.b = qx1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ nk2(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = obj3;
        this.c = z;
        this.f = obj4;
    }

    public /* synthetic */ nk2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
