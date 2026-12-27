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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt6 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ a38 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ qt6(cu6 cu6Var, TL_account.inputSimStatus inputsimstatus, TL_account.inputSimInfo inputsiminfo, String str, boolean z, String str2, orc orcVar) {
        this.e = cu6Var;
        this.f = inputsimstatus;
        this.g = inputsiminfo;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = orcVar;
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
                cu6 cu6Var = (cu6) this.e;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.f;
                TL_account.inputSimInfo inputsiminfo = (TL_account.inputSimInfo) this.g;
                String str2 = (String) this.b;
                boolean z = this.c;
                String str3 = (String) this.d;
                orc orcVar = (orc) this.h;
                xu6 xu6Var = cu6Var.y0;
                if (tLObject instanceof TLRPC.Updates) {
                    i3 = ((e) xu6Var).currentAccount;
                    c4b n = c4b.n(i3);
                    str = str2;
                    Utilities.d.b(new ixa((Object) n, (inputsimstatus == null || (inputsimstatus.flags & 2) == 0) ? (inputsiminfo == null || (inputsiminfo.flags & 1) == 0) ? -1 : inputsiminfo.subscription_id : inputsimstatus.matched_subscription_id, tLObject, (Object) str2, (byte) 5));
                } else {
                    str = str2;
                    if (tL_error != null) {
                        i = ((e) xu6Var).currentAccount;
                        Utilities.d.b(new kta((byte) 8, (Object) c4b.n(i), (Object) tL_error, str));
                    }
                }
                if (!z || tL_error == null || !"SIM_BIND_STORE_FAILED".equals(tL_error.text)) {
                    an.h3(new rt6(cu6Var, tL_error, orcVar, b));
                    break;
                } else {
                    i2 = ((e) xu6Var).currentAccount;
                    c4b.n(i2).u(null);
                    an.i3(new j75((Object) cu6Var, (Object) str3, (Object) inputsiminfo, (Object) inputsimstatus, (Object) str, (byte) 20), 2000L);
                    break;
                }
                break;
            case 1:
                an.h3(new q37((ue7) this.e, (String) this.b, this.c, tLObject, (TLRPC.User) this.f, (String) this.d, (at7) this.g, (String) this.h, (byte) 4));
                break;
            default:
                wpa wpaVar = (wpa) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                ipa ipaVar = (ipa) this.h;
                boolean z2 = this.c;
                if (tL_error != null && jl4.r(tL_error.text)) {
                    int c = jl4.c(tL_error.text);
                    if (arrayList == null) {
                        if (ipaVar != null) {
                            if (!((c < 0 || (zArr = ipaVar.s) == null || c >= zArr.length) ? ipaVar.r : zArr[c])) {
                                if (c < 0) {
                                    ipaVar.r = true;
                                } else {
                                    boolean[] zArr2 = ipaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[ipaVar.x.size()];
                                        ipaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                an.h3(new fe5(wpaVar, tLMethod, c, ipaVar, arrayList2, z2, (byte) 3));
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
                        wpaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, ipaVar, Boolean.valueOf(z2)}, arrayList4);
                        break;
                    }
                }
                an.h3(new hoa(wpaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLMethod));
                break;
        }
    }

    public /* synthetic */ qt6(ue7 ue7Var, String str, boolean z, TLRPC.User user, String str2, at7 at7Var, String str3) {
        this.e = ue7Var;
        this.b = str;
        this.c = z;
        this.f = user;
        this.d = str2;
        this.g = at7Var;
        this.h = str3;
    }

    public /* synthetic */ qt6(wpa wpaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, ipa ipaVar, boolean z) {
        this.e = wpaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = ipaVar;
        this.c = z;
    }
}
