// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class gtc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ vh5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ ftc c;
    public final /* synthetic */ int d;
    public final /* synthetic */ kfc e;
    public final /* synthetic */ pn7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public gtc(vh5 vh5Var, TL_wallet.walletTransaction[] wallettransactionArr, ftc ftcVar, int i, kfc kfcVar, pn7[] pn7VarArr, String[] strArr, boolean[] zArr) {
        this.a = vh5Var;
        this.b = wallettransactionArr;
        this.c = ftcVar;
        this.d = i;
        this.e = kfcVar;
        this.f = pn7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        ftc ftcVar = this.c;
        if (ftcVar != null) {
            int i = this.d;
            op7.f(i).b(ftcVar, op7.d4);
            op7.f(i).b(ftcVar, op7.e4);
        }
        kfc kfcVar = this.e;
        if (kfcVar != null) {
            this.f[0].n(new c9c(kfcVar, this.h, this.n, (byte) 21));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ftc ftcVar = this.c;
        if (ftcVar != null) {
            int i = this.d;
            op7.f(i).n(ftcVar, op7.d4);
            op7.f(i).n(ftcVar, op7.e4);
        }
    }
}
