// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class lq0 extends View implements h0c {
    public final tx9 E;
    public boolean F;
    public int G;
    public cd9 H;
    public int I;
    public int J;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final iq0 d;
    public final cd9 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public lq0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        iq0 iq0Var = new iq0(this);
        this.d = iq0Var;
        cd9 cd9Var = new cd9(R.raw.bot_webview_sheet_to_cross, bm.M(20.0f), bm.M(20.0f));
        this.e = cd9Var;
        this.n = wi6.M0(2131752866, null);
        this.F = true;
        updateColors();
        iq0Var.n = true;
        iq0Var.h = false;
        iq0Var.a(false, 0.0f);
        iq0Var.setCallback(this);
        textPaint.setTypeface(bm.o());
        iq0Var.a.setStrokeCap(Paint.Cap.ROUND);
        iq0Var.l = true;
        int M = bm.M(16.0f);
        int v0 = p0c.v0(null, p0c.zi, false);
        this.G = v0;
        tx9 h0 = p0c.h0(M, M, M, M, 0, v0, v0);
        this.E = h0;
        h0.setCallback(this);
        cd9Var.setCallback(this);
        cd9Var.N(this);
        setContentDescription(wi6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.Of));
        hashSet.add(Integer.valueOf(p0c.Qf));
        hashSet.add(Integer.valueOf(p0c.zi));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        if (this.r != null) {
            boolean z2 = this.f;
            float f = this.h;
            if (z2) {
                if (f != 1.0f) {
                    float f2 = f + 0.10666667f;
                    this.h = f2;
                    if (f2 > 1.0f) {
                        this.h = 1.0f;
                    } else {
                        invalidate();
                    }
                    z = true;
                }
                z = false;
            } else {
                if (f != 0.0f) {
                    float f3 = f - 0.10666667f;
                    this.h = f3;
                    if (f3 < 0.0f) {
                        this.h = 0.0f;
                    } else {
                        invalidate();
                    }
                    z = true;
                }
                z = false;
            }
            float interpolation = a73.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.F) {
                this.a.set(0.0f, 0.0f, nu9.v(this.s, bm.M(4.0f), interpolation, bm.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, bm.M(16.0f), bm.M(16.0f), this.b);
                int v0 = p0c.v0(null, p0c.zi, false);
                if (v0 != this.G) {
                    tx9 tx9Var = this.E;
                    this.G = v0;
                    p0c.F1(tx9Var, v0, true);
                }
                tx9 tx9Var2 = this.E;
                RectF rectF = this.a;
                tx9Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.E.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(bm.M(9.5f), bm.M(6.0f));
                cd9 cd9Var = this.e;
                cd9Var.setBounds(0, 0, cd9Var.b, cd9Var.c);
                cd9Var.draw(canvas);
                canvas.restore();
                if (cd9Var.j0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(bm.M(8.0f), bm.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(bm.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
                this.r.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.E.setState(getDrawableState());
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.E.jumpToCurrentState();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.J != size || this.r == null) {
            this.d.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            float M = bm.M(15.0f);
            TextPaint textPaint = this.c;
            textPaint.setTextSize(M);
            this.J = size;
            int i3 = (int) (bm.q.x * 0.6f);
            StaticLayout c = gcb.c(sy3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0), textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            this.s = c.getLineCount() > 0 ? this.r.getLineWidth(0) : 0.0f;
        }
        int M2 = bm.M(40.0f);
        if (this.f) {
            M2 = nu9.w(4.0f, (int) this.s, M2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
    }

    public void setDrawBackgroundDrawable(boolean z) {
        this.F = z;
        invalidate();
    }

    public void setOpened(boolean z) {
        if (this.w != z) {
            this.w = z;
        }
        if (!this.x) {
            this.d.a(true, z ? 1.0f : 0.0f);
            return;
        }
        if (this.y != z) {
            cd9 cd9Var = this.e;
            cd9Var.stop();
            cd9Var.h = true;
            cd9Var.L(z ? cd9Var.e[0] : 1);
            cd9Var.start();
            this.y = z;
        }
    }

    public void setWebView(boolean z) {
        this.x = z;
        invalidate();
    }

    @Override // h0c
    public final void updateColors() {
        TextPaint textPaint = this.c;
        try {
            this.b.setColor(p0c.v0(null, p0c.Of, false));
            int v0 = p0c.v0(null, p0c.Qf, false);
            iq0 iq0Var = this.d;
            iq0Var.k = v0;
            iq0Var.j = v0;
            cd9 cd9Var = this.e;
            if (cd9Var != null && (cd9Var != this.H || v0 != this.I)) {
                this.H = cd9Var;
                this.I = v0;
                cd9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(v0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.E == drawable;
    }
}
