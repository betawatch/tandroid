// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class li6 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ fq7 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ li6(ui6 ui6Var, v4c v4cVar, t4c t4cVar, String str, boolean z, String str2, awd awdVar) {
        this.e = ui6Var;
        this.f = v4cVar;
        this.g = t4cVar;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = awdVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        int i;
        int i2;
        int i3;
        boolean[] zArr;
        switch (this.a) {
            case 0:
                ui6 ui6Var = (ui6) this.e;
                v4c v4cVar = (v4c) this.f;
                t4c t4cVar = (t4c) this.g;
                String str = (String) this.b;
                boolean z = this.c;
                String str2 = (String) this.d;
                awd awdVar = (awd) this.h;
                pj6 pj6Var = ui6Var.y0;
                if (tLObject instanceof k8d) {
                    i3 = ((e) pj6Var).currentAccount;
                    lja n = lja.n(i3);
                    k8d k8dVar = (k8d) tLObject;
                    int i4 = (v4cVar == null || (v4cVar.flags & 2) == 0) ? (t4cVar == null || (t4cVar.flags & 1) == 0) ? -1 : t4cVar.subscription_id : v4cVar.matched_subscription_id;
                    kp3 kp3Var = Utilities.d;
                    yba ybaVar = new yba((Object) n, i4, (Object) k8dVar, (Object) str, (byte) 6);
                    str = str;
                    kp3Var.b(ybaVar);
                } else if (bvbVar != null) {
                    i = ((e) pj6Var).currentAccount;
                    Utilities.d.b(new y9a(lja.n(i), bvbVar, str, (byte) 9));
                }
                if (!z || bvbVar == null || !"SIM_BIND_STORE_FAILED".equals(bvbVar.text)) {
                    pm.h3(new yh6(ui6Var, bvbVar, awdVar, (byte) 3));
                    break;
                } else {
                    i2 = ((e) pj6Var).currentAccount;
                    lja.n(i2).u(null);
                    pm.i3(new xy4((Object) ui6Var, (Object) str2, (Object) t4cVar, (Object) v4cVar, (Object) str, (byte) 20), 2000L);
                    break;
                }
                break;
            case 1:
                pm.h3(new wr6((u27) this.e, (String) this.b, this.c, tLObject, (w8d) this.f, (String) this.d, (hg7) this.g, (String) this.h, (byte) 4));
                break;
            default:
                u6a u6aVar = (u6a) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                k6a k6aVar = (k6a) this.h;
                boolean z2 = this.c;
                if (bvbVar != null && ud4.r(bvbVar.text)) {
                    int c = ud4.c(bvbVar.text);
                    if (arrayList == null) {
                        if (k6aVar != null) {
                            if (!((c < 0 || (zArr = k6aVar.s) == null || c >= zArr.length) ? k6aVar.r : zArr[c])) {
                                if (c < 0) {
                                    k6aVar.r = true;
                                } else {
                                    boolean[] zArr2 = k6aVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[k6aVar.x.size()];
                                        k6aVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                pm.h3(new n55(u6aVar, tLMethod, c, k6aVar, arrayList2, z2, (byte) 3));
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
                        u6aVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, k6aVar, Boolean.valueOf(z2)}, arrayList4);
                        break;
                    }
                }
                pm.h3(new s5a(u6aVar, bvbVar, tLObject, z2, arrayList2, arrayList3, tLMethod));
                break;
        }
    }

    public /* synthetic */ li6(u27 u27Var, String str, boolean z, w8d w8dVar, String str2, hg7 hg7Var, String str3) {
        this.e = u27Var;
        this.b = str;
        this.c = z;
        this.f = w8dVar;
        this.d = str2;
        this.g = hg7Var;
        this.h = str3;
    }

    public /* synthetic */ li6(u6a u6aVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, k6a k6aVar, boolean z) {
        this.e = u6aVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = k6aVar;
        this.c = z;
    }
}
