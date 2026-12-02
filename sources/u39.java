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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class u39 extends HorizontalScrollView {
    public wc8 a;
    public e49 b;
    public final stb c;
    public final Paint d;
    public int e;
    public float f;
    public final /* synthetic */ j49 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u39(j49 j49Var, Activity activity) {
        super(activity);
        this.h = j49Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        stb stbVar = new stb((byte) 12, activity, this);
        this.c = stbVar;
        stbVar.setOrientation(0);
        stbVar.setGravity(16);
        stbVar.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        addView(stbVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i == this.e || i < 0) {
            return;
        }
        stb stbVar = this.c;
        if (i < stbVar.getChildCount()) {
            this.e = i;
            if (!z) {
                this.f = Float.NaN;
            }
            View childAt = stbVar.getChildAt(i);
            int left = childAt.getLeft() - gl.M(30.0f);
            int M = gl.M(30.0f) + childAt.getRight();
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
            stbVar.invalidate();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        wc8 wc8Var = this.a;
        if (wc8Var != null) {
            canvas2 = canvas;
            ((l49) wc8Var.b).k0(canvas2, (u39) wc8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        e49 e49Var = this.b;
        if (e49Var != null) {
            float scrollX = getScrollX();
            float width = getWidth() + getScrollX();
            float height = getHeight();
            l49 l49Var = e49Var.a;
            RectF rectF = l49Var.q0;
            float f = l49Var.b0;
            rectF.set(scrollX + f, 0.0f + l49Var.c0, width - f, height - l49Var.d0);
            l49Var.p0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<s39> arrayList) {
        stb stbVar = this.c;
        stbVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            s39 s39Var = arrayList.get(i);
            Context context = getContext();
            byte b = s39Var.a;
            t39 t39Var = new t39(this.h, context, b, b == 2 ? (TLRPC.Document) s39Var.c.get(0) : null);
            t39Var.setOnClickListener(new w0(this, i, (byte) 21));
            t39Var.setContentDescription(s39Var.b);
            stbVar.addView(t39Var, new LinearLayout.LayoutParams(gl.M(34.0f), gl.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
