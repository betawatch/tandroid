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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l99 extends HorizontalScrollView {
    public ve8 a;
    public u99 b;
    public final mme c;
    public final Paint d;
    public int e;
    public float f;
    public final /* synthetic */ z99 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l99(z99 z99Var, Activity activity) {
        super(activity);
        this.h = z99Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        mme mmeVar = new mme((byte) 13, activity, this);
        this.c = mmeVar;
        mmeVar.setOrientation(0);
        mmeVar.setGravity(16);
        mmeVar.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        addView(mmeVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i == this.e || i < 0) {
            return;
        }
        mme mmeVar = this.c;
        if (i < mmeVar.getChildCount()) {
            this.e = i;
            if (!z) {
                this.f = Float.NaN;
            }
            View childAt = mmeVar.getChildAt(i);
            int left = childAt.getLeft() - nm.M(30.0f);
            int M = nm.M(30.0f) + childAt.getRight();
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
            mmeVar.invalidate();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        ve8 ve8Var = this.a;
        if (ve8Var != null) {
            canvas2 = canvas;
            ((ba9) ve8Var.b).s0(canvas2, (l99) ve8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        u99 u99Var = this.b;
        if (u99Var != null) {
            float scrollX = getScrollX();
            float width = getWidth() + getScrollX();
            float height = getHeight();
            ba9 ba9Var = u99Var.a;
            RectF rectF = ba9Var.t0;
            float f = ba9Var.e0;
            rectF.set(scrollX + f, 0.0f + ba9Var.f0, width - f, height - ba9Var.g0);
            ba9Var.s0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<j99> arrayList) {
        mme mmeVar = this.c;
        mmeVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            j99 j99Var = arrayList.get(i);
            Context context = getContext();
            byte b = j99Var.a;
            k99 k99Var = new k99(this.h, context, b, b == 2 ? (TLRPC.Document) j99Var.c.get(0) : null);
            k99Var.setOnClickListener(new v0(this, i, (byte) 22));
            k99Var.setContentDescription(j99Var.b);
            mmeVar.addView(k99Var, new LinearLayout.LayoutParams(nm.M(34.0f), nm.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
