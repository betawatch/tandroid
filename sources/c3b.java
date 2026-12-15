// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c3b extends htc {
    public final /* synthetic */ v4b W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3b(v4b v4bVar, Context context) {
        super(context, null);
        this.W = v4bVar;
    }

    @Override // htc
    public final void F(View view, float f) {
        View view2;
        g35 g35Var;
        g35 g35Var2;
        e3b e3bVar;
        e3b e3bVar2;
        e3b e3bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        v4b v4bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * v4bVar.s0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                g35Var = v4bVar.T1;
                if (g35Var != null && view2 == g35Var.P1 && (e3bVar3 = g35Var.V1) != null) {
                    e3bVar3.invalidate();
                }
                if (view2 == v4bVar.P1 && (e3bVar2 = v4bVar.V1) != null) {
                    e3bVar2.invalidate();
                }
                g35Var2 = v4bVar.U1;
                if (g35Var2 == null && view2 == g35Var2.P1 && (e3bVar = g35Var2.V1) != null) {
                    e3bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        g35Var = v4bVar.T1;
        if (g35Var != null) {
            e3bVar3.invalidate();
        }
        if (view2 == v4bVar.P1) {
            e3bVar2.invalidate();
        }
        g35Var2 = v4bVar.U1;
        if (g35Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // htc
    public final void G() {
        super.G();
        int i = this.b;
        v4b v4bVar = this.W;
        if (i != v4bVar.y1(false)) {
            bm.f3(new kc8((byte) 16, (Object) this, this.b > v4bVar.y1(false)));
        }
    }

    @Override // htc
    public final boolean d(MotionEvent motionEvent) {
        w3b w3bVar = this.W.W2;
        return w3bVar == null || w3bVar.c(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        v4b v4bVar = this.W;
        canvas.clipRect(v4bVar.s0, -getHeight(), getWidth() - v4bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // htc
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
