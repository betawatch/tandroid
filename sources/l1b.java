// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l1b extends crc {
    public final /* synthetic */ d3b W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1b(d3b d3bVar, Context context) {
        super(context, null);
        this.W = d3bVar;
    }

    @Override // crc
    public final void D(View view, float f) {
        View view2;
        o25 o25Var;
        o25 o25Var2;
        n1b n1bVar;
        n1b n1bVar2;
        n1b n1bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        d3b d3bVar = this.W;
        view.setTranslationX(((-i) * 2.0f * d3bVar.s0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                o25Var = d3bVar.T1;
                if (o25Var != null && view2 == o25Var.P1 && (n1bVar3 = o25Var.V1) != null) {
                    n1bVar3.invalidate();
                }
                if (view2 == d3bVar.P1 && (n1bVar2 = d3bVar.V1) != null) {
                    n1bVar2.invalidate();
                }
                o25Var2 = d3bVar.U1;
                if (o25Var2 == null && view2 == o25Var2.P1 && (n1bVar = o25Var2.V1) != null) {
                    n1bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        o25Var = d3bVar.T1;
        if (o25Var != null) {
            n1bVar3.invalidate();
        }
        if (view2 == d3bVar.P1) {
            n1bVar2.invalidate();
        }
        o25Var2 = d3bVar.U1;
        if (o25Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // crc
    public final void E() {
        super.E();
        int i = this.b;
        d3b d3bVar = this.W;
        if (i != d3bVar.y1(false)) {
            am.f3(new cb8((byte) 16, (Object) this, this.b > d3bVar.y1(false)));
        }
    }

    @Override // crc
    public final boolean c(MotionEvent motionEvent) {
        e2b e2bVar = this.W.W2;
        return e2bVar == null || e2bVar.c(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        d3b d3bVar = this.W;
        canvas.clipRect(d3bVar.s0, -getHeight(), getWidth() - d3bVar.s0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // crc
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.W.s0 << 1));
    }
}
