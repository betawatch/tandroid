// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn6 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ uv7 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ jn6(un6 un6Var, s7c s7cVar, q7c q7cVar, String str, boolean z, String str2, yjd yjdVar) {
        this.e = un6Var;
        this.f = s7cVar;
        this.g = q7cVar;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.h = yjdVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        int i2;
        int i3;
        boolean[] zArr;
        switch (this.a) {
            case 0:
                un6 un6Var = (un6) this.e;
                s7c s7cVar = (s7c) this.f;
                q7c q7cVar = (q7c) this.g;
                String str = (String) this.b;
                boolean z = this.c;
                String str2 = (String) this.d;
                yjd yjdVar = (yjd) this.h;
                po6 po6Var = un6Var.y0;
                if (tLObject instanceof ezc) {
                    i3 = ((e) po6Var).currentAccount;
                    eta n = eta.n(i3);
                    ezc ezcVar = (ezc) tLObject;
                    int i4 = (s7cVar == null || (s7cVar.flags & 2) == 0) ? (q7cVar == null || (q7cVar.flags & 1) == 0) ? -1 : q7cVar.subscription_id : s7cVar.matched_subscription_id;
                    is3 is3Var = Utilities.d;
                    yma ymaVar = new yma((Object) n, i4, (Object) ezcVar, (Object) str, (byte) 5);
                    str = str;
                    is3Var.b(ymaVar);
                } else if (tL_error != null) {
                    i = ((e) po6Var).currentAccount;
                    Utilities.d.b(new xna((byte) 7, eta.n(i), tL_error, str));
                }
                if (!z || tL_error == null || !"SIM_BIND_STORE_FAILED".equals(tL_error.text)) {
                    nm.h3(new in6((Object) un6Var, (Object) tL_error, (Object) yjdVar, (byte) 3));
                    break;
                } else {
                    i2 = ((e) po6Var).currentAccount;
                    eta.n(i2).u(null);
                    nm.i3(new i35((Object) un6Var, (Object) str2, (Object) q7cVar, (Object) s7cVar, (Object) str, (byte) 20), 2000L);
                    break;
                }
                break;
            case 1:
                nm.h3(new uw6((x77) this.e, (String) this.b, this.c, tLObject, (qzc) this.f, (String) this.d, (xl7) this.g, (String) this.h, (byte) 4));
                break;
            default:
                vfa vfaVar = (vfa) this.e;
                ArrayList arrayList = (ArrayList) this.f;
                TLMethod tLMethod = (TLMethod) this.g;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                hfa hfaVar = (hfa) this.h;
                boolean z2 = this.c;
                if (tL_error != null && qh4.r(tL_error.text)) {
                    int c = qh4.c(tL_error.text);
                    if (arrayList == null) {
                        if (hfaVar != null) {
                            if (!((c < 0 || (zArr = hfaVar.s) == null || c >= zArr.length) ? hfaVar.r : zArr[c])) {
                                if (c < 0) {
                                    hfaVar.r = true;
                                } else {
                                    boolean[] zArr2 = hfaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[hfaVar.x.size()];
                                        hfaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                nm.h3(new ca5(vfaVar, tLMethod, c, hfaVar, arrayList2, z2, (byte) 3));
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
                        vfaVar.getFileRefController().u(new Object[]{tLMethod, arrayList2, arrayList3, arrayList4, hfaVar, Boolean.valueOf(z2)}, arrayList4);
                        break;
                    }
                }
                nm.h3(new gea(vfaVar, tL_error, tLObject, z2, arrayList2, arrayList3, tLMethod));
                break;
        }
    }

    public /* synthetic */ jn6(x77 x77Var, String str, boolean z, qzc qzcVar, String str2, xl7 xl7Var, String str3) {
        this.e = x77Var;
        this.b = str;
        this.c = z;
        this.f = qzcVar;
        this.d = str2;
        this.g = xl7Var;
        this.h = str3;
    }

    public /* synthetic */ jn6(vfa vfaVar, ArrayList arrayList, TLMethod tLMethod, ArrayList arrayList2, ArrayList arrayList3, hfa hfaVar, boolean z) {
        this.e = vfaVar;
        this.f = arrayList;
        this.g = tLMethod;
        this.b = arrayList2;
        this.d = arrayList3;
        this.h = hfaVar;
        this.c = z;
    }
}
