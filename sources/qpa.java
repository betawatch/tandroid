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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qpa extends View implements w6c {
    public static final n4b x;
    public ImageReceiver a;
    public le0 b;
    public k3a c;
    public Paint d;
    public Paint e;
    public h8b f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        n4b n4bVar = new n4b(new wfa((byte) 1), new wfa((byte) 2));
        n4bVar.c = 100.0f;
        x = n4bVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (!z) {
            this.n = f;
            invalidate();
            return;
        }
        h8b h8bVar = this.f;
        if (h8bVar != null) {
            h8bVar.d();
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
            duration.setInterpolator(k93.f);
            this.h.addUpdateListener(new nfa(this, (byte) 7));
            this.h.addListener(new k49((Object) this, (byte) 21));
            this.h.start();
            return;
        }
        final float f3 = f2 * 100.0f;
        h8b h8bVar2 = new h8b(this, x);
        h8bVar2.b = f3;
        h8bVar2.c = true;
        this.f = h8bVar2;
        final boolean z3 = f < this.n;
        final float f4 = f * 100.0f;
        this.s = z3;
        this.r = !z3;
        i8b i8bVar = new i8b(f4);
        i8bVar.i = f4;
        i8bVar.b(450.0f);
        i8bVar.a(1.0f);
        h8bVar2.m = i8bVar;
        this.f.b(new kz3() { // from class: ppa
            @Override // kz3
            public final void a(h8b h8bVar3, float f5, float f6) {
                qpa qpaVar = qpa.this;
                boolean z4 = z3;
                if (z4) {
                    if (f5 > f3 / 2.0f || !qpaVar.s) {
                        return;
                    }
                } else if (f5 < f4 / 2.0f || !qpaVar.r) {
                    return;
                }
                qpaVar.s = !z4;
                qpaVar.r = z4;
            }
        });
        this.f.a(new cz0(this, (byte) 10));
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
        float strokeWidth = paint2.getStrokeWidth() + cn.M(10.0f);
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
        le0 le0Var = this.b;
        setContentDescription(uo6.a0("AccDescrSendAsPeer", null, 2131754770, tLObject instanceof TLRPC.User ? lvc.k((TLRPC.User) tLObject, true) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : tLObject instanceof TLRPC.ChatInvite ? ((TLRPC.ChatInvite) tLObject).title : ""));
        le0Var.k(tLObject);
        this.a.T(tLObject, le0Var, null);
    }

    public void setProgress(float f) {
        a(true, f != 0.0f, f);
    }

    @Override // w6c
    public final void updateColors() {
        this.d.setColor(d7c.v0(null, d7c.Of, false));
        this.e.setColor(d7c.v0(null, d7c.Nf, false));
        if (this.c != null) {
            int q1 = d7c.q1(0.2f, d7c.v0(null, d7c.X5, false));
            if (q1 != this.w) {
                this.w = q1;
                d7c.G1(this.c, q1, true);
            }
            invalidate();
            return;
        }
        this.w = d7c.q1(0.2f, d7c.v0(null, d7c.X5, false));
        int M = cn.M(18.0f);
        int i = this.w;
        k3a h0 = d7c.h0(M, M, M, M, 0, i, i);
        this.c = h0;
        h0.setCallback(this);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.c == drawable;
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
