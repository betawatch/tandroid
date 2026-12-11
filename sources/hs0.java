// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hs0 extends uqa {
    public final /* synthetic */ ps0 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs0(ps0 ps0Var, Context context) {
        super(context);
        this.w3 = ps0Var;
    }

    @Override // uqa
    public final boolean H1() {
        return this.w3.b;
    }

    @Override // uqa, ye9, android.view.ViewGroup, android.view.View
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
        ps0 ps0Var = this.w3;
        ms0 ms0Var = ps0Var.K;
        if (ps0Var.b) {
            xpa xpaVar = ps0Var.r;
            int i3 = 0;
            for (int i4 = 0; i4 < xpaVar.getChildCount(); i4++) {
                int bottom2 = xpaVar.getChildAt(i4).getBottom() - xpaVar.getPaddingTop();
                if (bottom2 > i3) {
                    i3 = bottom2;
                }
            }
            f = am.U1(f, i3, ps0Var.c);
        }
        ms0Var.setVisibility(ps0Var.w.b() <= 0 ? 8 : 0);
        ms0Var.setTranslationY(f);
    }

    @Override // uqa
    public final int getAnimateToColumnsCount() {
        return this.w3.e;
    }

    @Override // uqa
    public final float getChangeColumnsProgress() {
        return this.w3.c;
    }

    @Override // uqa
    public final int getColumnsCount() {
        return this.w3.d;
    }

    @Override // uqa
    public final ge9 getMovingAdapter() {
        ps0 ps0Var = this.w3;
        if (ps0Var.H.E != 0 || ps0Var.a0.H.F1) {
            return null;
        }
        return ps0Var.w;
    }

    @Override // uqa
    public final ge9 getSupportingAdapter() {
        return this.w3.x;
    }

    @Override // uqa
    public final xpa getSupportingListView() {
        return this.w3.r;
    }
}
