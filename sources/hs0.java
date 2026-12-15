// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hs0 extends hsa {
    public final /* synthetic */ ps0 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs0(ps0 ps0Var, Context context) {
        super(context);
        this.w3 = ps0Var;
    }

    @Override // hsa
    public final boolean H1() {
        return this.w3.b;
    }

    @Override // hsa, eg9, android.view.ViewGroup, android.view.View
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
            kra kraVar = ps0Var.r;
            int i3 = 0;
            for (int i4 = 0; i4 < kraVar.getChildCount(); i4++) {
                int bottom2 = kraVar.getChildAt(i4).getBottom() - kraVar.getPaddingTop();
                if (bottom2 > i3) {
                    i3 = bottom2;
                }
            }
            f = bm.U1(f, i3, ps0Var.c);
        }
        ms0Var.setVisibility(ps0Var.w.b() <= 0 ? 8 : 0);
        ms0Var.setTranslationY(f);
    }

    @Override // hsa
    public final int getAnimateToColumnsCount() {
        return this.w3.e;
    }

    @Override // hsa
    public final float getChangeColumnsProgress() {
        return this.w3.c;
    }

    @Override // hsa
    public final int getColumnsCount() {
        return this.w3.d;
    }

    @Override // hsa
    public final mf9 getMovingAdapter() {
        ps0 ps0Var = this.w3;
        if (ps0Var.H.E != 0 || ps0Var.a0.H.F1) {
            return null;
        }
        return ps0Var.w;
    }

    @Override // hsa
    public final mf9 getSupportingAdapter() {
        return this.w3.x;
    }

    @Override // hsa
    public final kra getSupportingListView() {
        return this.w3.r;
    }
}
