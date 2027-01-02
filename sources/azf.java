// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class azf implements View.OnAttachStateChangeListener {
    public final /* synthetic */ rh5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ zyf c;
    public final /* synthetic */ int d;
    public final /* synthetic */ qjf e;
    public final /* synthetic */ qm7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public azf(rh5 rh5Var, TL_wallet.walletTransaction[] wallettransactionArr, zyf zyfVar, int i, qjf qjfVar, qm7[] qm7VarArr, String[] strArr, boolean[] zArr) {
        this.a = rh5Var;
        this.b = wallettransactionArr;
        this.c = zyfVar;
        this.d = i;
        this.e = qjfVar;
        this.f = qm7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        zyf zyfVar = this.c;
        if (zyfVar != null) {
            int i = this.d;
            jq7.f(i).b(zyfVar, jq7.i4);
            jq7.f(i).b(zyfVar, jq7.j4);
        }
        qjf qjfVar = this.e;
        if (qjfVar != null) {
            this.f[0].m(new gmf(qjfVar, this.h, this.n, (byte) 14));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        zyf zyfVar = this.c;
        if (zyfVar != null) {
            int i = this.d;
            jq7.f(i).n(zyfVar, jq7.i4);
            jq7.f(i).n(zyfVar, jq7.j4);
        }
    }
}
