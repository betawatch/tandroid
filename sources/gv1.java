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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gv1 extends FrameLayout implements hqb {
    private Path a;
    public float b;
    public int c;
    public final boolean d;
    public int e;
    public int f;
    public final View h;
    public ep0 n;

    public gv1(Context context) {
        super(context);
        this.a = new Path();
        this.c = pqb.w0(null, pqb.Fi, false);
        this.d = true;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        textView.setAlpha(0.0f);
        textView.setGravity(17);
        textView.setTypeface(gl.o());
        addView(textView, que.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setSize(gl.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.0f);
        radialProgressView.setScaleY(0.0f);
        addView(radialProgressView, que.d(28, 28.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        View view = new View(context);
        this.h = view;
        int i = pqb.Hi;
        Drawable f0 = pqb.f0(pqb.w0(null, i, false), 2, -1);
        jrb M = nrb.M(i);
        view.setBackground(f0);
        nrb.j(view, f0, null, M, null);
        addView(view, que.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        setWillNotDraw(false);
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Uf));
        hashSet.add(Integer.valueOf(pqb.Fi));
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        float height = (getHeight() - gl.M(32.0f)) / 2.0f;
        float max = Math.max((getWidth() - this.f) - gl.M(4.0f), getHeight()) * this.b;
        float M = gl.M(16.0f) + max;
        RectF rectF = gl.P;
        rectF.set(gl.M(14.0f) - max, (gl.M(4.0f) + height) - max, gl.M(6.0f) + this.f + max, (getHeight() - gl.M(12.0f)) + max);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.drawColor(this.e);
        canvas.saveLayerAlpha(rectF, (int) ((1.0f - (Math.min(0.5f, this.b) / 0.5f)) * 255.0f), 31);
        canvas.translate(gl.M(10.0f), height);
        ep0 ep0Var = this.n;
        if (ep0Var != null) {
            ep0Var.setDrawBackgroundDrawable(false);
            this.n.draw(canvas);
            this.n.setDrawBackgroundDrawable(true);
        }
        canvas.restore();
        canvas.translate((1.0f - this.b) * (-gl.M(8.0f)), 0.0f);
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

    public void setBotMenuButton(ep0 ep0Var) {
        this.n = ep0Var;
        invalidate();
    }

    public void setMeasuredButtonWidth(int i) {
        this.f = i;
        invalidate();
    }

    public void setProgress(float f) {
        this.b = f;
        this.e = en2.f(f, pqb.w0(null, pqb.Uf, false), this.c);
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i).setAlpha(f);
        }
        invalidate();
    }

    @Override // hqb
    public final void updateColors() {
        try {
            if (this.d) {
                this.c = pqb.w0(null, pqb.Fi, false);
            }
            if (this.e != 0) {
                this.e = en2.f(this.b, pqb.w0(null, pqb.Uf, false), this.c);
                invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
