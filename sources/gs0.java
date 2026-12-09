// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gs0 extends ara {
    public final /* synthetic */ os0 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs0(os0 os0Var, Context context) {
        super(context);
        this.w3 = os0Var;
    }

    @Override // ara
    public final boolean H1() {
        return this.w3.b;
    }

    @Override // ara, hf9, android.view.ViewGroup, android.view.View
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
        os0 os0Var = this.w3;
        ls0 ls0Var = os0Var.K;
        if (os0Var.b) {
            dqa dqaVar = os0Var.r;
            int i3 = 0;
            for (int i4 = 0; i4 < dqaVar.getChildCount(); i4++) {
                int bottom2 = dqaVar.getChildAt(i4).getBottom() - dqaVar.getPaddingTop();
                if (bottom2 > i3) {
                    i3 = bottom2;
                }
            }
            f = bm.U1(f, i3, os0Var.c);
        }
        ls0Var.setVisibility(os0Var.w.b() <= 0 ? 8 : 0);
        ls0Var.setTranslationY(f);
    }

    @Override // ara
    public final int getAnimateToColumnsCount() {
        return this.w3.e;
    }

    @Override // ara
    public final float getChangeColumnsProgress() {
        return this.w3.c;
    }

    @Override // ara
    public final int getColumnsCount() {
        return this.w3.d;
    }

    @Override // ara
    public final pe9 getMovingAdapter() {
        os0 os0Var = this.w3;
        if (os0Var.H.E != 0 || os0Var.a0.H.F1) {
            return null;
        }
        return os0Var.w;
    }

    @Override // ara
    public final pe9 getSupportingAdapter() {
        return this.w3.x;
    }

    @Override // ara
    public final dqa getSupportingListView() {
        return this.w3.r;
    }
}
