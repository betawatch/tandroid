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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class pda extends View implements ptb {
    public static final rra x;
    public ImageReceiver a;
    public oc0 b;
    public eg0 c;
    public Paint d;
    public Paint e;
    public nva f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        rra rraVar = new rra(new dx9((byte) 20), new dx9((byte) 21));
        rraVar.c = 100.0f;
        x = rraVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (!z) {
            this.n = f;
            invalidate();
            return;
        }
        nva nvaVar = this.f;
        if (nvaVar != null) {
            nvaVar.d();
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
            duration.setInterpolator(j63.f);
            this.h.addUpdateListener(new p89(this, (byte) 27));
            this.h.addListener(new rb9((Object) this, (byte) 12));
            this.h.start();
            return;
        }
        final float f3 = f2 * 100.0f;
        nva nvaVar2 = new nva(this, x);
        nvaVar2.b = f3;
        nvaVar2.c = true;
        this.f = nvaVar2;
        final boolean z3 = f < this.n;
        final float f4 = f * 100.0f;
        this.s = z3;
        this.r = !z3;
        ova ovaVar = new ova(f4);
        ovaVar.i = f4;
        ovaVar.b(450.0f);
        ovaVar.a(1.0f);
        nvaVar2.m = ovaVar;
        this.f.b(new su3() { // from class: oda
            @Override // su3
            public final void a(nva nvaVar3, float f5, float f6) {
                pda pdaVar = pda.this;
                boolean z4 = z3;
                if (z4) {
                    if (f5 > f3 / 2.0f || !pdaVar.s) {
                        return;
                    }
                } else if (f5 < f4 / 2.0f || !pdaVar.r) {
                    return;
                }
                pdaVar.s = !z4;
                pdaVar.r = z4;
            }
        });
        this.f.a(new fx0(this, (byte) 10));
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
        float strokeWidth = paint2.getStrokeWidth() + ol.M(10.0f);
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
        oc0 oc0Var = this.b;
        setContentDescription(pf6.a0("AccDescrSendAsPeer", null, 2131754770, tLObject instanceof TLRPC.User ? mhc.k((TLRPC.User) tLObject, true) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : tLObject instanceof TLRPC.ChatInvite ? ((TLRPC.ChatInvite) tLObject).title : ""));
        oc0Var.k(tLObject);
        this.a.U(tLObject, oc0Var, null);
    }

    public void setProgress(float f) {
        a(true, f != 0.0f, f);
    }

    @Override // ptb
    public final void updateColors() {
        this.d.setColor(xtb.w0(null, xtb.Uf, false));
        this.e.setColor(xtb.w0(null, xtb.Tf, false));
        if (this.c != null) {
            int p1 = xtb.p1(0.2f, xtb.w0(null, xtb.d6, false));
            if (p1 != this.w) {
                this.w = p1;
                xtb.F1(this.c, p1, true);
            }
            invalidate();
            return;
        }
        this.w = xtb.p1(0.2f, xtb.w0(null, xtb.d6, false));
        int M = ol.M(18.0f);
        int i = this.w;
        eg0 i0 = xtb.i0(M, M, M, M, 0, i, i);
        this.c = i0;
        i0.setCallback(this);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.c == drawable;
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
