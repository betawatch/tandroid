// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s09 extends HorizontalScrollView {
    public n78 a;
    public b19 b;
    public final rve c;
    public final Paint d;
    public int e;
    public float f;
    public final /* synthetic */ f19 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s09(f19 f19Var, Activity activity) {
        super(activity);
        this.h = f19Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        rve rveVar = new rve((byte) 13, activity, this);
        this.c = rveVar;
        rveVar.setOrientation(0);
        rveVar.setGravity(16);
        rveVar.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        addView(rveVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i == this.e || i < 0) {
            return;
        }
        rve rveVar = this.c;
        if (i < rveVar.getChildCount()) {
            this.e = i;
            if (!z) {
                this.f = Float.NaN;
            }
            View childAt = rveVar.getChildAt(i);
            int left = childAt.getLeft() - pm.M(30.0f);
            int M = pm.M(30.0f) + childAt.getRight();
            if (left >= getScrollX()) {
                if (M > getWidth() + getScrollX()) {
                    if (z) {
                        smoothScrollTo(M - getWidth(), 0);
                    } else {
                        scrollTo(M - getWidth(), 0);
                    }
                }
            } else if (z) {
                smoothScrollTo(left, 0);
            } else {
                scrollTo(left, 0);
            }
            rveVar.invalidate();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        n78 n78Var = this.a;
        if (n78Var != null) {
            canvas2 = canvas;
            ((h19) n78Var.c).s0(canvas2, (s09) n78Var.b, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        b19 b19Var = this.b;
        if (b19Var != null) {
            float scrollX = getScrollX();
            float width = getWidth() + getScrollX();
            float height = getHeight();
            h19 h19Var = b19Var.a;
            RectF rectF = h19Var.t0;
            float f = h19Var.e0;
            rectF.set(scrollX + f, 0.0f + h19Var.f0, width - f, height - h19Var.g0);
            h19Var.s0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<q09> arrayList) {
        rve rveVar = this.c;
        rveVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            q09 q09Var = arrayList.get(i);
            Context context = getContext();
            byte b = q09Var.a;
            r09 r09Var = new r09(this.h, context, b, b == 2 ? (dsb) q09Var.c.get(0) : null);
            r09Var.setOnClickListener(new v0(this, i, (byte) 22));
            r09Var.setContentDescription(q09Var.b);
            rveVar.addView(r09Var, new LinearLayout.LayoutParams(pm.M(34.0f), pm.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
