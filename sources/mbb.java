// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mbb extends qne {
    public final /* synthetic */ hdb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mbb(hdb hdbVar, Context context) {
        super(context, null);
        this.c0 = hdbVar;
    }

    @Override // qne
    public final void F(View view, float f) {
        View view2;
        k85 k85Var;
        k85 k85Var2;
        pbb pbbVar;
        pbb pbbVar2;
        pbb pbbVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        hdb hdbVar = this.c0;
        view.setTranslationX(((-i) * 2.0f * hdbVar.v0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                k85Var = hdbVar.W1;
                if (k85Var != null && view2 == k85Var.S1 && (pbbVar3 = k85Var.Y1) != null) {
                    pbbVar3.invalidate();
                }
                if (view2 == hdbVar.S1 && (pbbVar2 = hdbVar.Y1) != null) {
                    pbbVar2.invalidate();
                }
                k85Var2 = hdbVar.X1;
                if (k85Var2 == null && view2 == k85Var2.S1 && (pbbVar = k85Var2.Y1) != null) {
                    pbbVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        k85Var = hdbVar.W1;
        if (k85Var != null) {
            pbbVar3.invalidate();
        }
        if (view2 == hdbVar.S1) {
            pbbVar2.invalidate();
        }
        k85Var2 = hdbVar.X1;
        if (k85Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // qne
    public final void G() {
        super.G();
        int i = this.b;
        hdb hdbVar = this.c0;
        if (i != hdbVar.B1(false)) {
            an.h3(new hj8((byte) 15, (Object) this, this.b > hdbVar.B1(false)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        hdb hdbVar = this.c0;
        canvas.clipRect(hdbVar.v0, -getHeight(), getWidth() - hdbVar.v0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // qne
    public final boolean f(MotionEvent motionEvent) {
        jcb jcbVar = this.c0.c3;
        return jcbVar == null || jcbVar.c(0);
    }

    @Override // qne
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.c0.v0 << 1));
    }
}
