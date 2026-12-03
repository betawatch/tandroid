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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class k49 extends HorizontalScrollView {
    public ld8 a;
    public u49 b;
    public final kub c;
    public final Paint d;
    public int e;
    public float f;
    public final /* synthetic */ z49 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k49(z49 z49Var, Activity activity) {
        super(activity);
        this.h = z49Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        kub kubVar = new kub((byte) 12, activity, this);
        this.c = kubVar;
        kubVar.setOrientation(0);
        kubVar.setGravity(16);
        kubVar.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
        addView(kubVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i == this.e || i < 0) {
            return;
        }
        kub kubVar = this.c;
        if (i < kubVar.getChildCount()) {
            this.e = i;
            if (!z) {
                this.f = Float.NaN;
            }
            View childAt = kubVar.getChildAt(i);
            int left = childAt.getLeft() - ol.M(30.0f);
            int M = ol.M(30.0f) + childAt.getRight();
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
            kubVar.invalidate();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        ld8 ld8Var = this.a;
        if (ld8Var != null) {
            canvas2 = canvas;
            ((b59) ld8Var.b).k0(canvas2, (k49) ld8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        u49 u49Var = this.b;
        if (u49Var != null) {
            float scrollX = getScrollX();
            float width = getWidth() + getScrollX();
            float height = getHeight();
            b59 b59Var = u49Var.a;
            RectF rectF = b59Var.q0;
            float f = b59Var.b0;
            rectF.set(scrollX + f, 0.0f + b59Var.c0, width - f, height - b59Var.d0);
            b59Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<i49> arrayList) {
        kub kubVar = this.c;
        kubVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            i49 i49Var = arrayList.get(i);
            Context context = getContext();
            byte b = i49Var.a;
            j49 j49Var = new j49(this.h, context, b, b == 2 ? (TLRPC.Document) i49Var.c.get(0) : null);
            j49Var.setOnClickListener(new w0(this, i, (byte) 21));
            j49Var.setContentDescription(i49Var.b);
            kubVar.addView(j49Var, new LinearLayout.LayoutParams(ol.M(34.0f), ol.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
