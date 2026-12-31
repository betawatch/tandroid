// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk6 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ ss7 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ pk6(yk6 yk6Var, l6c l6cVar, j6c j6cVar, String str, boolean z, String str2, vvd vvdVar) {
        this.e = yk6Var;
        this.f = l6cVar;
        this.g = j6cVar;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = vvdVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        int i;
        int i2;
        int i3;
        boolean[] zArr;
        switch (this.a) {
            case 0:
                yk6 yk6Var = (yk6) this.e;
                l6c l6cVar = (l6c) this.f;
                j6c j6cVar = (j6c) this.g;
                String str = (String) this.b;
                boolean z = this.c;
                String str2 = (String) this.d;
                vvd vvdVar = (vvd) this.h;
                tl6 tl6Var = yk6Var.y0;
                if (tLObject instanceof g8d) {
                    i3 = ((e) tl6Var).currentAccount;
                    hoa n = hoa.n(i3);
                    g8d g8dVar = (g8d) tLObject;
                    int i4 = (l6cVar == null || (l6cVar.flags & 2) == 0) ? (j6cVar == null || (j6cVar.flags & 1) == 0) ? -1 : j6cVar.subscription_id : l6cVar.matched_subscription_id;
                    tq3 tq3Var = Utilities.d;
                    mga mgaVar = new mga((Object) n, i4, (Object) g8dVar, (Object) str, (byte) 6);
                    str = str;
                    tq3Var.b(mgaVar);
                } else if (jxbVar != null) {
                    i = ((e) tl6Var).currentAccount;
                    Utilities.d.b(new lea(hoa.n(i), jxbVar, str, (byte) 9));
                }
                if (!z || jxbVar == null || !"SIM_BIND_STORE_FAILED".equals(jxbVar.text)) {
                    pm.h3(new dk6(yk6Var, jxbVar, vvdVar, (byte) 3));
                    break;
                } else {
                    i2 = ((e) tl6Var).currentAccount;
                    hoa.n(i2).u(null);
                    pm.i3(new t05((Object) yk6Var, (Object) str2, (Object) j6cVar, (Object) l6cVar, (Object) str, (byte) 20), 2000L);
                    break;
                }
                break;
            case 1:
                pm.h3(new eu6((d57) this.e, (String) this.b, this.c, tLObject, (s8d) this.f, (String) this.d, (wi7) this.g, (String) this.h, (byte) 4));
                break;
            default:
                hba hbaVar = (hba) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                waa waaVar = (waa) this.h;
                boolean z2 = this.c;
                if (jxbVar != null && nf4.r(jxbVar.text)) {
                    int c = nf4.c(jxbVar.text);
                    if (arrayList == null) {
                        if (waaVar != null) {
                            if (!((c < 0 || (zArr = waaVar.s) == null || c >= zArr.length) ? waaVar.r : zArr[c])) {
                                if (c < 0) {
                                    waaVar.r = true;
                                } else {
                                    boolean[] zArr2 = waaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[waaVar.x.size()];
                                        waaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                pm.h3(new j75(hbaVar, tLMethod, c, waaVar, arrayList2, z2, (byte) 3));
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
                        hbaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, waaVar, Boolean.valueOf(z2)}, arrayList4);
                        break;
                    }
                }
                pm.h3(new eaa(hbaVar, jxbVar, tLObject, z2, arrayList2, arrayList3, tLMethod));
                break;
        }
    }

    public /* synthetic */ pk6(d57 d57Var, String str, boolean z, s8d s8dVar, String str2, wi7 wi7Var, String str3) {
        this.e = d57Var;
        this.b = str;
        this.c = z;
        this.f = s8dVar;
        this.d = str2;
        this.g = wi7Var;
        this.h = str3;
    }

    public /* synthetic */ pk6(hba hbaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, waa waaVar, boolean z) {
        this.e = hbaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = waaVar;
        this.c = z;
    }
}
