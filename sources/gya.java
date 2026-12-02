// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class gya extends boc {
    public final /* synthetic */ xza W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gya(xza xzaVar, Context context) {
        super(context, null);
        this.W = xzaVar;
    }

    @Override // boc
    public final void F(View view, float f) {
        View view2;
        a05 a05Var;
        a05 a05Var2;
        iya iyaVar;
        iya iyaVar2;
        iya iyaVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        xza xzaVar = this.W;
        view.setTranslationX(((-i) * 2.0f * xzaVar.s0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                a05Var = xzaVar.T1;
                if (a05Var != null && view2 == a05Var.P1 && (iyaVar3 = a05Var.V1) != null) {
                    iyaVar3.invalidate();
                }
                if (view2 == xzaVar.P1 && (iyaVar2 = xzaVar.V1) != null) {
                    iyaVar2.invalidate();
                }
                a05Var2 = xzaVar.U1;
                if (a05Var2 == null && view2 == a05Var2.P1 && (iyaVar = a05Var2.V1) != null) {
                    iyaVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        a05Var = xzaVar.T1;
        if (a05Var != null) {
            iyaVar3.invalidate();
        }
        if (view2 == xzaVar.P1) {
            iyaVar2.invalidate();
        }
        a05Var2 = xzaVar.U1;
        if (a05Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // boc
    public final void G() {
        super.G();
        int i = this.b;
        xza xzaVar = this.W;
        if (i != xzaVar.w1(false)) {
            gl.d3(new b88((byte) 19, (Object) this, this.b > xzaVar.w1(false)));
        }
    }

    @Override // boc
    public final boolean c(MotionEvent motionEvent) {
        zya zyaVar = this.W.S2;
        return zyaVar == null || zyaVar.c(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        xza xzaVar = this.W;
        canvas.clipRect(xzaVar.s0, -getHeight(), getWidth() - xzaVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // boc
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
