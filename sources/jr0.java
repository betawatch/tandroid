// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jr0 extends una {
    public final /* synthetic */ rr0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr0(rr0 rr0Var, Context context) {
        super(context);
        this.v3 = rr0Var;
    }

    @Override // una
    public final boolean G1() {
        return this.v3.b;
    }

    @Override // una, tb9, android.view.ViewGroup, android.view.View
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

    @Override // una
    public final int getAnimateToColumnsCount() {
        return this.v3.e;
    }

    @Override // una
    public final float getChangeColumnsProgress() {
        return this.v3.c;
    }

    @Override // una
    public final int getColumnsCount() {
        return this.v3.d;
    }

    @Override // una
    public final bb9 getMovingAdapter() {
        rr0 rr0Var = this.v3;
        if (rr0Var.H.E != 0 || rr0Var.a0.H.F1) {
            return null;
        }
        return rr0Var.w;
    }

    @Override // una
    public final bb9 getSupportingAdapter() {
        return this.v3.x;
    }

    @Override // una
    public final yma getSupportingListView() {
        return this.v3.r;
    }
}
