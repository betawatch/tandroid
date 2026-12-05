// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class m0b extends mqc {
    public final /* synthetic */ d2b W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0b(d2b d2bVar, Context context) {
        super(context, null);
        this.W = d2bVar;
    }

    @Override // mqc
    public final void E(View view, float f) {
        View view2;
        e15 e15Var;
        e15 e15Var2;
        o0b o0bVar;
        o0b o0bVar2;
        o0b o0bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        d2b d2bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * d2bVar.s0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                e15Var = d2bVar.T1;
                if (e15Var != null && view2 == e15Var.P1 && (o0bVar3 = e15Var.V1) != null) {
                    o0bVar3.invalidate();
                }
                if (view2 == d2bVar.P1 && (o0bVar2 = d2bVar.V1) != null) {
                    o0bVar2.invalidate();
                }
                e15Var2 = d2bVar.U1;
                if (e15Var2 == null && view2 == e15Var2.P1 && (o0bVar = e15Var2.V1) != null) {
                    o0bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        e15Var = d2bVar.T1;
        if (e15Var != null) {
            o0bVar3.invalidate();
        }
        if (view2 == d2bVar.P1) {
            o0bVar2.invalidate();
        }
        e15Var2 = d2bVar.U1;
        if (e15Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // mqc
    public final void F() {
        super.F();
        int i = this.b;
        d2b d2bVar = this.W;
        if (i != d2bVar.w1(false)) {
            pl.e3(new z98((byte) 16, (Object) this, this.b > d2bVar.w1(false)));
        }
    }

    @Override // mqc
    public final boolean c(MotionEvent motionEvent) {
        f1b f1bVar = this.W.S2;
        return f1bVar == null || f1bVar.c(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        d2b d2bVar = this.W;
        canvas.clipRect(d2bVar.s0, -getHeight(), getWidth() - d2bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // mqc
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
