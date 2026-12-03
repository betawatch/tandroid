// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class fwc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ xj5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ ewc c;
    public final /* synthetic */ int d;
    public final /* synthetic */ jic e;
    public final /* synthetic */ mp7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public fwc(xj5 xj5Var, TL_wallet.walletTransaction[] wallettransactionArr, ewc ewcVar, int i, jic jicVar, mp7[] mp7VarArr, String[] strArr, boolean[] zArr) {
        this.a = xj5Var;
        this.b = wallettransactionArr;
        this.c = ewcVar;
        this.d = i;
        this.e = jicVar;
        this.f = mp7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        ewc ewcVar = this.c;
        if (ewcVar != null) {
            int i = this.d;
            es7.f(i).b(ewcVar, es7.c4);
            es7.f(i).b(ewcVar, es7.d4);
        }
        jic jicVar = this.e;
        if (jicVar != null) {
            this.f[0].n(new tyb((Object) jicVar, (Object) this.h, (Object) this.n, (byte) 27));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ewc ewcVar = this.c;
        if (ewcVar != null) {
            int i = this.d;
            es7.f(i).n(ewcVar, es7.c4);
            es7.f(i).n(ewcVar, es7.d4);
        }
    }
}
