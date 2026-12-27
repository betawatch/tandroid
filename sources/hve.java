// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hve implements View.OnAttachStateChangeListener {
    public final /* synthetic */ cs5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ gve c;
    public final /* synthetic */ int d;
    public final /* synthetic */ xfe e;
    public final /* synthetic */ xy7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public hve(cs5 cs5Var, TL_wallet.walletTransaction[] wallettransactionArr, gve gveVar, int i, xfe xfeVar, xy7[] xy7VarArr, String[] strArr, boolean[] zArr) {
        this.a = cs5Var;
        this.b = wallettransactionArr;
        this.c = gveVar;
        this.d = i;
        this.e = xfeVar;
        this.f = xy7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        gve gveVar = this.c;
        if (gveVar != null) {
            int i = this.d;
            q28.f(i).b(gveVar, q28.i4);
            q28.f(i).b(gveVar, q28.j4);
        }
        xfe xfeVar = this.e;
        if (xfeVar != null) {
            this.f[0].m(new nke(xfeVar, this.h, this.n, (byte) 12));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        gve gveVar = this.c;
        if (gveVar != null) {
            int i = this.d;
            q28.f(i).n(gveVar, q28.i4);
            q28.f(i).n(gveVar, q28.j4);
        }
    }
}
