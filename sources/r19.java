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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r19 extends HorizontalScrollView {
    public va8 a;
    public z19 b;
    public final qrb c;
    public final Paint d;
    public int e;
    public float f;
    public final /* synthetic */ g29 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r19(g29 g29Var, Activity activity) {
        super(activity);
        this.h = g29Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        qrb qrbVar = new qrb((byte) 12, activity, this);
        this.c = qrbVar;
        qrbVar.setOrientation(0);
        qrbVar.setGravity(16);
        qrbVar.setPadding(hm.L(3.0f), 0, hm.L(3.0f), 0);
        addView(qrbVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i == this.e || i < 0) {
            return;
        }
        qrb qrbVar = this.c;
        if (i < qrbVar.getChildCount()) {
            this.e = i;
            if (!z) {
                this.f = Float.NaN;
            }
            View childAt = qrbVar.getChildAt(i);
            int left = childAt.getLeft() - hm.L(30.0f);
            int L = hm.L(30.0f) + childAt.getRight();
            if (left >= getScrollX()) {
                if (L > getWidth() + getScrollX()) {
                    if (z) {
                        smoothScrollTo(L - getWidth(), 0);
                    } else {
                        scrollTo(L - getWidth(), 0);
                    }
                }
            } else if (z) {
                smoothScrollTo(left, 0);
            } else {
                scrollTo(left, 0);
            }
            qrbVar.invalidate();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        va8 va8Var = this.a;
        if (va8Var != null) {
            canvas2 = canvas;
            ((i29) va8Var.b).k0(canvas2, (r19) va8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        z19 z19Var = this.b;
        if (z19Var != null) {
            float scrollX = getScrollX();
            float width = getWidth() + getScrollX();
            float height = getHeight();
            i29 i29Var = z19Var.a;
            RectF rectF = i29Var.q0;
            float f = i29Var.b0;
            rectF.set(scrollX + f, 0.0f + i29Var.c0, width - f, height - i29Var.d0);
            i29Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<p19> arrayList) {
        qrb qrbVar = this.c;
        qrbVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            p19 p19Var = arrayList.get(i);
            Context context = getContext();
            byte b = p19Var.a;
            q19 q19Var = new q19(this.h, context, b, b == 2 ? (TLRPC.Document) p19Var.c.get(0) : null);
            q19Var.setOnClickListener(new w0(this, i, (byte) 20));
            q19Var.setContentDescription(p19Var.b);
            qrbVar.addView(q19Var, new LinearLayout.LayoutParams(hm.L(34.0f), hm.L(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
