// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot6 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ m28 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ot6(au6 au6Var, TL_account.inputSimStatus inputsimstatus, TL_account.inputSimInfo inputsiminfo, String str, boolean z, String str2, gqc gqcVar) {
        this.e = au6Var;
        this.f = inputsimstatus;
        this.g = inputsiminfo;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = gqcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        int i;
        int i2;
        int i3;
        boolean[] zArr;
        byte b = 2;
        switch (this.a) {
            case 0:
                au6 au6Var = (au6) this.e;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.f;
                TL_account.inputSimInfo inputsiminfo = (TL_account.inputSimInfo) this.g;
                String str2 = (String) this.b;
                boolean z = this.c;
                String str3 = (String) this.d;
                gqc gqcVar = (gqc) this.h;
                vu6 vu6Var = au6Var.y0;
                if (tLObject instanceof TLRPC.Updates) {
                    i3 = ((e) vu6Var).currentAccount;
                    d3b n = d3b.n(i3);
                    str = str2;
                    Utilities.d.b(new iwa((Object) n, (inputsimstatus == null || (inputsimstatus.flags & 2) == 0) ? (inputsiminfo == null || (inputsiminfo.flags & 1) == 0) ? -1 : inputsiminfo.subscription_id : inputsimstatus.matched_subscription_id, tLObject, (Object) str2, (byte) 5));
                } else {
                    str = str2;
                    if (tL_error != null) {
                        i = ((e) vu6Var).currentAccount;
                        Utilities.d.b(new hxa((Object) d3b.n(i), (Object) tL_error, str, (byte) 7));
                    }
                }
                if (!z || tL_error == null || !"SIM_BIND_STORE_FAILED".equals(tL_error.text)) {
                    an.h3(new pt6((Object) au6Var, (Object) tL_error, (Object) gqcVar, b));
                    break;
                } else {
                    i2 = ((e) vu6Var).currentAccount;
                    d3b.n(i2).u(null);
                    an.i3(new i75((Object) au6Var, (Object) str3, (Object) inputsiminfo, (Object) inputsimstatus, (Object) str, (byte) 20), 2000L);
                    break;
                }
                break;
            case 1:
                an.h3(new c37((ge7) this.e, (String) this.b, this.c, tLObject, (TLRPC.User) this.f, (String) this.d, (ms7) this.g, (String) this.h, (byte) 4));
                break;
            default:
                xoa xoaVar = (xoa) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                joa joaVar = (joa) this.h;
                boolean z2 = this.c;
                if (tL_error != null && il4.r(tL_error.text)) {
                    int c = il4.c(tL_error.text);
                    if (arrayList == null) {
                        if (joaVar != null) {
                            if (!((c < 0 || (zArr = joaVar.s) == null || c >= zArr.length) ? joaVar.r : zArr[c])) {
                                if (c < 0) {
                                    joaVar.r = true;
                                } else {
                                    boolean[] zArr2 = joaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[joaVar.x.size()];
                                        joaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                an.h3(new ee5(xoaVar, tLMethod, c, joaVar, arrayList2, z2, (byte) 3));
                                break;
                            }
                        }
                    } else {
                        ArrayList arrayList4 = new ArrayList(arrayList);
                        if (c >= 0) {
                            int i4 = 0;
                            while (i4 < arrayList4.size()) {
                                arrayList4.set(i4, c == i4 ? arrayList4.get(i4) : null);
                                i4++;
                            }
                        }
                        xoaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, joaVar, Boolean.valueOf(z2)}, arrayList4);
                        break;
                    }
                }
                an.h3(new ina(xoaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLMethod));
                break;
        }
    }

    public /* synthetic */ ot6(ge7 ge7Var, String str, boolean z, TLRPC.User user, String str2, ms7 ms7Var, String str3) {
        this.e = ge7Var;
        this.b = str;
        this.c = z;
        this.f = user;
        this.d = str2;
        this.g = ms7Var;
        this.h = str3;
    }

    public /* synthetic */ ot6(xoa xoaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, joa joaVar, boolean z) {
        this.e = xoaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = joaVar;
        this.c = z;
    }
}
