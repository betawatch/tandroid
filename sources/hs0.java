// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hs0 extends dsa {
    public final /* synthetic */ ps0 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs0(ps0 ps0Var, Context context) {
        super(context);
        this.w3 = ps0Var;
    }

    @Override // dsa
    public final boolean H1() {
        return this.w3.b;
    }

    @Override // dsa, ag9, android.view.ViewGroup, android.view.View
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
            fra fraVar = ps0Var.r;
            int i3 = 0;
            for (int i4 = 0; i4 < fraVar.getChildCount(); i4++) {
                int bottom2 = fraVar.getChildAt(i4).getBottom() - fraVar.getPaddingTop();
                if (bottom2 > i3) {
                    i3 = bottom2;
                }
            }
            f = bm.U1(f, i3, ps0Var.c);
        }
        ms0Var.setVisibility(ps0Var.w.b() <= 0 ? 8 : 0);
        ms0Var.setTranslationY(f);
    }

    @Override // dsa
    public final int getAnimateToColumnsCount() {
        return this.w3.e;
    }

    @Override // dsa
    public final float getChangeColumnsProgress() {
        return this.w3.c;
    }

    @Override // dsa
    public final int getColumnsCount() {
        return this.w3.d;
    }

    @Override // dsa
    public final if9 getMovingAdapter() {
        ps0 ps0Var = this.w3;
        if (ps0Var.H.E != 0 || ps0Var.a0.H.F1) {
            return null;
        }
        return ps0Var.w;
    }

    @Override // dsa
    public final if9 getSupportingAdapter() {
        return this.w3.x;
    }

    @Override // dsa
    public final fra getSupportingListView() {
        return this.w3.r;
    }
}
