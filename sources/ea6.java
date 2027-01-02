// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ea6 extends ViewGroup {
    public int H;
    public boolean I;
    public final /* synthetic */ fa6 J;
    public final long a;
    public boolean b;
    public long c;
    public final ImageReceiver d;
    public final TextView e;
    public final xo3 f;
    public final Paint h;
    public final un n;
    public final un r;
    public final RectF s;
    private final Path w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea6(fa6 fa6Var, Context context, long j) {
        super(context);
        this.J = fa6Var;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        Paint paint = new Paint(1);
        this.h = paint;
        q33 q33Var = q33.h;
        this.n = new un(this, 0L, 320L, q33Var);
        this.r = new un(this, 0L, 320L, q33Var);
        this.s = new RectF();
        this.w = new Path();
        this.a = j;
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setIncludeFontPadding(false);
        addView(textView);
        xo3 xo3Var = new xo3(textView);
        this.f = xo3Var;
        xo3Var.c(-9717249, -1, true);
        imageReceiver.o0(pm.M(11.0f));
        paint.setColor(-13946053);
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = false;
        float f = this.n.f(false, this.y);
        float f2 = this.r.f(false, this.H);
        RectF rectF = this.s;
        float f3 = 0.0f;
        rectF.set(0.0f, 0.0f, f, f2);
        this.w.rewind();
        this.w.addRoundRect(rectF, pm.M(14.0f), pm.M(14.0f), Path.Direction.CW);
        canvas.drawPath(this.w, this.h);
        if (Build.VERSION.SDK_INT >= 29) {
            fa6 fa6Var = this.J;
            if (fa6Var.b != null && canvas.isHardwareAccelerated()) {
                View view = this;
                float f4 = 0.0f;
                while (true) {
                    if (view == fa6Var.d) {
                        z = true;
                        break;
                    }
                    f3 += view.getX();
                    f4 += view.getY();
                    Object parent = view.getParent();
                    if (!(parent instanceof View)) {
                        break;
                    } else {
                        view = (View) parent;
                    }
                }
                if (z) {
                    canvas.save();
                    canvas.clipPath(this.w);
                    canvas.translate(-f3, -f4);
                    float f5 = fa6Var.c;
                    canvas.scale(f5, f5);
                    canvas.drawRenderNode(fa6Var.b);
                    canvas.restore();
                }
            }
        }
        canvas.save();
        canvas.clipPath(this.w);
        super.dispatchDraw(canvas);
        canvas.restore();
        this.d.g(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextView textView = this.e;
        Layout layout = textView.getLayout();
        int M = pm.M(19.0f);
        int i5 = 0;
        if (layout != null && layout.getLineCount() > 0) {
            i5 = layout.getLineBaseline(0);
        }
        int i6 = M - i5;
        textView.layout(pm.M(32.0f), i6, textView.getMeasuredWidth() + pm.M(32.0f), textView.getMeasuredHeight() + i6);
        this.d.g0(pm.M(4.0f), pm.M(3.0f), pm.M(22.0f), pm.M(22.0f));
        setPivotX(0.0f);
        setPivotY(i4 - i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, size - pm.M(44.0f)), TLObject.FLAG_31);
        TextView textView = this.e;
        textView.measure(makeMeasureSpec, 0);
        this.y = pm.M(44.0f) + textView.getMeasuredWidth();
        int g = tm6.g(8.0f, textView.getMeasuredHeight(), pm.M(28.0f));
        this.H = g;
        setMeasuredDimension(size, g);
        if (!this.I) {
            this.I = true;
            this.n.f(true, this.y);
            this.r.f(true, this.H);
        }
        invalidate();
    }
}
