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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pq0 extends View implements xue {
    public final km9 H;
    public boolean I;
    public int J;
    public n39 K;
    public int L;
    public int M;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final mq0 d;
    public final n39 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public pq0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        mq0 mq0Var = new mq0(this);
        this.d = mq0Var;
        n39 n39Var = new n39(R.raw.bot_webview_sheet_to_cross, pm.M(20.0f), pm.M(20.0f));
        this.e = n39Var;
        this.n = md6.M0(2131752834, null);
        this.I = true;
        updateColors();
        mq0Var.n = true;
        mq0Var.h = false;
        mq0Var.a(false, 0.0f);
        mq0Var.setCallback(this);
        textPaint.setTypeface(pm.o());
        mq0Var.a.setStrokeCap(Paint.Cap.ROUND);
        mq0Var.l = true;
        int M = pm.M(16.0f);
        int v0 = eve.v0(null, eve.zi, false);
        this.J = v0;
        km9 h0 = eve.h0(M, M, M, M, 0, v0, v0);
        this.H = h0;
        h0.setCallback(this);
        n39Var.setCallback(this);
        n39Var.N(this);
        setContentDescription(md6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.Of));
        hashSet.add(Integer.valueOf(eve.Qf));
        hashSet.add(Integer.valueOf(eve.zi));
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
            float interpolation = q33.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.I) {
                this.a.set(0.0f, 0.0f, dja.v(this.s, pm.M(4.0f), interpolation, pm.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, pm.M(16.0f), pm.M(16.0f), this.b);
                int v0 = eve.v0(null, eve.zi, false);
                if (v0 != this.J) {
                    km9 km9Var = this.H;
                    this.J = v0;
                    eve.G1(km9Var, v0, true);
                }
                km9 km9Var2 = this.H;
                RectF rectF = this.a;
                km9Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.H.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(pm.M(9.5f), pm.M(6.0f));
                n39 n39Var = this.e;
                n39Var.setBounds(0, 0, n39Var.b, n39Var.c);
                n39Var.draw(canvas);
                canvas.restore();
                if (n39Var.m0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(pm.M(8.0f), pm.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(pm.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
                this.r.draw(canvas);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.H.setState(getDrawableState());
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.H.jumpToCurrentState();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.M != size || this.r == null) {
            this.d.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            float M = pm.M(15.0f);
            TextPaint textPaint = this.c;
            textPaint.setTextSize(M);
            this.M = size;
            int i3 = (int) (pm.q.x * 0.6f);
            StaticLayout c = pya.c(lw3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0), textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            this.s = c.getLineCount() > 0 ? this.r.getLineWidth(0) : 0.0f;
        }
        int M2 = pm.M(40.0f);
        if (this.f) {
            M2 = s98.u(4.0f, (int) this.s, M2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
    }

    public void setDrawBackgroundDrawable(boolean z) {
        this.I = z;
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
            n39 n39Var = this.e;
            n39Var.stop();
            n39Var.h = true;
            n39Var.L(z ? n39Var.e[0] : 1);
            n39Var.start();
            this.y = z;
        }
    }

    public void setWebView(boolean z) {
        this.x = z;
        invalidate();
    }

    @Override // xue
    public final void updateColors() {
        TextPaint textPaint = this.c;
        try {
            this.b.setColor(eve.v0(null, eve.Of, false));
            int v0 = eve.v0(null, eve.Qf, false);
            mq0 mq0Var = this.d;
            mq0Var.k = v0;
            mq0Var.j = v0;
            n39 n39Var = this.e;
            if (n39Var != null && (n39Var != this.K || v0 != this.L)) {
                this.K = n39Var;
                this.L = v0;
                n39Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(v0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.H == drawable;
    }
}
