// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class dyc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ lk5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ cyc c;
    public final /* synthetic */ int d;
    public final /* synthetic */ fkc e;
    public final /* synthetic */ dq7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public dyc(lk5 lk5Var, TL_wallet.walletTransaction[] wallettransactionArr, cyc cycVar, int i, fkc fkcVar, dq7[] dq7VarArr, String[] strArr, boolean[] zArr) {
        this.a = lk5Var;
        this.b = wallettransactionArr;
        this.c = cycVar;
        this.d = i;
        this.e = fkcVar;
        this.f = dq7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        cyc cycVar = this.c;
        if (cycVar != null) {
            int i = this.d;
            yt7.f(i).b(cycVar, yt7.e4);
            yt7.f(i).b(cycVar, yt7.f4);
        }
        fkc fkcVar = this.e;
        if (fkcVar != null) {
            this.f[0].n(new oyb((Object) fkcVar, (Object) this.h, (Object) this.n, (byte) 29));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        cyc cycVar = this.c;
        if (cycVar != null) {
            int i = this.d;
            yt7.f(i).n(cycVar, yt7.e4);
            yt7.f(i).n(cycVar, yt7.f4);
        }
    }
}
