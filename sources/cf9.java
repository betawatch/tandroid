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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cf9 extends HorizontalScrollView {
    public kk8 a;
    public kf9 b;
    public final y6c c;
    public final Paint d;
    public int e;
    public float f;
    public final /* synthetic */ rf9 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf9(rf9 rf9Var, Activity activity) {
        super(activity);
        this.h = rf9Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        y6c y6cVar = new y6c((byte) 12, activity, this);
        this.c = y6cVar;
        y6cVar.setOrientation(0);
        y6cVar.setGravity(16);
        y6cVar.setPadding(cm.M(3.0f), 0, cm.M(3.0f), 0);
        addView(y6cVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i == this.e || i < 0) {
            return;
        }
        y6c y6cVar = this.c;
        if (i < y6cVar.getChildCount()) {
            this.e = i;
            if (!z) {
                this.f = Float.NaN;
            }
            View childAt = y6cVar.getChildAt(i);
            int left = childAt.getLeft() - cm.M(30.0f);
            int M = cm.M(30.0f) + childAt.getRight();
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
            y6cVar.invalidate();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        kk8 kk8Var = this.a;
        if (kk8Var != null) {
            canvas2 = canvas;
            ((tf9) kk8Var.b).r0(canvas2, (cf9) kk8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        kf9 kf9Var = this.b;
        if (kf9Var != null) {
            float scrollX = getScrollX();
            float width = getWidth() + getScrollX();
            float height = getHeight();
            tf9 tf9Var = kf9Var.a;
            RectF rectF = tf9Var.t0;
            float f = tf9Var.e0;
            rectF.set(scrollX + f, 0.0f + tf9Var.f0, width - f, height - tf9Var.g0);
            tf9Var.s0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<af9> arrayList) {
        y6c y6cVar = this.c;
        y6cVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            af9 af9Var = arrayList.get(i);
            Context context = getContext();
            byte b = af9Var.a;
            bf9 bf9Var = new bf9(this.h, context, b, b == 2 ? (TLRPC.Document) af9Var.c.get(0) : null);
            bf9Var.setOnClickListener(new v0(this, i, (byte) 22));
            bf9Var.setContentDescription(af9Var.b);
            y6cVar.addView(bf9Var, new LinearLayout.LayoutParams(cm.M(34.0f), cm.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
