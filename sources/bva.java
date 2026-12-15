// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bva extends View implements nb4 {
    public final on0 E;
    public int F;
    public int G;
    public int H;
    public final yua a;
    public final int b;
    public final ava c;
    public final zua d;
    public final Drawable e;
    public final nk2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final on0 x;
    public final on0 y;

    public bva(Context context, yua yuaVar, int i, String str, ava avaVar, zua zuaVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        f73 f73Var = f73.h;
        this.x = new on0(0, this, f73Var, 380L, true);
        this.y = new on0(1, this, f73Var, 250L, false);
        this.E = new on0(2, this, f73Var, 380L, true);
        this.a = yuaVar;
        this.b = i;
        this.c = avaVar;
        this.d = zuaVar;
        this.s = str;
        this.e = context.getDrawable(R.drawable.ic_ab_done).mutate();
        nk2 nk2Var = new nk2(bm.M(18.0f), bm.M(2.0f), -1);
        this.f = nk2Var;
        nk2Var.setCallback(this);
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.M(15.0f));
        d();
        CharSequence charSequence = this.s;
        this.w = charSequence != null ? textPaint.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        setContentDescription(str);
        setOnClickListener(new jra(this, (byte) 2));
    }

    public final void a(boolean z, boolean z2) {
        ob4 ob4Var;
        on0 on0Var = this.x;
        if (on0Var.f == z && (z2 || (ob4Var = on0Var.h) == null || !ob4Var.h)) {
            return;
        }
        yua yuaVar = this.a;
        on0Var.a(z, z2 && yuaVar.N());
        w(0, on0Var.e, 0.0f, null);
        yuaVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.N());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        ob4 ob4Var;
        on0 on0Var = this.E;
        if (on0Var.f == z && (z2 || (ob4Var = on0Var.h) == null || !ob4Var.h)) {
            return;
        }
        yua yuaVar = this.a;
        on0Var.a(z, z2 && yuaVar.N());
        w(2, on0Var.e, 0.0f, null);
        yuaVar.requestLayout();
    }

    public final void d() {
        yua yuaVar = this.a;
        rxb rxbVar = yuaVar.a;
        this.F = vxb.u0(vxb.xi, rxbVar);
        this.G = hp2.f(0.5f, vxb.u0(vxb.U6, rxbVar), this.F);
        int u0 = vxb.u0(vxb.Bi, rxbVar);
        this.H = u0;
        int i = yuaVar.r0;
        ava avaVar = this.c;
        ava avaVar2 = ava.b;
        if (avaVar != avaVar2) {
            u0 = i;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        this.f.b(u0);
        this.h.setColor(u0);
        setBackground(vxb.V(avaVar == avaVar2 ? vxb.p1(0.2f, this.H) : yuaVar.t0, bm.M(23.0f), bm.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d == zua.a || TextUtils.isEmpty(this.s)) {
            return bm.M(46.0f);
        }
        return a37.e(32.0f, (int) Math.ceil(this.w), bm.M(46.0f));
    }

    public zua getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.E.e;
    }

    public ava getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.E.f) {
            return (this.c == ava.b || this.x.f) ? 1.0f : 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        return this.E.e * (this.c == ava.b ? 1.0f : this.x.e);
    }

    @Override // android.view.View
    public final boolean isShown() {
        return this.E.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        if (this.c == ava.b) {
            int f2 = hp2.f(this.x.e, this.G, this.F);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float U1 = bm.U1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(U1, U1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d == zua.a || TextUtils.isEmpty(this.s)) {
                f = 0.0f;
                Drawable drawable = this.e;
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = drawable.getIntrinsicHeight();
                drawable.setBounds((int) ((width - intrinsicWidth) / 2.0f), (int) ((height - intrinsicHeight) / 2.0f), (int) ((intrinsicWidth + width) / 2.0f), (int) ((intrinsicHeight + height) / 2.0f));
                drawable.setAlpha(i);
                drawable.draw(canvas);
            } else {
                TextPaint textPaint = this.h;
                int alpha = textPaint.getAlpha();
                textPaint.setAlpha((int) (alpha * f5));
                float descent = ((height - textPaint.descent()) - textPaint.ascent()) / 2.0f;
                CharSequence charSequence = this.s;
                f = 0.0f;
                canvas.drawText(charSequence, 0, charSequence.length(), (width - this.w) / 2.0f, descent, textPaint);
                textPaint.setAlpha(alpha);
            }
            canvas.restore();
        } else {
            f = 0.0f;
        }
        if (f4 > f) {
            float U12 = bm.U1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(U12, U12, width / 2.0f, height / 2.0f);
            nk2 nk2Var = this.f;
            nk2Var.setBounds(0, 0, (int) width, (int) height);
            nk2Var.setAlpha((int) (f4 * 255.0f));
            nk2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), bm.M(46.0f));
    }

    public void setText(CharSequence charSequence) {
        float f;
        if (TextUtils.equals(this.s, charSequence)) {
            return;
        }
        this.s = charSequence;
        setContentDescription(charSequence);
        CharSequence charSequence2 = this.s;
        if (charSequence2 != null) {
            f = this.h.measureText(charSequence2, 0, charSequence2.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        requestLayout();
        this.a.requestLayout();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        this.a.invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f || super.verifyDrawable(drawable);
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0 || i == 2) {
            this.a.r();
        }
        invalidate();
    }

    @Override // nb4
    public final void F(float f, int i) {
    }
}
