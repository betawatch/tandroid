// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lpf extends View {
    public ShapeDrawable a;
    public Drawable b;
    public StaticLayout c;
    public TextPaint d;
    public long e;
    public float f;
    public float h;
    public boolean n;
    public int r;

    public final void a(boolean z) {
        this.n = z;
        invalidate();
    }

    public final void b() {
        int i;
        Drawable drawable = this.b;
        this.d.setColor(eve.v0(null, eve.ag, false));
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            i = eve.bg;
            eve.B1(eve.v0(null, i, false), shapeDrawable);
        } else {
            int M = pm.M(5.0f);
            i = eve.bg;
            this.a = eve.Z(M, eve.v0(null, i, false));
        }
        int v0 = eve.v0(null, i, false);
        if (v0 != this.r || drawable.getColorFilter() == null) {
            this.r = v0;
            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable = this.b;
        if (this.c != null) {
            boolean z = this.n;
            float f = this.h;
            if (!z) {
                if (f != 0.0f) {
                    float f2 = f - 0.12f;
                    this.h = f2;
                    if (f2 < 0.0f) {
                        this.h = 0.0f;
                    }
                    invalidate();
                }
                if (this.h == 0.0f) {
                    return;
                }
            } else if (f != 1.0f) {
                float f3 = f + 0.12f;
                this.h = f3;
                if (f3 > 1.0f) {
                    this.h = 1.0f;
                }
                invalidate();
            }
            float f4 = this.h;
            int i = (int) ((f4 > 0.5f ? 1.0f : f4 / 0.5f) * 255.0f);
            canvas.save();
            float f5 = this.h;
            canvas.scale(f5, f5, this.f, getMeasuredHeight());
            canvas.translate(this.f - (this.c.getWidth() / 2.0f), 0.0f);
            this.a.setBounds(-pm.M(8.0f), 0, pm.M(8.0f) + this.c.getWidth(), (int) (pm.O(4.0f) + this.c.getHeight()));
            drawable.setBounds(op1.z(2, this.c.getWidth() / 2, drawable), (int) (pm.O(4.0f) + this.c.getHeight()), op1.w(2, this.c.getWidth() / 2, drawable), drawable.getIntrinsicHeight() + ((int) (pm.O(4.0f) + this.c.getHeight())));
            drawable.setAlpha(i);
            this.a.setAlpha(i);
            this.d.setAlpha(i);
            drawable.draw(canvas);
            this.a.draw(canvas);
            canvas.translate(0.0f, pm.O(1.0f));
            this.c.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.b.getIntrinsicHeight() + pm.M(4.0f) + this.c.getHeight(), TLObject.FLAG_30));
    }

    public void setCx(float f) {
        this.f = f;
        invalidate();
    }

    public void setTime(int i) {
        long j = i;
        if (j != this.e) {
            this.e = j;
            String h0 = pm.h0(i, false, false);
            TextPaint textPaint = this.d;
            this.c = new StaticLayout(h0, textPaint, (int) textPaint.measureText(h0), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        }
    }
}
