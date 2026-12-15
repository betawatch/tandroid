// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class g0d implements View.OnAttachStateChangeListener {
    public final /* synthetic */ jm5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ f0d c;
    public final /* synthetic */ int d;
    public final /* synthetic */ jmc e;
    public final /* synthetic */ ur7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public g0d(jm5 jm5Var, TL_wallet.walletTransaction[] wallettransactionArr, f0d f0dVar, int i, jmc jmcVar, ur7[] ur7VarArr, String[] strArr, boolean[] zArr) {
        this.a = jm5Var;
        this.b = wallettransactionArr;
        this.c = f0dVar;
        this.d = i;
        this.e = jmcVar;
        this.f = ur7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        f0d f0dVar = this.c;
        if (f0dVar != null) {
            int i = this.d;
            ov7.f(i).b(f0dVar, ov7.e4);
            ov7.f(i).b(f0dVar, ov7.f4);
        }
        jmc jmcVar = this.e;
        if (jmcVar != null) {
            this.f[0].n(new szc(jmcVar, this.h, this.n, (byte) 2));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        f0d f0dVar = this.c;
        if (f0dVar != null) {
            int i = this.d;
            ov7.f(i).n(f0dVar, ov7.e4);
            ov7.f(i).n(f0dVar, ov7.f4);
        }
    }
}
