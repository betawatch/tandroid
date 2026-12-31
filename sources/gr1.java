// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gr1 implements q7, jj1 {
    public final /* synthetic */ wu1 a;

    public /* synthetic */ gr1(wu1 wu1Var) {
        this.a = wu1Var;
    }

    @Override // jj1
    public final void K0(boolean z) {
        ma2 ma2Var = this.a.Y;
        ma2Var.e = !z;
        ma2Var.invalidate();
    }

    @Override // q7
    public final void V() {
        ny9.d(new im1(this.a, (byte) 0));
    }

    @Override // jj1
    public final View b2() {
        return this.a.Y;
    }

    @Override // jj1
    public final void v1(RectF rectF) {
        rectF.set(this.a.Y.r.V.m);
    }

    @Override // q7
    public final void x() {
    }
}
