// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class d3b extends qjf {
    public final /* synthetic */ v4b c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3b(v4b v4bVar, Context context) {
        super(context, null);
        this.c0 = v4bVar;
    }

    @Override // qjf
    public final void F(View view, float f) {
        View view2;
        k45 k45Var;
        k45 k45Var2;
        f3b f3bVar;
        f3b f3bVar2;
        f3b f3bVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        v4b v4bVar = this.c0;
        view.setTranslationX(((-i) * 2.0f * v4bVar.v0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                k45Var = v4bVar.W1;
                if (k45Var != null && view2 == k45Var.S1 && (f3bVar3 = k45Var.Y1) != null) {
                    f3bVar3.invalidate();
                }
                if (view2 == v4bVar.S1 && (f3bVar2 = v4bVar.Y1) != null) {
                    f3bVar2.invalidate();
                }
                k45Var2 = v4bVar.X1;
                if (k45Var2 == null && view2 == k45Var2.S1 && (f3bVar = k45Var2.Y1) != null) {
                    f3bVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        k45Var = v4bVar.W1;
        if (k45Var != null) {
            f3bVar3.invalidate();
        }
        if (view2 == v4bVar.S1) {
            f3bVar2.invalidate();
        }
        k45Var2 = v4bVar.X1;
        if (k45Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // qjf
    public final void G() {
        super.G();
        int i = this.b;
        v4b v4bVar = this.c0;
        if (i != v4bVar.B1(false)) {
            nm.h3(new f18((Object) this, this.b > v4bVar.B1(false), (byte) 17));
        }
    }

    @Override // qjf
    public final boolean d(MotionEvent motionEvent) {
        x3b x3bVar = this.c0.c3;
        return x3bVar == null || x3bVar.c(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        v4b v4bVar = this.c0;
        canvas.clipRect(v4bVar.v0, -getHeight(), getWidth() - v4bVar.v0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // qjf
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.c0.v0 << 1));
    }
}
