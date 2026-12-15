// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class r0d implements View.OnAttachStateChangeListener {
    public final /* synthetic */ mm5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ q0d c;
    public final /* synthetic */ int d;
    public final /* synthetic */ smc e;
    public final /* synthetic */ yr7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public r0d(mm5 mm5Var, TL_wallet.walletTransaction[] wallettransactionArr, q0d q0dVar, int i, smc smcVar, yr7[] yr7VarArr, String[] strArr, boolean[] zArr) {
        this.a = mm5Var;
        this.b = wallettransactionArr;
        this.c = q0dVar;
        this.d = i;
        this.e = smcVar;
        this.f = yr7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        q0d q0dVar = this.c;
        if (q0dVar != null) {
            int i = this.d;
            sv7.f(i).b(q0dVar, sv7.e4);
            sv7.f(i).b(q0dVar, sv7.f4);
        }
        smc smcVar = this.e;
        if (smcVar != null) {
            this.f[0].n(new d0d(smcVar, this.h, this.n, (byte) 2));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        q0d q0dVar = this.c;
        if (q0dVar != null) {
            int i = this.d;
            sv7.f(i).n(q0dVar, sv7.e4);
            sv7.f(i).n(q0dVar, sv7.f4);
        }
    }
}
