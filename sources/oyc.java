// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class oyc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ ol5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ myc c;
    public final /* synthetic */ int d;
    public final /* synthetic */ qkc e;
    public final /* synthetic */ yq7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public oyc(ol5 ol5Var, TL_wallet.walletTransaction[] wallettransactionArr, myc mycVar, int i, qkc qkcVar, yq7[] yq7VarArr, String[] strArr, boolean[] zArr) {
        this.a = ol5Var;
        this.b = wallettransactionArr;
        this.c = mycVar;
        this.d = i;
        this.e = qkcVar;
        this.f = yq7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        myc mycVar = this.c;
        if (mycVar != null) {
            int i = this.d;
            ru7.f(i).b(mycVar, ru7.e4);
            ru7.f(i).b(mycVar, ru7.f4);
        }
        qkc qkcVar = this.e;
        if (qkcVar != null) {
            this.f[0].n(new nyc(qkcVar, this.h, this.n, (byte) 0));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        myc mycVar = this.c;
        if (mycVar != null) {
            int i = this.d;
            ru7.f(i).n(mycVar, ru7.e4);
            ru7.f(i).n(mycVar, ru7.f4);
        }
    }
}
