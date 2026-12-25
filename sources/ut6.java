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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut6 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ r28 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ut6(fu6 fu6Var, TL_account.inputSimStatus inputsimstatus, TL_account.inputSimInfo inputsiminfo, String str, boolean z, String str2, TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind) {
        this.e = fu6Var;
        this.f = inputsimstatus;
        this.g = inputsiminfo;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = tLMethod_account_confirmSimBind;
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
                fu6 fu6Var = (fu6) this.e;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.f;
                TL_account.inputSimInfo inputsiminfo = (TL_account.inputSimInfo) this.g;
                String str2 = (String) this.b;
                boolean z = this.c;
                String str3 = (String) this.d;
                TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind = (TLMethod_account_confirmSimBind) this.h;
                bv6 bv6Var = fu6Var.y0;
                if (tLObject instanceof TLRPC.Updates) {
                    i3 = ((e) bv6Var).currentAccount;
                    k3b n = k3b.n(i3);
                    str = str2;
                    Utilities.d.b(new qwa((Object) n, (inputsimstatus == null || (inputsimstatus.flags & 2) == 0) ? (inputsiminfo == null || (inputsiminfo.flags & 1) == 0) ? -1 : inputsiminfo.subscription_id : inputsimstatus.matched_subscription_id, tLObject, (Object) str2, (byte) 5));
                } else {
                    str = str2;
                    if (tL_error != null) {
                        i = ((e) bv6Var).currentAccount;
                        Utilities.d.b(new pxa((Object) k3b.n(i), (Object) tL_error, str, (byte) 7));
                    }
                }
                if (!z || tL_error == null || !"SIM_BIND_STORE_FAILED".equals(tL_error.text)) {
                    cn.g3(new vt6((Object) fu6Var, (Object) tL_error, (Object) tLMethod_account_confirmSimBind, b));
                    break;
                } else {
                    i2 = ((e) bv6Var).currentAccount;
                    k3b.n(i2).u(null);
                    cn.h3(new m75((Object) fu6Var, (Object) str3, (Object) inputsiminfo, (Object) inputsimstatus, (Object) str, (byte) 20), 2000L);
                    break;
                }
                break;
            case 1:
                cn.g3(new j37((ne7) this.e, (String) this.b, this.c, tLObject, (TLRPC.User) this.f, (String) this.d, (qs7) this.g, (String) this.h, (byte) 4));
                break;
            default:
                epa epaVar = (epa) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                qoa qoaVar = (qoa) this.h;
                boolean z2 = this.c;
                if (tL_error != null && ol4.r(tL_error.text)) {
                    int c = ol4.c(tL_error.text);
                    if (arrayList == null) {
                        if (qoaVar != null) {
                            if (!((c < 0 || (zArr = qoaVar.s) == null || c >= zArr.length) ? qoaVar.r : zArr[c])) {
                                if (c < 0) {
                                    qoaVar.r = true;
                                } else {
                                    boolean[] zArr2 = qoaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[qoaVar.x.size()];
                                        qoaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                cn.g3(new ie5(epaVar, tLMethod, c, qoaVar, arrayList2, z2, (byte) 3));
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
                        epaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, qoaVar, Boolean.valueOf(z2)}, arrayList4);
                        break;
                    }
                }
                cn.g3(new pna(epaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLMethod));
                break;
        }
    }

    public /* synthetic */ ut6(ne7 ne7Var, String str, boolean z, TLRPC.User user, String str2, qs7 qs7Var, String str3) {
        this.e = ne7Var;
        this.b = str;
        this.c = z;
        this.f = user;
        this.d = str2;
        this.g = qs7Var;
        this.h = str3;
    }

    public /* synthetic */ ut6(epa epaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, qoa qoaVar, boolean z) {
        this.e = epaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = qoaVar;
        this.c = z;
    }
}
