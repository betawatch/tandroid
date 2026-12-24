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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bja extends View implements h0c {
    public static final uxa x;
    public ImageReceiver a;
    public ad0 b;
    public tx9 c;
    public Paint d;
    public Paint e;
    public l1b f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        uxa uxaVar = new uxa(new d0a((byte) 26), new d0a((byte) 27));
        uxaVar.c = 100.0f;
        x = uxaVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (!z) {
            this.n = f;
            invalidate();
            return;
        }
        l1b l1bVar = this.f;
        if (l1bVar != null) {
            l1bVar.d();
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
            duration.setInterpolator(a73.f);
            this.h.addUpdateListener(new bca(this, (byte) 4));
            this.h.addListener(new o29((Object) this, (byte) 19));
            this.h.start();
            return;
        }
        final float f3 = f2 * 100.0f;
        l1b l1bVar2 = new l1b(this, x);
        l1bVar2.b = f3;
        l1bVar2.c = true;
        this.f = l1bVar2;
        final boolean z3 = f < this.n;
        final float f4 = f * 100.0f;
        this.s = z3;
        this.r = !z3;
        m1b m1bVar = new m1b(f4);
        m1bVar.i = f4;
        m1bVar.b(450.0f);
        m1bVar.a(1.0f);
        l1bVar2.m = m1bVar;
        this.f.b(new sv3() { // from class: aja
            @Override // sv3
            public final void a(l1b l1bVar3, float f5, float f6) {
                bja bjaVar = bja.this;
                boolean z4 = z3;
                if (z4) {
                    if (f5 > f3 / 2.0f || !bjaVar.s) {
                        return;
                    }
                } else if (f5 < f4 / 2.0f || !bjaVar.r) {
                    return;
                }
                bjaVar.s = !z4;
                bjaVar.r = z4;
            }
        });
        this.f.a(new mx0(this, (byte) 10));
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
        float strokeWidth = paint2.getStrokeWidth() + bm.M(10.0f);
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
        ad0 ad0Var = this.b;
        setContentDescription(wi6.a0("AccDescrSendAsPeer", null, 2131754770, tLObject instanceof TLRPC.User ? moc.k((TLRPC.User) tLObject, true) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : tLObject instanceof TLRPC.ChatInvite ? ((TLRPC.ChatInvite) tLObject).title : ""));
        ad0Var.k(tLObject);
        this.a.S(tLObject, ad0Var, null);
    }

    public void setProgress(float f) {
        a(true, f != 0.0f, f);
    }

    @Override // h0c
    public final void updateColors() {
        this.d.setColor(p0c.v0(null, p0c.Of, false));
        this.e.setColor(p0c.v0(null, p0c.Nf, false));
        if (this.c != null) {
            int p1 = p0c.p1(0.2f, p0c.v0(null, p0c.X5, false));
            if (p1 != this.w) {
                this.w = p1;
                p0c.F1(this.c, p1, true);
            }
            invalidate();
            return;
        }
        this.w = p0c.p1(0.2f, p0c.v0(null, p0c.X5, false));
        int M = bm.M(18.0f);
        int i = this.w;
        tx9 h0 = p0c.h0(M, M, M, M, 0, i, i);
        this.c = h0;
        h0.setCallback(this);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.c == drawable;
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
