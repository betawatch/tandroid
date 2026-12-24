// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rdc extends Drawable {
    public final TextPaint a;
    public final Paint b;
    public StaticLayout c;
    public float d;
    public int e;
    public int f;
    public Drawable g;
    public int h;
    public final Context i;
    public final h8c j;
    public boolean k;
    public boolean l;
    public boolean m;
    public ColorFilter n;

    public rdc(Context context, h8c h8cVar) {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        this.b = new Paint(1);
        Paint paint = new Paint(1);
        this.d = 0.0f;
        this.e = 0;
        this.f = -1;
        this.i = context;
        this.j = h8cVar;
        textPaint.setTypeface(cn.r1("fonts/rcondensedbold.ttf"));
        paint.setStrokeWidth(cn.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
    }

    public static rdc a(int i) {
        rdc rdcVar = new rdc(a.b, null);
        rdcVar.b(i);
        rdcVar.l = true;
        return rdcVar;
    }

    public final void b(int i) {
        String valueOf;
        if (this.f != i) {
            this.f = i;
            boolean z = this.m;
            Context context = this.i;
            if (z) {
                this.g = context.getDrawable(R.drawable.msg_autodelete_badge2).mutate();
            } else {
                Drawable mutate = context.getDrawable(i == 0 ? R.drawable.msg_mini_autodelete : R.drawable.msg_mini_autodelete_empty).mutate();
                this.g = mutate;
                mutate.setColorFilter(this.n);
            }
            invalidateSelf();
            int i2 = this.f;
            if (i2 >= 1 && i2 < 60) {
                valueOf = String.valueOf(i);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(xo6.M0(2131745247, null));
                }
            } else if (i2 >= 60 && i2 < 3600) {
                valueOf = String.valueOf(i / 60);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(xo6.M0(2131745249, null));
                }
            } else if (i2 >= 3600 && i2 < 86400) {
                valueOf = String.valueOf((i / 60) / 60);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(xo6.M0(2131745250, null));
                }
            } else if (i2 >= 86400 && i2 < 604800) {
                valueOf = String.valueOf(((i / 60) / 60) / 24);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(xo6.M0(2131745251, null));
                }
            } else if (i2 < 2678400) {
                valueOf = String.valueOf((((i / 60) / 60) / 24) / 7);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(xo6.M0(2131745246, null));
                } else if (valueOf.length() > 2) {
                    valueOf = "c";
                }
            } else if (i2 < 31449600) {
                valueOf = String.valueOf((((i / 60) / 60) / 24) / 30);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(xo6.M0(2131745248, null));
                }
            } else {
                valueOf = String.valueOf((((i / 60) / 60) / 24) / 364);
                if (valueOf.length() < 2) {
                    valueOf = valueOf.concat(xo6.M0(2131745245, null));
                }
            }
            String str = valueOf;
            float M = cn.M(11.0f);
            TextPaint textPaint = this.a;
            textPaint.setTextSize(M);
            float measureText = textPaint.measureText(str);
            this.d = measureText;
            if (measureText > cn.M(13.0f)) {
                textPaint.setTextSize(cn.M(9.0f));
                this.d = textPaint.measureText(str);
            }
            if (this.d > cn.M(13.0f)) {
                textPaint.setTextSize(cn.M(6.0f));
                this.d = textPaint.measureText(str);
            }
            try {
                StaticLayout staticLayout = new StaticLayout(str, textPaint, (int) Math.ceil(this.d), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.c = staticLayout;
                this.e = staticLayout.getHeight();
            } catch (Exception e) {
                this.c = null;
                tk4.g(e, true);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int M = cn.M(23.0f);
        int M2 = cn.M(23.0f);
        boolean z = this.m;
        Paint paint = this.b;
        TextPaint textPaint = this.a;
        h8c h8cVar = this.j;
        if (z) {
            textPaint.setColor(-1);
        } else if (this.l) {
            textPaint.setColor(l8c.u0(l8c.z8, h8cVar));
        } else {
            if (!this.k) {
                paint.setColor(l8c.u0(l8c.m8, h8cVar));
            }
            textPaint.setColor(l8c.u0(l8c.u8, h8cVar));
        }
        if (this.g != null) {
            if (!this.l && !this.m) {
                canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), getBounds().width() / 2.0f, paint);
                int u0 = l8c.u0(l8c.u8, h8cVar);
                if (this.h != u0) {
                    this.h = u0;
                    this.g.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
            }
            if (this.m) {
                this.g.setBounds(getBounds().left, getBounds().top, this.g.getIntrinsicWidth() + getBounds().left, this.g.getIntrinsicHeight() + getBounds().top);
                this.g.draw(canvas);
            } else {
                Rect rect = cn.Q;
                rect.set(getBounds().centerX() - cn.M(10.5f), getBounds().centerY() - cn.M(10.5f), this.g.getIntrinsicWidth() + (getBounds().centerX() - cn.M(10.5f)), this.g.getIntrinsicHeight() + (getBounds().centerY() - cn.M(10.5f)));
                this.g.setBounds(rect);
                this.g.draw(canvas);
            }
        }
        if (this.f == 0 || this.c == null) {
            return;
        }
        int i = cn.p != 3.0f ? 0 : -1;
        canvas.save();
        if (this.m) {
            canvas.translate((float) (((getBounds().width() / 2) - Math.ceil(this.d / 2.0f)) + i), (getBounds().height() - this.e) / 2.0f);
            this.c.draw(canvas);
        } else {
            canvas.translate(((int) ((M / 2) - Math.ceil(this.d / 2.0f))) + i, (M2 - this.e) / 2.0f);
            this.c.draw(canvas);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return cn.M(23.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return cn.M(23.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.n = colorFilter;
        if (this.l) {
            this.g.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }
}
