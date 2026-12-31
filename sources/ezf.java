// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ezf implements View.OnAttachStateChangeListener {
    public final /* synthetic */ nj5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ dzf c;
    public final /* synthetic */ int d;
    public final /* synthetic */ rjf e;
    public final /* synthetic */ ep7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public ezf(nj5 nj5Var, TL_wallet.walletTransaction[] wallettransactionArr, dzf dzfVar, int i, rjf rjfVar, ep7[] ep7VarArr, String[] strArr, boolean[] zArr) {
        this.a = nj5Var;
        this.b = wallettransactionArr;
        this.c = dzfVar;
        this.d = i;
        this.e = rjfVar;
        this.f = ep7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        dzf dzfVar = this.c;
        if (dzfVar != null) {
            int i = this.d;
            ws7.f(i).b(dzfVar, ws7.i4);
            ws7.f(i).b(dzfVar, ws7.j4);
        }
        rjf rjfVar = this.e;
        if (rjfVar != null) {
            this.f[0].n(new gmf(rjfVar, this.h, this.n, (byte) 14));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        dzf dzfVar = this.c;
        if (dzfVar != null) {
            int i = this.d;
            ws7.f(i).n(dzfVar, ws7.i4);
            ws7.f(i).n(dzfVar, ws7.j4);
        }
    }
}
