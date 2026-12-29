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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ar0 extends View implements rle {
    public final qw9 H;
    public boolean I;
    public int J;
    public ic9 K;
    public int L;
    public int M;
    public final RectF a;
    public final Paint b;
    public final TextPaint c;
    public final xq0 d;
    public final ic9 e;
    public boolean f;
    public float h;
    public String n;
    public StaticLayout r;
    public float s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ar0(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        xq0 xq0Var = new xq0(this);
        this.d = xq0Var;
        ic9 ic9Var = new ic9(R.raw.bot_webview_sheet_to_cross, nm.M(20.0f), nm.M(20.0f));
        this.e = ic9Var;
        this.n = fj6.M0(2131752834, null);
        this.I = true;
        updateColors();
        xq0Var.n = true;
        xq0Var.h = false;
        xq0Var.a(false, 0.0f);
        xq0Var.setCallback(this);
        textPaint.setTypeface(nm.o());
        xq0Var.a.setStrokeCap(Paint.Cap.ROUND);
        xq0Var.l = true;
        int M = nm.M(16.0f);
        int v0 = yle.v0(null, yle.zi, false);
        this.J = v0;
        qw9 h0 = yle.h0(M, M, M, M, 0, v0, v0);
        this.H = h0;
        h0.setCallback(this);
        ic9Var.setCallback(this);
        ic9Var.N(this);
        setContentDescription(fj6.M0(2131754913, "AccDescrBotMenu"));
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.Of));
        hashSet.add(Integer.valueOf(yle.Qf));
        hashSet.add(Integer.valueOf(yle.zi));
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
            float interpolation = i63.f.getInterpolation(this.h);
            if (z && interpolation > 0.0f) {
                this.c.setAlpha((int) (255.0f * interpolation));
            }
            if (this.I) {
                this.a.set(0.0f, 0.0f, mob.g(this.s, nm.M(4.0f), interpolation, nm.M(40.0f)), getMeasuredHeight());
                canvas.drawRoundRect(this.a, nm.M(16.0f), nm.M(16.0f), this.b);
                int v0 = yle.v0(null, yle.zi, false);
                if (v0 != this.J) {
                    qw9 qw9Var = this.H;
                    this.J = v0;
                    yle.G1(qw9Var, v0, true);
                }
                qw9 qw9Var2 = this.H;
                RectF rectF = this.a;
                qw9Var2.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.H.draw(canvas);
            }
            if (this.x) {
                canvas.save();
                canvas.translate(nm.M(9.5f), nm.M(6.0f));
                ic9 ic9Var = this.e;
                ic9Var.setBounds(0, 0, ic9Var.b, ic9Var.c);
                ic9Var.draw(canvas);
                canvas.restore();
                if (ic9Var.m0) {
                    invalidate();
                }
            } else {
                canvas.save();
                canvas.translate(nm.M(8.0f), nm.M(4.0f));
                this.d.draw(canvas);
                canvas.restore();
            }
            if (interpolation > 0.0f) {
                canvas.save();
                canvas.translate(nm.M(34.0f), (getMeasuredHeight() - this.r.getHeight()) / 2.0f);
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
            float M = nm.M(15.0f);
            TextPaint textPaint = this.c;
            textPaint.setTextSize(M);
            this.M = size;
            int i3 = (int) (nm.q.x * 0.6f);
            StaticLayout c = mab.c(oz3.m(this.n, textPaint.getFontMetricsInt(), false, null, 0), textPaint, i3, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, i3, 1, true);
            this.r = c;
            this.s = c.getLineCount() > 0 ? this.r.getLineWidth(0) : 0.0f;
        }
        int M2 = nm.M(40.0f);
        if (this.f) {
            M2 = y69.v(4.0f, (int) this.s, M2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_30));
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
            ic9 ic9Var = this.e;
            ic9Var.stop();
            ic9Var.h = true;
            ic9Var.L(z ? ic9Var.e[0] : 1);
            ic9Var.start();
            this.y = z;
        }
    }

    public void setWebView(boolean z) {
        this.x = z;
        invalidate();
    }

    @Override // rle
    public final void updateColors() {
        TextPaint textPaint = this.c;
        try {
            this.b.setColor(yle.v0(null, yle.Of, false));
            int v0 = yle.v0(null, yle.Qf, false);
            xq0 xq0Var = this.d;
            xq0Var.k = v0;
            xq0Var.j = v0;
            ic9 ic9Var = this.e;
            if (ic9Var != null && (ic9Var != this.K || v0 != this.L)) {
                this.K = ic9Var;
                this.L = v0;
                ic9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            int alpha = textPaint.getAlpha();
            textPaint.setColor(v0);
            if (alpha != 255) {
                textPaint.setAlpha(alpha);
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.H == drawable;
    }
}
