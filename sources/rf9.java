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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rf9 extends HorizontalScrollView {
    public hk8 a;
    public zf9 b;
    public final tqd c;
    public final Paint d;
    public int e;
    public float f;
    public final /* synthetic */ gg9 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf9(gg9 gg9Var, Activity activity) {
        super(activity);
        this.h = gg9Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        tqd tqdVar = new tqd((byte) 12, activity, this);
        this.c = tqdVar;
        tqdVar.setOrientation(0);
        tqdVar.setGravity(16);
        tqdVar.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
        addView(tqdVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i == this.e || i < 0) {
            return;
        }
        tqd tqdVar = this.c;
        if (i < tqdVar.getChildCount()) {
            this.e = i;
            if (!z) {
                this.f = Float.NaN;
            }
            View childAt = tqdVar.getChildAt(i);
            int left = childAt.getLeft() - an.M(30.0f);
            int M = an.M(30.0f) + childAt.getRight();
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
            tqdVar.invalidate();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        hk8 hk8Var = this.a;
        if (hk8Var != null) {
            canvas2 = canvas;
            ((ig9) hk8Var.c).s0(canvas2, (rf9) hk8Var.b, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        zf9 zf9Var = this.b;
        if (zf9Var != null) {
            float scrollX = getScrollX();
            float width = getWidth() + getScrollX();
            float height = getHeight();
            ig9 ig9Var = zf9Var.a;
            RectF rectF = ig9Var.t0;
            float f = ig9Var.e0;
            rectF.set(scrollX + f, 0.0f + ig9Var.f0, width - f, height - ig9Var.g0);
            ig9Var.s0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<pf9> arrayList) {
        tqd tqdVar = this.c;
        tqdVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            pf9 pf9Var = arrayList.get(i);
            Context context = getContext();
            byte b = pf9Var.a;
            qf9 qf9Var = new qf9(this.h, context, b, b == 2 ? (TLRPC.Document) pf9Var.c.get(0) : null);
            qf9Var.setOnClickListener(new v0(this, i, (byte) 22));
            qf9Var.setContentDescription(pf9Var.b);
            tqdVar.addView(qf9Var, new LinearLayout.LayoutParams(an.M(34.0f), an.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
