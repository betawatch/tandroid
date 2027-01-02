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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pu1 extends FrameLayout implements xue {
    private Path a;
    public float b;
    public int c;
    public final boolean d;
    public int e;
    public int f;
    public final View h;
    public pq0 n;

    public pu1(Context context) {
        super(context);
        this.a = new Path();
        this.c = eve.v0(null, eve.xi, false);
        this.d = true;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        textView.setAlpha(0.0f);
        textView.setGravity(17);
        textView.setTypeface(pm.o());
        addView(textView, f2i.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setSize(pm.M(18.0f));
        radialProgressView.setAlpha(0.0f);
        radialProgressView.setScaleX(0.0f);
        radialProgressView.setScaleY(0.0f);
        addView(radialProgressView, f2i.d(28, 28.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        View view = new View(context);
        this.h = view;
        int i = eve.zi;
        Drawable d0 = eve.d0(eve.v0(null, i, false), 2, -1);
        bwe M = fwe.M(i);
        view.setBackground(d0);
        fwe.j(view, d0, null, M, null);
        addView(view, f2i.d(-1, -1.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        setWillNotDraw(false);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.Of));
        hashSet.add(Integer.valueOf(eve.xi));
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.save();
        float height = (getHeight() - pm.M(32.0f)) / 2.0f;
        float max = Math.max((getWidth() - this.f) - pm.M(4.0f), getHeight()) * this.b;
        float M = pm.M(16.0f) + max;
        RectF rectF = pm.P;
        rectF.set(pm.M(14.0f) - max, (pm.M(4.0f) + height) - max, pm.M(6.0f) + this.f + max, (getHeight() - pm.M(12.0f)) + max);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.drawColor(this.e);
        canvas.saveLayerAlpha(rectF, (int) ((1.0f - (Math.min(0.5f, this.b) / 0.5f)) * 255.0f), 31);
        canvas.translate(pm.M(10.0f), height);
        pq0 pq0Var = this.n;
        if (pq0Var != null) {
            pq0Var.setDrawBackgroundDrawable(false);
            this.n.draw(canvas);
            this.n.setDrawBackgroundDrawable(true);
        }
        canvas.restore();
        canvas.translate((1.0f - this.b) * (-pm.M(8.0f)), 0.0f);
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

    public void setBotMenuButton(pq0 pq0Var) {
        this.n = pq0Var;
        invalidate();
    }

    public void setMeasuredButtonWidth(int i) {
        this.f = i;
        invalidate();
    }

    public void setProgress(float f) {
        this.b = f;
        this.e = im2.f(f, eve.v0(null, eve.Of, false), this.c);
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i).setAlpha(f);
        }
        invalidate();
    }

    @Override // xue
    public final void updateColors() {
        try {
            if (this.d) {
                this.c = eve.v0(null, eve.xi, false);
            }
            if (this.e != 0) {
                this.e = im2.f(this.b, eve.v0(null, eve.Of, false), this.c);
                invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
