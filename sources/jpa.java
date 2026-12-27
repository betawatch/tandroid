// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jpa extends View implements ypd {
    public static final g4b x;
    public ImageReceiver a;
    public je0 b;
    public f3a c;
    public Paint d;
    public Paint e;
    public a8b f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        g4b g4bVar = new g4b(new pfa((byte) 1), new pfa((byte) 2));
        g4bVar.c = 100.0f;
        x = g4bVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (!z) {
            this.n = f;
            invalidate();
            return;
        }
        a8b a8bVar = this.f;
        if (a8bVar != null) {
            a8bVar.d();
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
            duration.setInterpolator(c93.f);
            this.h.addUpdateListener(new gfa(this, (byte) 7));
            this.h.addListener(new f49((Object) this, (byte) 22));
            this.h.start();
            return;
        }
        final float f3 = f2 * 100.0f;
        a8b a8bVar2 = new a8b(this, x);
        a8bVar2.b = f3;
        a8bVar2.c = true;
        this.f = a8bVar2;
        final boolean z3 = f < this.n;
        final float f4 = f * 100.0f;
        this.s = z3;
        this.r = !z3;
        b8b b8bVar = new b8b(f4);
        b8bVar.i = f4;
        b8bVar.b(450.0f);
        b8bVar.a(1.0f);
        a8bVar2.m = b8bVar;
        this.f.b(new fz3() { // from class: ipa
            @Override // fz3
            public final void a(a8b a8bVar3, float f5, float f6) {
                jpa jpaVar = jpa.this;
                boolean z4 = z3;
                if (z4) {
                    if (f5 > f3 / 2.0f || !jpaVar.s) {
                        return;
                    }
                } else if (f5 < f4 / 2.0f || !jpaVar.r) {
                    return;
                }
                jpaVar.s = !z4;
                jpaVar.r = z4;
            }
        });
        this.f.a(new yy0(this, (byte) 10));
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
        float strokeWidth = paint2.getStrokeWidth() + an.M(10.0f);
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
        this.a.h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAvatar(TLObject tLObject) {
        je0 je0Var = this.b;
        setContentDescription(oo6.a0("AccDescrSendAsPeer", null, 2131754770, tLObject instanceof TLRPC.User ? nee.k((TLRPC.User) tLObject, true) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : tLObject instanceof TLRPC.ChatInvite ? ((TLRPC.ChatInvite) tLObject).title : ""));
        je0Var.k(tLObject);
        this.a.T(tLObject, je0Var, null);
    }

    public void setProgress(float f) {
        a(true, f != 0.0f, f);
    }

    @Override // ypd
    public final void updateColors() {
        this.d.setColor(fqd.v0(null, fqd.Of, false));
        this.e.setColor(fqd.v0(null, fqd.Nf, false));
        if (this.c != null) {
            int q1 = fqd.q1(0.2f, fqd.v0(null, fqd.X5, false));
            if (q1 != this.w) {
                this.w = q1;
                fqd.G1(this.c, q1, true);
            }
            invalidate();
            return;
        }
        this.w = fqd.q1(0.2f, fqd.v0(null, fqd.X5, false));
        int M = an.M(18.0f);
        int i = this.w;
        f3a h0 = fqd.h0(M, M, M, M, 0, i, i);
        this.c = h0;
        h0.setCallback(this);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.c == drawable;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
