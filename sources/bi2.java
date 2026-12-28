// default package

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class bi2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bi2(hx2 hx2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = hx2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        byte b = 1;
        switch (this.a) {
            case 0:
                hi2 hi2Var = (hi2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                qzc qzcVar = (qzc) this.f;
                hi2Var.getClass();
                nm.h3(new gea(hi2Var, tL_error, tLObject, iArr, arrayList, z, qzcVar));
                break;
            case 1:
                hx2 hx2Var = (hx2) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    hx2Var.getMessagesController().f4((ezc) tLObject, false);
                    xl7 messagesStorage = hx2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.b(new h61(messagesStorage, arrayList2, (byte) 21));
                    }
                    Utilities.h.b(new ww2(hx2Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        qzc qzcVar2 = (qzc) arrayList3.get(i);
                        if (!TextUtils.isEmpty(qzcVar2.phone)) {
                            hx2Var.getMessagesStorage().e(qzcVar2.phone, "");
                            ex2 ex2Var = (ex2) hx2Var.d0.get(qzcVar2.phone);
                            if (ex2Var != null && (indexOf = ex2Var.g.indexOf(qzcVar2.phone)) != -1) {
                                ex2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    nm.h3(new di((Object) hx2Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                k77 k77Var = (k77) this.d;
                ewb ewbVar = (ewb) this.e;
                boolean z3 = this.c;
                qzc qzcVar3 = (qzc) this.f;
                t0e t0eVar = (t0e) this.b;
                if (tL_error == null) {
                    gj7.w1(k77Var.k).f4((jzc) tLObject, false);
                }
                nm.h3(new gea(k77Var, tL_error, tLObject, ewbVar, z3, qzcVar3, t0eVar));
                break;
            case 3:
                nm.h3(new qea(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                vfa vfaVar = (vfa) this.d;
                boolean z4 = this.c;
                xa7 xa7Var = (xa7) this.e;
                cxd cxdVar = (cxd) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && xa7Var != null) {
                        xa7Var.B2 = true;
                    }
                    vfaVar.getMessagesController().f4((ezc) tLObject, false);
                    nm.h3(new cu1(vfaVar, xa7Var));
                    break;
                } else {
                    if (qh4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        gh7 gh7Var = new gh7(vfaVar, cxdVar, xa7Var, eVar, z4);
                        if (xa7Var != null) {
                            d7c d7cVar = cxdVar.rich_message;
                            if (d7cVar instanceof e7c) {
                                e7c e7cVar = (e7c) d7cVar;
                                ArrayList arrayList4 = new ArrayList(e7cVar.documents.size() + e7cVar.photos.size());
                                arrayList4.addAll(e7cVar.photos);
                                arrayList4.addAll(e7cVar.documents);
                                if (!arrayList4.isEmpty()) {
                                    int c = qh4.c(str2);
                                    if (c < 0 || c >= arrayList4.size()) {
                                        c = 0;
                                    }
                                    vfaVar.getFileRefController().u(new Object[]{arrayList4.get(c), gh7Var}, xa7Var);
                                    break;
                                }
                            }
                        }
                    }
                    nm.h3(new mda(vfaVar, xa7Var, b));
                    if (eVar != null) {
                        nm.h3(new dfa(vfaVar, tL_error, eVar, cxdVar, (byte) 0));
                        break;
                    }
                }
                break;
            case 5:
                Utilities.d.b(new gea((eta) this.d, tLObject, (s7c) this.e, (mo9) this.b, tL_error, this.c, (String) this.f));
                break;
            default:
                nm.h3(new gea((q2f) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (q3d) this.f));
                break;
        }
    }

    public /* synthetic */ bi2(k77 k77Var, ewb ewbVar, boolean z, qzc qzcVar, t0e t0eVar) {
        this.a = (byte) 2;
        this.d = k77Var;
        this.e = ewbVar;
        this.c = z;
        this.f = qzcVar;
        this.b = t0eVar;
    }

    public /* synthetic */ bi2(vfa vfaVar, h2e h2eVar, yv1 yv1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = vfaVar;
        this.e = h2eVar;
        this.b = yv1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ bi2(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = obj3;
        this.c = z;
        this.f = obj4;
    }

    public /* synthetic */ bi2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
