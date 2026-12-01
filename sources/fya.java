// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fya extends xnc {
    public final /* synthetic */ wza W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fya(wza wzaVar, Context context) {
        super(context, null);
        this.W = wzaVar;
    }

    @Override // xnc
    public final void F(View view, float f) {
        View view2;
        b05 b05Var;
        b05 b05Var2;
        hya hyaVar;
        hya hyaVar2;
        hya hyaVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        wza wzaVar = this.W;
        view.setTranslationX(((-i) * 2.0f * wzaVar.s0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                b05Var = wzaVar.T1;
                if (b05Var != null && view2 == b05Var.P1 && (hyaVar3 = b05Var.V1) != null) {
                    hyaVar3.invalidate();
                }
                if (view2 == wzaVar.P1 && (hyaVar2 = wzaVar.V1) != null) {
                    hyaVar2.invalidate();
                }
                b05Var2 = wzaVar.U1;
                if (b05Var2 == null && view2 == b05Var2.P1 && (hyaVar = b05Var2.V1) != null) {
                    hyaVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        b05Var = wzaVar.T1;
        if (b05Var != null) {
            hyaVar3.invalidate();
        }
        if (view2 == wzaVar.P1) {
            hyaVar2.invalidate();
        }
        b05Var2 = wzaVar.U1;
        if (b05Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // xnc
    public final void G() {
        super.G();
        int i = this.b;
        wza wzaVar = this.W;
        if (i != wzaVar.w1(false)) {
            gl.d3(new a88((byte) 19, (Object) this, this.b > wzaVar.w1(false)));
        }
    }

    @Override // xnc
    public final boolean c(MotionEvent motionEvent) {
        yya yyaVar = this.W.S2;
        return yyaVar == null || yyaVar.c(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        wza wzaVar = this.W;
        canvas.clipRect(wzaVar.s0, -getHeight(), getWidth() - wzaVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // xnc
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
