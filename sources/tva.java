// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tva extends mlc {
    public final /* synthetic */ kxa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tva(kxa kxaVar, Context context) {
        super(context, null);
        this.W = kxaVar;
    }

    @Override // mlc
    public final void G(View view, float f) {
        View view2;
        jy4 jy4Var;
        jy4 jy4Var2;
        vva vvaVar;
        vva vvaVar2;
        vva vvaVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        kxa kxaVar = this.W;
        view.setTranslationX(((-i) * 2.0f * kxaVar.u0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                jy4Var = kxaVar.X1;
                if (jy4Var != null && view2 == jy4Var.T1 && (vvaVar3 = jy4Var.Z1) != null) {
                    vvaVar3.invalidate();
                }
                if (view2 == kxaVar.T1 && (vvaVar2 = kxaVar.Z1) != null) {
                    vvaVar2.invalidate();
                }
                jy4Var2 = kxaVar.Y1;
                if (jy4Var2 == null && view2 == jy4Var2.T1 && (vvaVar = jy4Var2.Z1) != null) {
                    vvaVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        jy4Var = kxaVar.X1;
        if (jy4Var != null) {
            vvaVar3.invalidate();
        }
        if (view2 == kxaVar.T1) {
            vvaVar2.invalidate();
        }
        jy4Var2 = kxaVar.Y1;
        if (jy4Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // mlc
    public final void H() {
        super.H();
        int i = this.b;
        kxa kxaVar = this.W;
        if (i != kxaVar.C1(false)) {
            gl.d3(new q58((byte) 19, (Object) this, this.b > kxaVar.C1(false)));
        }
    }

    @Override // mlc
    public final boolean c(MotionEvent motionEvent) {
        mwa mwaVar = this.W.W2;
        return mwaVar == null || mwaVar.c(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        kxa kxaVar = this.W;
        canvas.clipRect(kxaVar.u0, -getHeight(), getWidth() - kxaVar.u0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // mlc
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.u0 << 1));
    }
}
