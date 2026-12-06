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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class hfa extends View implements kvb {
    public static final qta x;
    public ImageReceiver a;
    public uc0 b;
    public kg0 c;
    public Paint d;
    public Paint e;
    public jxa f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        qta qtaVar = new qta(new kw9((byte) 24), new kw9((byte) 25));
        qtaVar.c = 100.0f;
        x = qtaVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (!z) {
            this.n = f;
            invalidate();
            return;
        }
        jxa jxaVar = this.f;
        if (jxaVar != null) {
            jxaVar.d();
        }
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.s = false;
        this.r = false;
        float f2 = this.n;
        byte b = 1;
        if (!z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            this.h = duration;
            duration.setInterpolator(n63.f);
            this.h.addUpdateListener(new dba(this, b));
            this.h.addListener(new g59((Object) this, (byte) 16));
            this.h.start();
            return;
        }
        final float f3 = f2 * 100.0f;
        jxa jxaVar2 = new jxa(this, x);
        jxaVar2.b = f3;
        jxaVar2.c = true;
        this.f = jxaVar2;
        final boolean z3 = f < this.n;
        final float f4 = f * 100.0f;
        this.s = z3;
        this.r = !z3;
        kxa kxaVar = new kxa(f4);
        kxaVar.i = f4;
        kxaVar.b(450.0f);
        kxaVar.a(1.0f);
        jxaVar2.m = kxaVar;
        this.f.b(new yu3() { // from class: gfa
            @Override // yu3
            public final void a(jxa jxaVar3, float f5, float f6) {
                hfa hfaVar = hfa.this;
                boolean z4 = z3;
                if (z4) {
                    if (f5 > f3 / 2.0f || !hfaVar.s) {
                        return;
                    }
                } else if (f5 < f4 / 2.0f || !hfaVar.r) {
                    return;
                }
                hfaVar.s = !z4;
                hfaVar.r = z4;
            }
        });
        this.f.a(new lx0(this, (byte) 10));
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
        this.a.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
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
        this.a.h(canvas, null);
        int i = (int) (this.n * 255.0f);
        paint.setAlpha(i);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, Math.min(getWidth(), getHeight()) / 2.0f, paint);
        canvas.save();
        paint2.setAlpha(i);
        float strokeWidth = paint2.getStrokeWidth() + ul.M(10.0f);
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
        this.a.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAvatar(TLObject tLObject) {
        uc0 uc0Var = this.b;
        setContentDescription(fg6.a0("AccDescrSendAsPeer", null, 2131754770, tLObject instanceof TLRPC.User ? ijc.k((TLRPC.User) tLObject, true) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : tLObject instanceof TLRPC.ChatInvite ? ((TLRPC.ChatInvite) tLObject).title : ""));
        uc0Var.k(tLObject);
        this.a.U(tLObject, uc0Var, null);
    }

    public void setProgress(float f) {
        a(true, f != 0.0f, f);
    }

    @Override // kvb
    public final void updateColors() {
        this.d.setColor(svb.x0(null, svb.Uf, false));
        this.e.setColor(svb.x0(null, svb.Tf, false));
        if (this.c != null) {
            int r1 = svb.r1(0.2f, svb.x0(null, svb.d6, false));
            if (r1 != this.w) {
                this.w = r1;
                svb.H1(this.c, r1, true);
            }
            invalidate();
            return;
        }
        this.w = svb.r1(0.2f, svb.x0(null, svb.d6, false));
        int M = ul.M(18.0f);
        int i = this.w;
        kg0 i0 = svb.i0(M, M, M, M, 0, i, i);
        this.c = i0;
        i0.setCallback(this);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.c == drawable;
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
