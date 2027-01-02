// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f7a extends View implements xue {
    public static final kka x;
    public ImageReceiver a;
    public md0 b;
    public km9 c;
    public Paint d;
    public Paint e;
    public eoa f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        kka kkaVar = new kka(new d7a((byte) 0), new d7a((byte) 1));
        kkaVar.c = 100.0f;
        x = kkaVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (!z) {
            this.n = f;
            invalidate();
            return;
        }
        eoa eoaVar = this.f;
        if (eoaVar != null) {
            eoaVar.d();
        }
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.s = false;
        this.r = false;
        float f2 = this.n;
        if (!z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            this.h = duration;
            duration.setInterpolator(q33.f);
            this.h.addUpdateListener(new vx9(this, (byte) 7));
            this.h.addListener(new yp8((Object) this, (byte) 23));
            this.h.start();
            return;
        }
        final float f3 = f2 * 100.0f;
        eoa eoaVar2 = new eoa(this, x);
        eoaVar2.b = f3;
        eoaVar2.c = true;
        this.f = eoaVar2;
        final boolean z3 = f < this.n;
        final float f4 = f * 100.0f;
        this.s = z3;
        this.r = !z3;
        foa foaVar = new foa(f4);
        foaVar.i = f4;
        foaVar.b(450.0f);
        foaVar.a(1.0f);
        eoaVar2.m = foaVar;
        this.f.b(new gt3() { // from class: e7a
            @Override // gt3
            public final void a(eoa eoaVar3, float f5, float f6) {
                f7a f7aVar = f7a.this;
                boolean z4 = z3;
                if (z4) {
                    if (f5 > f3 / 2.0f || !f7aVar.s) {
                        return;
                    }
                } else if (f5 < f4 / 2.0f || !f7aVar.r) {
                    return;
                }
                f7aVar.s = !z4;
                f7aVar.r = z4;
            }
        });
        this.f.a(new jx0(this, (byte) 10));
        this.f.h();
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.c.setState(getDrawableState());
    }

    public float getProgress() {
        return this.n;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.c.jumpToCurrentState();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.d;
        Paint paint2 = this.e;
        canvas.save();
        float f = 1.0f;
        if (this.r) {
            f = 1.0f - this.n;
        } else if (this.s) {
            f = this.n;
        }
        canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
        super.onDraw(canvas);
        this.a.g(canvas);
        int i = (int) (this.n * 255.0f);
        paint.setAlpha(i);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, Math.min(getWidth(), getHeight()) / 2.0f, paint);
        canvas.save();
        paint2.setAlpha(i);
        float strokeWidth = paint2.getStrokeWidth() + pm.M(10.0f);
        canvas.drawLine(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth, paint2);
        canvas.drawLine(strokeWidth, getHeight() - strokeWidth, getWidth() - strokeWidth, strokeWidth, paint2);
        canvas.restore();
        this.c.setBounds(0, 0, getWidth(), getHeight());
        this.c.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getLayoutParams().width, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getLayoutParams().height, TLObject.FLAG_30));
        this.a.g0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAvatar(TLObject tLObject) {
        md0 md0Var = this.b;
        setContentDescription(md6.a0("AccDescrSendAsPeer", null, 2131754770, tLObject instanceof w8d ? hif.k((w8d) tLObject, true) : tLObject instanceof jlb ? ((jlb) tLObject).title : tLObject instanceof hnb ? ((hnb) tLObject).title : ""));
        md0Var.n(tLObject);
        this.a.S(tLObject, md0Var, null);
    }

    public void setProgress(float f) {
        a(true, f != 0.0f, f);
    }

    @Override // xue
    public final void updateColors() {
        this.d.setColor(eve.v0(null, eve.Of, false));
        this.e.setColor(eve.v0(null, eve.Nf, false));
        if (this.c != null) {
            int q1 = eve.q1(0.2f, eve.v0(null, eve.X5, false));
            if (q1 != this.w) {
                this.w = q1;
                eve.G1(this.c, q1, true);
            }
            invalidate();
            return;
        }
        this.w = eve.q1(0.2f, eve.v0(null, eve.X5, false));
        int M = pm.M(18.0f);
        int i = this.w;
        km9 h0 = eve.h0(M, M, M, M, 0, i, i);
        this.c = h0;
        h0.setCallback(this);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.c == drawable;
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
