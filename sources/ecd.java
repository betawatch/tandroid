// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ecd implements View.OnAttachStateChangeListener {
    public final /* synthetic */ js5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ dcd c;
    public final /* synthetic */ int d;
    public final /* synthetic */ vwc e;
    public final /* synthetic */ az7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public ecd(js5 js5Var, TL_wallet.walletTransaction[] wallettransactionArr, dcd dcdVar, int i, vwc vwcVar, az7[] az7VarArr, String[] strArr, boolean[] zArr) {
        this.a = js5Var;
        this.b = wallettransactionArr;
        this.c = dcdVar;
        this.d = i;
        this.e = vwcVar;
        this.f = az7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        dcd dcdVar = this.c;
        if (dcdVar != null) {
            int i = this.d;
            v28.f(i).b(dcdVar, v28.i4);
            v28.f(i).b(dcdVar, v28.j4);
        }
        vwc vwcVar = this.e;
        if (vwcVar != null) {
            this.f[0].m(new l1d(vwcVar, this.h, this.n, (byte) 12));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        dcd dcdVar = this.c;
        if (dcdVar != null) {
            int i = this.d;
            v28.f(i).n(dcdVar, v28.i4);
            v28.f(i).n(dcdVar, v28.j4);
        }
    }
}
