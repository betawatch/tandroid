// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bs0 extends eqa {
    public final /* synthetic */ js0 w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs0(js0 js0Var, Context context) {
        super(context);
        this.w3 = js0Var;
    }

    @Override // eqa
    public final boolean H1() {
        return this.w3.b;
    }

    @Override // eqa, ce9, android.view.ViewGroup, android.view.View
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
        js0 js0Var = this.w3;
        gs0 gs0Var = js0Var.K;
        if (js0Var.b) {
            ipa ipaVar = js0Var.r;
            int i3 = 0;
            for (int i4 = 0; i4 < ipaVar.getChildCount(); i4++) {
                int bottom2 = ipaVar.getChildAt(i4).getBottom() - ipaVar.getPaddingTop();
                if (bottom2 > i3) {
                    i3 = bottom2;
                }
            }
            f = ul.T1(f, i3, js0Var.c);
        }
        gs0Var.setVisibility(js0Var.w.b() <= 0 ? 8 : 0);
        gs0Var.setTranslationY(f);
    }

    @Override // eqa
    public final int getAnimateToColumnsCount() {
        return this.w3.e;
    }

    @Override // eqa
    public final float getChangeColumnsProgress() {
        return this.w3.c;
    }

    @Override // eqa
    public final int getColumnsCount() {
        return this.w3.d;
    }

    @Override // eqa
    public final kd9 getMovingAdapter() {
        js0 js0Var = this.w3;
        if (js0Var.H.E != 0 || js0Var.a0.H.F1) {
            return null;
        }
        return js0Var.w;
    }

    @Override // eqa
    public final kd9 getSupportingAdapter() {
        return this.w3.x;
    }

    @Override // eqa
    public final ipa getSupportingListView() {
        return this.w3.r;
    }
}
