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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q29 extends HorizontalScrollView {
    public rb8 a;
    public y29 b;
    public final lsb c;
    public final Paint d;
    public int e;
    public float f;
    public final /* synthetic */ f39 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q29(f39 f39Var, Activity activity) {
        super(activity);
        this.h = f39Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        lsb lsbVar = new lsb((byte) 12, activity, this);
        this.c = lsbVar;
        lsbVar.setOrientation(0);
        lsbVar.setGravity(16);
        lsbVar.setPadding(hl.M(3.0f), 0, hl.M(3.0f), 0);
        addView(lsbVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i == this.e || i < 0) {
            return;
        }
        lsb lsbVar = this.c;
        if (i < lsbVar.getChildCount()) {
            this.e = i;
            if (!z) {
                this.f = Float.NaN;
            }
            View childAt = lsbVar.getChildAt(i);
            int left = childAt.getLeft() - hl.M(30.0f);
            int M = hl.M(30.0f) + childAt.getRight();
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
            lsbVar.invalidate();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        rb8 rb8Var = this.a;
        if (rb8Var != null) {
            canvas2 = canvas;
            ((h39) rb8Var.b).j0(canvas2, (q29) rb8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        y29 y29Var = this.b;
        if (y29Var != null) {
            float scrollX = getScrollX();
            float width = getWidth() + getScrollX();
            float height = getHeight();
            h39 h39Var = y29Var.a;
            RectF rectF = h39Var.q0;
            float f = h39Var.b0;
            rectF.set(scrollX + f, 0.0f + h39Var.c0, width - f, height - h39Var.d0);
            h39Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<o29> arrayList) {
        lsb lsbVar = this.c;
        lsbVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            o29 o29Var = arrayList.get(i);
            Context context = getContext();
            byte b = o29Var.a;
            p29 p29Var = new p29(this.h, context, b, b == 2 ? (TLRPC.Document) o29Var.c.get(0) : null);
            p29Var.setOnClickListener(new w0(this, i, (byte) 20));
            p29Var.setContentDescription(o29Var.b);
            lsbVar.addView(p29Var, new LinearLayout.LayoutParams(hl.M(34.0f), hl.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
