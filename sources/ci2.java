// default package

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ci2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ci2(jx2 jx2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = jx2Var;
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
                ii2 ii2Var = (ii2) this.d;
                int[] iArr = (int[]) this.e;
                ArrayList arrayList = (ArrayList) this.b;
                boolean z = this.c;
                k2d k2dVar = (k2d) this.f;
                ii2Var.getClass();
                nm.h3(new zfa(ii2Var, tL_error, tLObject, iArr, arrayList, z, k2dVar));
                break;
            case 1:
                jx2 jx2Var = (jx2) this.d;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                boolean z2 = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    jx2Var.getMessagesController().d4((y1d) tLObject, false);
                    cn7 messagesStorage = jx2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList2.isEmpty()) {
                        messagesStorage.a.b(new i61(messagesStorage, arrayList2, (byte) 21));
                    }
                    Utilities.h.b(new xw2(jx2Var, arrayList3, b));
                    for (int i = 0; i < arrayList3.size(); i++) {
                        k2d k2dVar2 = (k2d) arrayList3.get(i);
                        if (!TextUtils.isEmpty(k2dVar2.phone)) {
                            jx2Var.getMessagesStorage().e(k2dVar2.phone, "");
                            gx2 gx2Var = (gx2) jx2Var.d0.get(k2dVar2.phone);
                            if (gx2Var != null && (indexOf = gx2Var.g.indexOf(k2dVar2.phone)) != -1) {
                                gx2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    nm.h3(new di((Object) jx2Var, (Object) arrayList3, z2, (Object) str, (byte) 14));
                    break;
                }
                break;
            case 2:
                q87 q87Var = (q87) this.d;
                myb mybVar = (myb) this.e;
                boolean z3 = this.c;
                k2d k2dVar3 = (k2d) this.f;
                q3e q3eVar = (q3e) this.b;
                if (tL_error == null) {
                    mk7.w1(q87Var.k).d4((d2d) tLObject, false);
                }
                nm.h3(new zfa(q87Var, tL_error, tLObject, mybVar, z3, k2dVar3, q3eVar));
                break;
            case 3:
                nm.h3(new jga(this.d, (Object) tLObject, this.e, this.b, (Serializable) this.f, this.c, (byte) 0));
                break;
            case 4:
                oha ohaVar = (oha) this.d;
                boolean z4 = this.c;
                dc7 dc7Var = (dc7) this.e;
                xzd xzdVar = (xzd) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z4 && dc7Var != null) {
                        dc7Var.B2 = true;
                    }
                    ohaVar.getMessagesController().d4((y1d) tLObject, false);
                    nm.h3(new du1(ohaVar, dc7Var));
                    break;
                } else {
                    if (rh4.r(tL_error.text)) {
                        String str2 = tL_error.text;
                        li7 li7Var = new li7(ohaVar, xzdVar, dc7Var, eVar, z4);
                        if (dc7Var != null) {
                            u9c u9cVar = xzdVar.rich_message;
                            if (u9cVar instanceof v9c) {
                                v9c v9cVar = (v9c) u9cVar;
                                ArrayList arrayList4 = new ArrayList(v9cVar.documents.size() + v9cVar.photos.size());
                                arrayList4.addAll(v9cVar.photos);
                                arrayList4.addAll(v9cVar.documents);
                                if (!arrayList4.isEmpty()) {
                                    int c = rh4.c(str2);
                                    if (c < 0 || c >= arrayList4.size()) {
                                        c = 0;
                                    }
                                    ohaVar.getFileRefController().u(new Object[]{arrayList4.get(c), li7Var}, dc7Var);
                                    break;
                                }
                            }
                        }
                    }
                    nm.h3(new t8a((Object) ohaVar, (Object) dc7Var, (byte) 6));
                    if (eVar != null) {
                        nm.h3(new wga(ohaVar, tL_error, eVar, xzdVar, (byte) 0));
                        break;
                    }
                }
                break;
            case 5:
                Utilities.d.b(new zfa((yua) this.d, tLObject, (jac) this.e, (fq9) this.b, tL_error, this.c, (String) this.f));
                break;
            default:
                nm.h3(new zfa((i6f) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (k6d) this.f));
                break;
        }
    }

    public /* synthetic */ ci2(q87 q87Var, myb mybVar, boolean z, k2d k2dVar, q3e q3eVar) {
        this.a = (byte) 2;
        this.d = q87Var;
        this.e = mybVar;
        this.c = z;
        this.f = k2dVar;
        this.b = q3eVar;
    }

    public /* synthetic */ ci2(oha ohaVar, e5e e5eVar, yv1 yv1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = ohaVar;
        this.e = e5eVar;
        this.b = yv1Var;
        this.f = str;
        this.c = z;
    }

    public /* synthetic */ ci2(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = obj3;
        this.c = z;
        this.f = obj4;
    }

    public /* synthetic */ ci2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
