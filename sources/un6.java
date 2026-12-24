// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_confirmSimBind;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un6 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ tw7 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ un6(fo6 fo6Var, TL_account.inputSimStatus inputsimstatus, TL_account.inputSimInfo inputsiminfo, String str, boolean z, String str2, TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind) {
        this.e = fo6Var;
        this.f = inputsimstatus;
        this.g = inputsiminfo;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = tLMethod_account_confirmSimBind;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        int i2;
        int i3;
        boolean[] zArr;
        byte b = 6;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                fo6 fo6Var = (fo6) this.e;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.f;
                TL_account.inputSimInfo inputsiminfo = (TL_account.inputSimInfo) this.g;
                String str = (String) this.b;
                boolean z = this.c;
                String str2 = (String) this.d;
                TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind = (TLMethod_account_confirmSimBind) this.h;
                cp6 cp6Var = fo6Var.v0;
                if (tLObject instanceof TLRPC.Updates) {
                    i3 = ((e) cp6Var).currentAccount;
                    swa n = swa.n(i3);
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i4 = (inputsimstatus == null || (inputsimstatus.flags & 2) == 0) ? (inputsiminfo == null || (inputsiminfo.flags & 1) == 0) ? -1 : inputsiminfo.subscription_id : inputsimstatus.matched_subscription_id;
                    wr3 wr3Var = Utilities.d;
                    aqa aqaVar = new aqa((Object) n, i4, (Object) updates, (Object) str, (byte) 5);
                    str = str;
                    wr3Var.b(aqaVar);
                } else if (tL_error != null) {
                    i = ((e) cp6Var).currentAccount;
                    Utilities.d.b(new dra(swa.n(i), tL_error, str, b));
                }
                if (!z || tL_error == null || !"SIM_BIND_STORE_FAILED".equals(tL_error.text)) {
                    bm.g3(new vn6(fo6Var, tL_error, tLMethod_account_confirmSimBind, b2));
                    break;
                } else {
                    i2 = ((e) cp6Var).currentAccount;
                    swa.n(i2).u(null);
                    bm.h3(new n25((Object) fo6Var, (Object) str2, (Object) inputsiminfo, (Object) inputsimstatus, (Object) str, (byte) 20), 2000L);
                    break;
                }
                break;
            case 1:
                bm.g3(new vx6((b97) this.e, (String) this.b, this.c, tLObject, (TLRPC.User) this.f, (String) this.d, (en7) this.g, (String) this.h, (byte) 4));
                break;
            default:
                pia piaVar = (pia) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                bia biaVar = (bia) this.h;
                boolean z2 = this.c;
                if (tL_error != null && vg4.r(tL_error.text)) {
                    int c = vg4.c(tL_error.text);
                    if (arrayList == null) {
                        if (biaVar != null) {
                            if (!((c < 0 || (zArr = biaVar.s) == null || c >= zArr.length) ? biaVar.r : zArr[c])) {
                                if (c < 0) {
                                    biaVar.r = true;
                                } else {
                                    boolean[] zArr2 = biaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[biaVar.x.size()];
                                        biaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                bm.g3(new x85(piaVar, tLMethod, c, biaVar, arrayList2, z2, (byte) 3));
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
                        piaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, biaVar, Boolean.valueOf(z2)}, arrayList4);
                        break;
                    }
                }
                bm.g3(new zga(piaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLMethod));
                break;
        }
    }

    public /* synthetic */ un6(b97 b97Var, String str, boolean z, TLRPC.User user, String str2, en7 en7Var, String str3) {
        this.e = b97Var;
        this.b = str;
        this.c = z;
        this.f = user;
        this.d = str2;
        this.g = en7Var;
        this.h = str3;
    }

    public /* synthetic */ un6(pia piaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, bia biaVar, boolean z) {
        this.e = piaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = biaVar;
        this.c = z;
    }
}
