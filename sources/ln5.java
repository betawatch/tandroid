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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ln5 extends HorizontalScrollView {
    public static final RectF w = new RectF();
    public final ewb a;
    public final fn b;
    public final fn c;
    public final LinearLayout d;
    public final Paint e;
    public final TextPaint f;
    public boolean h;
    public int n;
    private final Path r;
    private final Path s;

    public ln5(Context context, ewb ewbVar) {
        super(context);
        final byte b = 1;
        this.e = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.r = new Path();
        this.s = new Path();
        this.a = ewbVar;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        final byte b2 = 0;
        linearLayout.setLayerType(0, null);
        linearLayout.setOrientation(0);
        addView(linearLayout, b1f.x(-1, -1, 8388611));
        textPaint.setTextSize(am.M(13.0f));
        textPaint.setTypeface(am.o());
        fn fnVar = new fn(new Runnable(this) { // from class: kn5
            public final /* synthetic */ ln5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                ln5 ln5Var = this.b;
                switch (b3) {
                    case 0:
                        ln5Var.invalidate();
                        LinearLayout linearLayout2 = ln5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                    default:
                        ln5Var.invalidate();
                        LinearLayout linearLayout3 = ln5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                }
            }
        });
        this.b = fnVar;
        fnVar.g = 180L;
        fn fnVar2 = new fn(new Runnable(this) { // from class: kn5
            public final /* synthetic */ ln5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                int i = 0;
                ln5 ln5Var = this.b;
                switch (b3) {
                    case 0:
                        ln5Var.invalidate();
                        LinearLayout linearLayout2 = ln5Var.d;
                        linearLayout2.invalidate();
                        while (i < linearLayout2.getChildCount()) {
                            linearLayout2.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                    default:
                        ln5Var.invalidate();
                        LinearLayout linearLayout3 = ln5Var.d;
                        linearLayout3.invalidate();
                        while (i < linearLayout3.getChildCount()) {
                            linearLayout3.getChildAt(i).invalidate();
                            i++;
                        }
                        break;
                }
            }
        });
        this.c = fnVar2;
        fnVar2.g = 180L;
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
    }

    public final void a(int i, boolean z) {
        this.n = i;
        LinearLayout linearLayout = this.d;
        boolean z2 = !z;
        this.b.e(z2, linearLayout.getChildAt(i).getLeft());
        this.c.e(z2, linearLayout.getChildAt(i).getRight());
    }

    public final void b(ArrayList arrayList, sk7 sk7Var) {
        LinearLayout linearLayout = this.d;
        linearLayout.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            CharSequence charSequence = (CharSequence) arrayList.get(i);
            vb vbVar = new vb(getContext(), (byte) 16);
            vbVar.setDrawingCacheEnabled(false);
            vbVar.setOnClickListener(new te((Object) this, i, (Object) sk7Var, (byte) 8));
            vbVar.setPadding(am.M(12.0f), am.M(5.0f), am.M(12.0f), am.M(5.0f));
            LinearLayout.LayoutParams o = b1f.o(-2, -2);
            if (i < arrayList.size() - 1) {
                o.rightMargin = am.M(4.0f);
            }
            vbVar.b = new ysb(charSequence, this.f);
            linearLayout.addView(vbVar, o);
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
        float M = am.M(13.0f);
        float M2 = am.M(13.0f);
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, M, M2, direction);
        this.r.close();
        this.s.rewind();
        Path path2 = this.s;
        LinearLayout linearLayout = this.d;
        path2.addRect(0.0f, 0.0f, linearLayout.getMeasuredWidth(), getMeasuredHeight(), direction);
        this.s.addRoundRect(rectF, am.M(13.0f), am.M(13.0f), Path.Direction.CCW);
        this.s.close();
        boolean z = this.h;
        ewb ewbVar = this.a;
        int r1 = z ? jwb.r1(0.1f, jwb.w0(jwb.Di, ewbVar)) : jwb.w0(jwb.y6, ewbVar) & 520093695;
        Paint paint = this.e;
        paint.setColor(r1);
        canvas.drawPath(this.r, paint);
        int w0 = jwb.w0(jwb.y6, ewbVar);
        TextPaint textPaint = this.f;
        textPaint.setColor(w0);
        canvas.save();
        canvas.clipPath(this.s);
        super.dispatchDraw(canvas);
        canvas.restore();
        textPaint.setColor(this.h ? jwb.w0(jwb.Di, ewbVar) : jwb.w0(jwb.Y8, ewbVar));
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
