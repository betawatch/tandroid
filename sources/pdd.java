// default package

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class pdd implements View.OnAttachStateChangeListener {
    public final /* synthetic */ ns5 a;
    public final /* synthetic */ TL_wallet.walletTransaction[] b;
    public final /* synthetic */ odd c;
    public final /* synthetic */ int d;
    public final /* synthetic */ dyc e;
    public final /* synthetic */ oz7[] f;
    public final /* synthetic */ String[] h;
    public final /* synthetic */ boolean[] n;

    public pdd(ns5 ns5Var, TL_wallet.walletTransaction[] wallettransactionArr, odd oddVar, int i, dyc dycVar, oz7[] oz7VarArr, String[] strArr, boolean[] zArr) {
        this.a = ns5Var;
        this.b = wallettransactionArr;
        this.c = oddVar;
        this.d = i;
        this.e = dycVar;
        this.f = oz7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        odd oddVar = this.c;
        if (oddVar != null) {
            int i = this.d;
            j38.f(i).b(oddVar, j38.i4);
            j38.f(i).b(oddVar, j38.j4);
        }
        dyc dycVar = this.e;
        if (dycVar != null) {
            this.f[0].m(new d0d(dycVar, this.h, this.n, (byte) 15));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        odd oddVar = this.c;
        if (oddVar != null) {
            int i = this.d;
            j38.f(i).n(oddVar, j38.i4);
            j38.f(i).n(oddVar, j38.j4);
        }
    }
}
