// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class jvc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ cj5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ ivc c;
    public final /* synthetic */ int d;
    public final /* synthetic */ lhc e;
    public final /* synthetic */ wo7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public jvc(cj5 cj5Var, TL_wallet.walletTransaction[] wallettransactionArr, ivc ivcVar, int i, lhc lhcVar, wo7[] wo7VarArr, String[] strArr, boolean[] zArr) {
        this.a = cj5Var;
        this.b = wallettransactionArr;
        this.c = ivcVar;
        this.d = i;
        this.e = lhcVar;
        this.f = wo7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        ivc ivcVar = this.c;
        if (ivcVar != null) {
            int i = this.d;
            nr7.f(i).b(ivcVar, nr7.c4);
            nr7.f(i).b(ivcVar, nr7.d4);
        }
        lhc lhcVar = this.e;
        if (lhcVar != null) {
            this.f[0].n(new jyb(lhcVar, this.h, this.n, (byte) 26));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ivc ivcVar = this.c;
        if (ivcVar != null) {
            int i = this.d;
            nr7.f(i).n(ivcVar, nr7.c4);
            nr7.f(i).n(ivcVar, nr7.d4);
        }
    }
}
