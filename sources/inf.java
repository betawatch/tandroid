// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class inf implements View.OnAttachStateChangeListener {
    public final /* synthetic */ pm5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ hnf c;
    public final /* synthetic */ int d;
    public final /* synthetic */ w7f e;
    public final /* synthetic */ fs7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public inf(pm5 pm5Var, TL_wallet.walletTransaction[] wallettransactionArr, hnf hnfVar, int i, w7f w7fVar, fs7[] fs7VarArr, String[] strArr, boolean[] zArr) {
        this.a = pm5Var;
        this.b = wallettransactionArr;
        this.c = hnfVar;
        this.d = i;
        this.e = w7fVar;
        this.f = fs7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        hnf hnfVar = this.c;
        if (hnfVar != null) {
            int i = this.d;
            yv7.f(i).b(hnfVar, yv7.i4);
            yv7.f(i).b(hnfVar, yv7.j4);
        }
        w7f w7fVar = this.e;
        if (w7fVar != null) {
            this.f[0].m(new ocf(w7fVar, this.h, this.n, (byte) 12));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        hnf hnfVar = this.c;
        if (hnfVar != null) {
            int i = this.d;
            yv7.f(i).n(hnfVar, yv7.i4);
            yv7.f(i).n(hnfVar, yv7.j4);
        }
    }
}
