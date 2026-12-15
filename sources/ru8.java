// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ru8 extends FrameLayout implements oxb {
    public static final /* synthetic */ int f = 0;
    public final mf0 a;
    public final qu8 b;
    public final Paint c;
    public boolean d;
    public final ad0 e;

    public ru8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new ad0((rxb) null);
        mf0 mf0Var = new mf0(getContext());
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(f2));
        qu8 qu8Var = new qu8(context);
        TextPaint textPaint = new TextPaint(1);
        qu8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = vxb.U6;
        textPaint.setColor(vxb.v0(null, i, false));
        ms9.o(textPaint, bm.M(11.5f));
        this.b = qu8Var;
        qu8Var.setAlpha(0.0f);
        addView(mf0Var, x2f.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(qu8Var, x2f.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(vxb.v0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - bm.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // oxb
    public final void updateColors() {
        try {
            this.c.setColor(vxb.v0(null, vxb.U6, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
