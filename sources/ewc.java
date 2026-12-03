// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ewc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ vj5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ dwc c;
    public final /* synthetic */ int d;
    public final /* synthetic */ iic e;
    public final /* synthetic */ lp7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public ewc(vj5 vj5Var, TL_wallet.walletTransaction[] wallettransactionArr, dwc dwcVar, int i, iic iicVar, lp7[] lp7VarArr, String[] strArr, boolean[] zArr) {
        this.a = vj5Var;
        this.b = wallettransactionArr;
        this.c = dwcVar;
        this.d = i;
        this.e = iicVar;
        this.f = lp7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        dwc dwcVar = this.c;
        if (dwcVar != null) {
            int i = this.d;
            ds7.f(i).b(dwcVar, ds7.c4);
            ds7.f(i).b(dwcVar, ds7.d4);
        }
        iic iicVar = this.e;
        if (iicVar != null) {
            this.f[0].n(new tyb((Object) iicVar, (Object) this.h, (Object) this.n, (byte) 27));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        dwc dwcVar = this.c;
        if (dwcVar != null) {
            int i = this.d;
            ds7.f(i).n(dwcVar, ds7.c4);
            ds7.f(i).n(dwcVar, ds7.d4);
        }
    }
}
