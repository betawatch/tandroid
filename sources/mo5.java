// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mo5 extends HorizontalScrollView {
    public static final RectF w = new RectF();
    public final wie a;
    public final sn b;
    public final sn c;
    public final LinearLayout d;
    public final Paint e;
    public final TextPaint f;
    public boolean h;
    public int n;
    private final Path r;
    private final Path s;

    public mo5(Context context, wie wieVar) {
        super(context);
        final byte b = 1;
        this.e = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.r = new Path();
        this.s = new Path();
        this.a = wieVar;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        final byte b2 = 0;
        linearLayout.setLayerType(0, null);
        linearLayout.setOrientation(0);
        addView(linearLayout, nqh.x(-1, -1, 8388611));
        textPaint.setTextSize(nm.M(13.0f));
        textPaint.setTypeface(nm.o());
        sn snVar = new sn(new Runnable(this) { // from class: lo5
            public final /* synthetic */ mo5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                mo5 mo5Var = this.b;
                switch (b3) {
                    case 0:
                        mo5Var.invalidate();
                        LinearLayout linearLayout2 = mo5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                    default:
                        mo5Var.invalidate();
                        LinearLayout linearLayout3 = mo5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                }
            }
        });
        this.b = snVar;
        snVar.g = 180L;
        sn snVar2 = new sn(new Runnable(this) { // from class: lo5
            public final /* synthetic */ mo5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                int i = 0;
                mo5 mo5Var = this.b;
                switch (b3) {
                    case 0:
                        mo5Var.invalidate();
                        LinearLayout linearLayout2 = mo5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                    default:
                        mo5Var.invalidate();
                        LinearLayout linearLayout3 = mo5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                }
            }
        });
        this.c = snVar2;
        snVar2.g = 180L;
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
    }

    public final void a(int i, boolean z) {
        this.n = i;
        LinearLayout linearLayout = this.d;
        boolean z2 = !z;
        this.b.f(z2, linearLayout.getChildAt(i).getLeft());
        this.c.f(z2, linearLayout.getChildAt(i).getRight());
    }

    public final void b(ArrayList arrayList, ql7 ql7Var) {
        LinearLayout linearLayout = this.d;
        linearLayout.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            CharSequence charSequence = (CharSequence) arrayList.get(i);
            ub ubVar = new ub(getContext(), (byte) 17);
            ubVar.setDrawingCacheEnabled(false);
            ubVar.setOnClickListener(new yf((Object) this, i, (Object) ql7Var, (byte) 8));
            ubVar.setPadding(nm.M(12.0f), nm.M(5.0f), nm.M(12.0f), nm.M(5.0f));
            LinearLayout.LayoutParams o = nqh.o(-2, -2);
            if (i < arrayList.size() - 1) {
                o.rightMargin = nm.M(4.0f);
            }
            ubVar.b = new qfe(charSequence, this.f);
            linearLayout.addView(ubVar, o);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float c = this.b.c();
        float c2 = this.c.c();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = w;
        rectF.set(c, 0.0f, c2, measuredHeight);
        this.r.rewind();
        Path path = this.r;
        float M = nm.M(13.0f);
        float M2 = nm.M(13.0f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, M, M2, direction);
        this.r.close();
        this.s.rewind();
        Path path2 = this.s;
        LinearLayout linearLayout = this.d;
        path2.addRect(0.0f, 0.0f, linearLayout.getMeasuredWidth(), getMeasuredHeight(), direction);
        this.s.addRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), Path.Direction.CCW);
        this.s.close();
        boolean z = this.h;
        wie wieVar = this.a;
        int q1 = z ? aje.q1(0.1f, aje.u0(aje.xi, wieVar)) : aje.u0(aje.s6, wieVar) & 520093695;
        Paint paint = this.e;
        paint.setColor(q1);
        canvas.drawPath(this.r, paint);
        int u0 = aje.u0(aje.s6, wieVar);
        TextPaint textPaint = this.f;
        textPaint.setColor(u0);
        canvas.save();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
        textPaint.setColor(this.h ? aje.u0(aje.xi, wieVar) : aje.u0(aje.S8, wieVar));
        canvas.save();
        canvas.clipPath(this.r);
        for (int i = 0; i < linearLayout.getChildCount(); i++) {
            View childAt = linearLayout.getChildAt(i);
            if (rectF.right >= childAt.getLeft() && rectF.left <= childAt.getRight()) {
                canvas.save();
                canvas.translate(childAt.getLeft(), childAt.getTop());
                childAt.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a(this.n, false);
    }

    public void setAccent(boolean z) {
        this.h = z;
    }
}
