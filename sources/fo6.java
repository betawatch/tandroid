// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo6 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ ax7 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ fo6(po6 po6Var, jac jacVar, hac hacVar, String str, boolean z, String str2, tmd tmdVar) {
        this.e = po6Var;
        this.f = jacVar;
        this.g = hacVar;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = tmdVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        int i2;
        int i3;
        boolean[] zArr;
        switch (this.a) {
            case 0:
                po6 po6Var = (po6) this.e;
                jac jacVar = (jac) this.f;
                hac hacVar = (hac) this.g;
                String str = (String) this.b;
                boolean z = this.c;
                String str2 = (String) this.d;
                tmd tmdVar = (tmd) this.h;
                kp6 kp6Var = po6Var.y0;
                if (tLObject instanceof y1d) {
                    i3 = ((e) kp6Var).currentAccount;
                    yua n = yua.n(i3);
                    y1d y1dVar = (y1d) tLObject;
                    int i4 = (jacVar == null || (jacVar.flags & 2) == 0) ? (hacVar == null || (hacVar.flags & 1) == 0) ? -1 : hacVar.subscription_id : jacVar.matched_subscription_id;
                    js3 js3Var = Utilities.d;
                    xma xmaVar = new xma((Object) n, i4, (Object) y1dVar, (Object) str, (byte) 6);
                    str = str;
                    js3Var.b(xmaVar);
                } else if (tL_error != null) {
                    i = ((e) kp6Var).currentAccount;
                    Utilities.d.b(new uka(yua.n(i), tL_error, str, (byte) 9));
                }
                if (!z || tL_error == null || !"SIM_BIND_STORE_FAILED".equals(tL_error.text)) {
                    nm.h3(new un6(po6Var, tL_error, tmdVar, (byte) 4));
                    break;
                } else {
                    i2 = ((e) kp6Var).currentAccount;
                    yua.n(i2).u(null);
                    nm.i3(new j35((Object) po6Var, (Object) str2, (Object) hacVar, (Object) jacVar, (Object) str, (byte) 20), 2000L);
                    break;
                }
                break;
            case 1:
                nm.h3(new ay6((d97) this.e, (String) this.b, this.c, tLObject, (k2d) this.f, (String) this.d, (cn7) this.g, (String) this.h, (byte) 4));
                break;
            default:
                oha ohaVar = (oha) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                aha ahaVar = (aha) this.h;
                boolean z2 = this.c;
                if (tL_error != null && rh4.r(tL_error.text)) {
                    int c = rh4.c(tL_error.text);
                    if (arrayList == null) {
                        if (ahaVar != null) {
                            if (!((c < 0 || (zArr = ahaVar.s) == null || c >= zArr.length) ? ahaVar.r : zArr[c])) {
                                if (c < 0) {
                                    ahaVar.r = true;
                                } else {
                                    boolean[] zArr2 = ahaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[ahaVar.x.size()];
                                        ahaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                nm.h3(new da5(ohaVar, tLMethod, c, ahaVar, arrayList2, z2, (byte) 3));
                                break;
                            }
                        }
                    } else {
                        ArrayList arrayList4 = new ArrayList(arrayList);
                        if (c >= 0) {
                            int i5 = 0;
                            while (i5 < arrayList4.size()) {
                                arrayList4.set(i5, c == i5 ? arrayList4.get(i5) : null);
                                i5++;
                            }
                        }
                        ohaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, ahaVar, Boolean.valueOf(z2)}, arrayList4);
                        break;
                    }
                }
                nm.h3(new zfa(ohaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLMethod));
                break;
        }
    }

    public /* synthetic */ fo6(d97 d97Var, String str, boolean z, k2d k2dVar, String str2, cn7 cn7Var, String str3) {
        this.e = d97Var;
        this.b = str;
        this.c = z;
        this.f = k2dVar;
        this.d = str2;
        this.g = cn7Var;
        this.h = str3;
    }

    public /* synthetic */ fo6(oha ohaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, aha ahaVar, boolean z) {
        this.e = ohaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = ahaVar;
        this.c = z;
    }
}
