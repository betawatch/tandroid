// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class jr0 extends vna {
    public final /* synthetic */ rr0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr0(rr0 rr0Var, Context context) {
        super(context);
        this.v3 = rr0Var;
    }

    @Override // vna
    public final boolean G1() {
        return this.v3.b;
    }

    @Override // vna, ub9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            int bottom = getChildAt(i2).getBottom() - getPaddingTop();
            if (bottom > i) {
                i = bottom;
            }
        }
        float f = i;
        rr0 rr0Var = this.v3;
        or0 or0Var = rr0Var.K;
        if (rr0Var.b) {
            yma ymaVar = rr0Var.r;
            int i3 = 0;
            for (int i4 = 0; i4 < ymaVar.getChildCount(); i4++) {
                int bottom2 = ymaVar.getChildAt(i4).getBottom() - ymaVar.getPaddingTop();
                if (bottom2 > i3) {
                    i3 = bottom2;
                }
            }
            f = gl.S1(f, i3, rr0Var.c);
        }
        or0Var.setVisibility(rr0Var.w.b() <= 0 ? 8 : 0);
        or0Var.setTranslationY(f);
    }

    @Override // vna
    public final int getAnimateToColumnsCount() {
        return this.v3.e;
    }

    @Override // vna
    public final float getChangeColumnsProgress() {
        return this.v3.c;
    }

    @Override // vna
    public final int getColumnsCount() {
        return this.v3.d;
    }

    @Override // vna
    public final cb9 getMovingAdapter() {
        rr0 rr0Var = this.v3;
        if (rr0Var.H.E != 0 || rr0Var.a0.H.F1) {
            return null;
        }
        return rr0Var.w;
    }

    @Override // vna
    public final cb9 getSupportingAdapter() {
        return this.v3.x;
    }

    @Override // vna
    public final yma getSupportingListView() {
        return this.v3.r;
    }
}
