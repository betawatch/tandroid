// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ex1 extends FrameLayout implements c6c {
    private Path a;
    public float b;
    public int c;
    public final boolean d;
    public int e;
    public int f;
    public final View h;
    public dr0 n;

    public ex1(Context context) {
        super(context);
        this.a = new Path();
        this.c = j6c.v0(null, j6c.xi, false);
        this.d = true;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        textView.setAlpha(0.0f);
        textView.setGravity(17);
        textView.setTypeface(cm.o());
        addView(textView, zdf.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setSize(cm.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.0f);
        radialProgressView.setScaleY(0.0f);
        addView(radialProgressView, zdf.d(28, 28.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        View view = new View(context);
        this.h = view;
        int i = j6c.zi;
        Drawable c0 = j6c.c0(j6c.v0(null, i, false), 2, -1);
        i7c M = m7c.M(i);
        view.setBackground(c0);
        m7c.j(view, c0, null, M, null);
        addView(view, zdf.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        setWillNotDraw(false);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.Of));
        hashSet.add(Integer.valueOf(j6c.xi));
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        float height = (getHeight() - cm.M(32.0f)) / 2.0f;
        float max = Math.max((getWidth() - this.f) - cm.M(4.0f), getHeight()) * this.b;
        float M = cm.M(16.0f) + max;
        RectF rectF = cm.P;
        rectF.set(cm.M(14.0f) - max, (cm.M(4.0f) + height) - max, cm.M(6.0f) + this.f + max, (getHeight() - cm.M(12.0f)) + max);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.drawColor(this.e);
        canvas.saveLayerAlpha(rectF, (int) ((1.0f - (Math.min(0.5f, this.b) / 0.5f)) * 255.0f), 31);
        canvas.translate(cm.M(10.0f), height);
        dr0 dr0Var = this.n;
        if (dr0Var != null) {
            dr0Var.setDrawBackgroundDrawable(false);
            this.n.draw(canvas);
            this.n.setDrawBackgroundDrawable(true);
        }
        canvas.restore();
        canvas.translate((1.0f - this.b) * (-cm.M(8.0f)), 0.0f);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int height = getParent() instanceof View ? ((View) getParent()).getHeight() : 0;
        if (height > 0) {
            size = Math.min(size, height);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2)));
    }

    public void setBotMenuButton(dr0 dr0Var) {
        this.n = dr0Var;
        invalidate();
    }

    public void setMeasuredButtonWidth(int i) {
        this.f = i;
        invalidate();
    }

    public void setProgress(float f) {
        this.b = f;
        this.e = lq2.f(f, j6c.v0(null, j6c.Of, false), this.c);
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i).setAlpha(f);
        }
        invalidate();
    }

    @Override // c6c
    public final void updateColors() {
        try {
            if (this.d) {
                this.c = j6c.v0(null, j6c.xi, false);
            }
            if (this.e != 0) {
                this.e = lq2.f(this.b, j6c.v0(null, j6c.Of, false), this.c);
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
