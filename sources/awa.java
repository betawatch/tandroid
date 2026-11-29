// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class awa extends xlc {
    public final /* synthetic */ sxa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awa(sxa sxaVar, Context context) {
        super(context, null);
        this.W = sxaVar;
    }

    @Override // xlc
    public final void G(View view, float f) {
        View view2;
        fz4 fz4Var;
        fz4 fz4Var2;
        cwa cwaVar;
        cwa cwaVar2;
        cwa cwaVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        sxa sxaVar = this.W;
        view.setTranslationX(((-i) * 2.0f * sxaVar.u0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                fz4Var = sxaVar.X1;
                if (fz4Var != null && view2 == fz4Var.T1 && (cwaVar3 = fz4Var.Z1) != null) {
                    cwaVar3.invalidate();
                }
                if (view2 == sxaVar.T1 && (cwaVar2 = sxaVar.Z1) != null) {
                    cwaVar2.invalidate();
                }
                fz4Var2 = sxaVar.Y1;
                if (fz4Var2 == null && view2 == fz4Var2.T1 && (cwaVar = fz4Var2.Z1) != null) {
                    cwaVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        fz4Var = sxaVar.X1;
        if (fz4Var != null) {
            cwaVar3.invalidate();
        }
        if (view2 == sxaVar.T1) {
            cwaVar2.invalidate();
        }
        fz4Var2 = sxaVar.Y1;
        if (fz4Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // xlc
    public final void H() {
        super.H();
        int i = this.b;
        sxa sxaVar = this.W;
        if (i != sxaVar.C1(false)) {
            hm.c3(new z58((byte) 19, (Object) this, this.b > sxaVar.C1(false)));
        }
    }

    @Override // xlc
    public final boolean c(MotionEvent motionEvent) {
        uwa uwaVar = this.W.W2;
        return uwaVar == null || uwaVar.c(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        sxa sxaVar = this.W;
        canvas.clipRect(sxaVar.u0, -getHeight(), getWidth() - sxaVar.u0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // xlc
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.u0 << 1));
    }
}
