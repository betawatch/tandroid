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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ufa extends View implements bwb {
    public static final hua x;
    public ImageReceiver a;
    public zc0 b;
    public pg0 c;
    public Paint d;
    public Paint e;
    public zxa f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        hua huaVar = new hua(new xw9((byte) 25), new xw9((byte) 26));
        huaVar.c = 100.0f;
        x = huaVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (!z) {
            this.n = f;
            invalidate();
            return;
        }
        zxa zxaVar = this.f;
        if (zxaVar != null) {
            zxaVar.d();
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
            duration.setInterpolator(r63.f);
            this.h.addUpdateListener(new oaa(this, (byte) 3));
            this.h.addListener(new w29((Object) this, (byte) 18));
            this.h.start();
            return;
        }
        final float f3 = f2 * 100.0f;
        zxa zxaVar2 = new zxa(this, x);
        zxaVar2.b = f3;
        zxaVar2.c = true;
        this.f = zxaVar2;
        final boolean z3 = f < this.n;
        final float f4 = f * 100.0f;
        this.s = z3;
        this.r = !z3;
        aya ayaVar = new aya(f4);
        ayaVar.i = f4;
        ayaVar.b(450.0f);
        ayaVar.a(1.0f);
        zxaVar2.m = ayaVar;
        this.f.b(new av3() { // from class: tfa
            @Override // av3
            public final void a(zxa zxaVar3, float f5, float f6) {
                ufa ufaVar = ufa.this;
                boolean z4 = z3;
                if (z4) {
                    if (f5 > f3 / 2.0f || !ufaVar.s) {
                        return;
                    }
                } else if (f5 < f4 / 2.0f || !ufaVar.r) {
                    return;
                }
                ufaVar.s = !z4;
                ufaVar.r = z4;
            }
        });
        this.f.a(new qx0(this, (byte) 10));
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
        float strokeWidth = paint2.getStrokeWidth() + am.M(10.0f);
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
        zc0 zc0Var = this.b;
        setContentDescription(jh6.a0("AccDescrSendAsPeer", null, 2131754770, tLObject instanceof TLRPC.User ? rjc.k((TLRPC.User) tLObject, true) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : tLObject instanceof TLRPC.ChatInvite ? ((TLRPC.ChatInvite) tLObject).title : ""));
        zc0Var.k(tLObject);
        this.a.U(tLObject, zc0Var, null);
    }

    public void setProgress(float f) {
        a(true, f != 0.0f, f);
    }

    @Override // bwb
    public final void updateColors() {
        this.d.setColor(jwb.x0(null, jwb.Uf, false));
        this.e.setColor(jwb.x0(null, jwb.Tf, false));
        if (this.c != null) {
            int r1 = jwb.r1(0.2f, jwb.x0(null, jwb.d6, false));
            if (r1 != this.w) {
                this.w = r1;
                jwb.H1(this.c, r1, true);
            }
            invalidate();
            return;
        }
        this.w = jwb.r1(0.2f, jwb.x0(null, jwb.d6, false));
        int M = am.M(18.0f);
        int i = this.w;
        pg0 i0 = jwb.i0(M, M, M, M, 0, i, i);
        this.c = i0;
        i0.setCallback(this);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.c == drawable;
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
