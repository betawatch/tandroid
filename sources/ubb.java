// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ubb extends o4d {
    public final /* synthetic */ ndb c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ubb(ndb ndbVar, Context context) {
        super(context, null);
        this.c0 = ndbVar;
    }

    @Override // o4d
    public final void F(View view, float f) {
        View view2;
        o85 o85Var;
        o85 o85Var2;
        xbb xbbVar;
        xbb xbbVar2;
        xbb xbbVar3;
        if (getMeasuredWidth() <= 0) {
            view.setTranslationX(f);
            return;
        }
        float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
        ndb ndbVar = this.c0;
        view.setTranslationX(((-i) * 2.0f * ndbVar.v0) + f);
        view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
        view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
        view.setScaleX(1.0f - Math.abs(0.25f * i));
        view.setRotationY(i * 10.0f);
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            if (frameLayout.getChildCount() > 0) {
                view2 = frameLayout.getChildAt(0);
                o85Var = ndbVar.W1;
                if (o85Var != null && view2 == o85Var.S1 && (xbbVar3 = o85Var.Y1) != null) {
                    xbbVar3.invalidate();
                }
                if (view2 == ndbVar.S1 && (xbbVar2 = ndbVar.Y1) != null) {
                    xbbVar2.invalidate();
                }
                o85Var2 = ndbVar.X1;
                if (o85Var2 == null && view2 == o85Var2.S1 && (xbbVar = o85Var2.Y1) != null) {
                    xbbVar.invalidate();
                    return;
                }
                return;
            }
        }
        view2 = null;
        o85Var = ndbVar.W1;
        if (o85Var != null) {
            xbbVar3.invalidate();
        }
        if (view2 == ndbVar.S1) {
            xbbVar2.invalidate();
        }
        o85Var2 = ndbVar.X1;
        if (o85Var2 == null) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    @Override // o4d
    public final void G() {
        super.G();
        int i = this.b;
        ndb ndbVar = this.c0;
        if (i != ndbVar.B1(false)) {
            cn.g3(new mj8((byte) 15, (Object) this, this.b > ndbVar.B1(false)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        ndb ndbVar = this.c0;
        canvas.clipRect(ndbVar.v0, -getHeight(), getWidth() - ndbVar.v0, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // o4d
    public final boolean f(MotionEvent motionEvent) {
        pcb pcbVar = this.c0.c3;
        return pcbVar == null || pcbVar.c(0);
    }

    @Override // o4d
    public final float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth() - (this.c0.v0 << 1));
    }
}
