// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class guc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ ei5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ fuc c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ggc e;
    public final /* synthetic */ wn7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public guc(ei5 ei5Var, TL_wallet.walletTransaction[] wallettransactionArr, fuc fucVar, int i, ggc ggcVar, wn7[] wn7VarArr, String[] strArr, boolean[] zArr) {
        this.a = ei5Var;
        this.b = wallettransactionArr;
        this.c = fucVar;
        this.d = i;
        this.e = ggcVar;
        this.f = wn7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        fuc fucVar = this.c;
        if (fucVar != null) {
            int i = this.d;
            lq7.f(i).b(fucVar, lq7.c4);
            lq7.f(i).b(fucVar, lq7.d4);
        }
        ggc ggcVar = this.e;
        if (ggcVar != null) {
            this.f[0].n(new twb((Object) ggcVar, (Object) this.h, (Object) this.n, (byte) 27));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        fuc fucVar = this.c;
        if (fucVar != null) {
            int i = this.d;
            lq7.f(i).n(fucVar, lq7.c4);
            lq7.f(i).n(fucVar, lq7.d4);
        }
    }
}
