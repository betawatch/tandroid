// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gad extends FrameLayout {
    public final dv7 H;
    public int I;
    public int J;
    public short K;
    public int L;
    public float M;
    public boolean N;
    private final Path O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public ValueAnimator S;
    public AnimatorSet T;
    public final AnimatorSet U;
    public boolean V;
    public volatile boolean W;
    public final Drawable a;
    public final o6d a0;
    public final Drawable b;
    public final boolean b0;
    public final dv7 c;
    public int c0;
    public final dv7 d;
    public final Drawable e;
    public final Drawable f;
    public final dv7 h;
    public final dv7 n;
    public final Drawable r;
    public final Drawable s;
    public final dv7 w;
    public final dv7 x;
    public final dv7 y;

    public gad(Activity activity, boolean z, o6d o6dVar) {
        super(activity);
        this.I = 0;
        this.J = 0;
        this.K = (short) 0;
        this.L = 0;
        this.M = 0.0f;
        this.N = false;
        this.O = new Path();
        this.P = 0;
        this.Q = 0;
        this.V = false;
        this.W = false;
        this.a0 = o6dVar;
        this.b0 = ol6.e(512);
        Drawable fadVar = z ? new fad() : new dv7(true, -4958504, -8304404, -14637865, -12612630);
        this.a = fadVar;
        Drawable fadVar2 = z ? new fad() : new dv7(true, -12224791, -12879119, -16207709, -15226140);
        this.b = fadVar2;
        dv7 dv7Var = new dv7(true, -16275028, -16270749, -5649306, -10833593);
        this.c = dv7Var;
        dv7 dv7Var2 = new dv7(true, -1545896, -1613425, -2387892, -2198984);
        this.d = dv7Var2;
        Drawable fadVar3 = z ? new fad() : new dv7(true, -5818672, -9819171, -15755831, -14124319);
        this.e = fadVar3;
        Drawable fadVar4 = z ? new fad() : new dv7(true, -13803306, -13866273, -16738923, -16608823);
        this.f = fadVar4;
        dv7 dv7Var3 = new dv7(true, -16741490, -16673972, -7357129, -13525721);
        this.h = dv7Var3;
        dv7 dv7Var4 = new dv7(true, -1949911, -1691537, -3705322, -2663914);
        this.n = dv7Var4;
        Drawable fadVar5 = z ? new fad() : new dv7(true, -2726657, -7186179, -13778695, -11034113);
        this.r = fadVar5;
        Drawable fadVar6 = z ? new fad() : new dv7(true, -11170817, -10507265, -16458548, -14105857);
        this.s = fadVar6;
        dv7 dv7Var5 = new dv7(true, -16723243, -16129415, -3674272, -9578153);
        this.w = dv7Var5;
        dv7 dv7Var6 = new dv7(true, -34714, -32091, -85931, -29103);
        this.x = dv7Var6;
        dv7 dv7Var7 = new dv7(true, -16723243, -16129415, -3674272, -9578153);
        this.y = dv7Var7;
        dv7 dv7Var8 = new dv7(true, -16741490, -16673972, -7357129, -13525721);
        this.H = dv7Var8;
        fadVar3.setBounds(0, 0, 80, 80);
        fadVar4.setBounds(0, 0, 80, 80);
        dv7Var3.setBounds(0, 0, 80, 80);
        dv7Var4.setBounds(0, 0, 80, 80);
        fadVar5.setBounds(0, 0, 80, 80);
        fadVar6.setBounds(0, 0, 80, 80);
        dv7Var5.setBounds(0, 0, 80, 80);
        dv7Var6.setBounds(0, 0, 80, 80);
        byte b = 4;
        Drawable[] drawableArr = {fadVar, fadVar2, dv7Var, dv7Var2, fadVar3, fadVar4, dv7Var3, dv7Var4, fadVar5, fadVar6, dv7Var5, dv7Var6, dv7Var7, dv7Var8};
        for (int i = 0; i < 14; i++) {
            Drawable drawable = drawableArr[i];
            if (drawable instanceof dv7) {
                ((dv7) drawable).T = true;
            }
        }
        setWillNotDraw(false);
        setLayerType(2, null);
        AnimatorSet animatorSet = new AnimatorSet();
        this.U = animatorSet;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 360);
        ofInt.addUpdateListener(new rob(this, o6dVar, b));
        ofInt.setRepeatCount(-1);
        ofInt.setRepeatMode(1);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.playTogether(ofInt);
        animatorSet.setDuration(12000L);
        if (this.b0) {
            animatorSet.start();
        }
        if (this.c0 != 1) {
            this.c0 = 1;
            this.J = j38.d4;
            ValueAnimator ofInt2 = ValueAnimator.ofInt(j38.d4, 0, j38.d4);
            this.R = ofInt2;
            ofInt2.addUpdateListener(new ead(this, (byte) 3));
            this.R.setRepeatCount(-1);
            this.R.setRepeatMode(1);
            this.R.setInterpolator(new LinearInterpolator());
            this.R.setDuration(12000L);
            if (this.b0) {
                this.R.start();
            }
        }
    }

    public final void a() {
        if (this.V) {
            this.V = false;
            AnimatorSet animatorSet = this.U;
            if (animatorSet.isPaused()) {
                animatorSet.resume();
            }
            AnimatorSet animatorSet2 = this.T;
            if (animatorSet2 == null || !animatorSet2.isPaused()) {
                return;
            }
            this.T.resume();
        }
    }

    public final void b(int i, int i2, boolean z) {
        int i3 = this.c0;
        if (i3 != 2) {
            byte b = 3;
            if (i3 != 3) {
                this.c0 = 2;
                ValueAnimator valueAnimator = this.R;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    this.R.cancel();
                    this.R = null;
                }
                this.P = i;
                this.Q = i2;
                Point point = cn.q;
                int i4 = point.x - i;
                int i5 = i4 * i4;
                int i6 = ((point.y + cn.m) + cn.n) - i2;
                int i7 = i6 * i6;
                int i8 = i * i;
                int i9 = i2 * i2;
                double max = Math.max(Math.max(Math.max(Math.sqrt(i5 + i7), Math.sqrt(i7 + i8)), Math.sqrt(i8 + i9)), Math.sqrt(i5 + i9));
                this.N = true;
                this.a0.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, (float) max);
                ofFloat.addUpdateListener(new ead(this, (byte) 1));
                ofFloat.addListener(new q9d(this, b));
                ofFloat.setDuration(z ? 400L : 0L);
                ofFloat.start();
            }
        }
    }

    public final void c() {
        if (this.T != null) {
            return;
        }
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.R.cancel();
            this.R = null;
        }
        this.K = (short) 255;
        this.T = new AnimatorSet();
        ValueAnimator ofInt = ValueAnimator.ofInt(0, j38.d4, j38.d4, j38.d4, 0);
        ofInt.addUpdateListener(new ead(this, (byte) 4));
        ofInt.setRepeatCount(-1);
        ofInt.setRepeatMode(1);
        ValueAnimator ofInt2 = ValueAnimator.ofInt(0, 0, j38.d4, 0, 0);
        ofInt2.addUpdateListener(new ead(this, (byte) 5));
        ofInt2.setRepeatCount(-1);
        ofInt2.setRepeatMode(1);
        this.T.playTogether(ofInt2, ofInt);
        this.T.setInterpolator(new LinearInterpolator());
        this.T.setDuration(24000L);
        if (this.b0) {
            this.T.start();
        } else {
            this.J = 0;
            this.I = 0;
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.U;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.T;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W) {
            return;
        }
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        canvas.save();
        float sqrt = ((float) Math.sqrt((height * width) + (width * width))) / Math.min(height, width);
        canvas.scale(sqrt, sqrt, width, height);
        canvas.rotate(this.a0.h, width, height);
        Canvas canvas2 = (Canvas) this.a0.a.b;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas2.drawColor(0, mode);
        ((Canvas) this.a0.b.b).drawColor(0, mode);
        short s = this.K;
        if (s != 0 && this.L != 255) {
            dv7 dv7Var = this.c;
            dv7Var.x = s;
            this.w.x = s;
            this.h.x = s;
            dv7Var.draw(canvas);
            this.w.draw((Canvas) this.a0.a.b);
            this.h.draw((Canvas) this.a0.b.b);
        }
        int i = this.J;
        if (i != 0 && this.L != 255) {
            this.b.setAlpha(i);
            this.f.setAlpha(this.J);
            this.s.setAlpha(this.J);
            this.b.draw(canvas);
            this.f.draw((Canvas) this.a0.b.b);
            this.s.draw((Canvas) this.a0.a.b);
        }
        int i2 = this.I;
        if (i2 != 0 && this.L != 255) {
            this.a.setAlpha(i2);
            this.e.setAlpha(this.I);
            this.r.setAlpha(this.I);
            this.a.draw(canvas);
            this.e.draw((Canvas) this.a0.b.b);
            this.r.draw((Canvas) this.a0.a.b);
        }
        int i3 = this.L;
        if (i3 != 0) {
            dv7 dv7Var2 = this.d;
            dv7Var2.x = i3;
            this.n.x = i3;
            this.x.x = i3;
            dv7Var2.draw(canvas);
            this.n.draw((Canvas) this.a0.b.b);
            this.x.draw((Canvas) this.a0.a.b);
        }
        canvas.restore();
        if (this.N) {
            this.O.rewind();
            Path path = this.O;
            float f = this.P;
            float f2 = this.Q;
            float f3 = this.M;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f, f2, f3, direction);
            canvas.clipPath(this.O);
            Objects.requireNonNull(this.a0);
            Objects.requireNonNull(this.a0);
            canvas.scale(1.12f, 1.12f, width, height);
            dv7 dv7Var3 = this.c;
            dv7Var3.x = j38.d4;
            dv7Var3.draw(canvas);
            this.O.rewind();
            this.O.addCircle(this.P / 4.0f, this.Q / 4.0f, this.M / 4.0f, direction);
            ((Canvas) this.a0.c.b).drawColor(0, mode);
            ((Canvas) this.a0.c.b).save();
            ((Canvas) this.a0.c.b).clipPath(this.O);
            dv7 dv7Var4 = this.y;
            dv7Var4.x = j38.d4;
            dv7Var4.draw((Canvas) this.a0.c.b);
            ((Canvas) this.a0.c.b).restore();
            ((Canvas) this.a0.d.b).drawColor(0, mode);
            ((Canvas) this.a0.d.b).save();
            ((Canvas) this.a0.d.b).clipPath(this.O);
            dv7 dv7Var5 = this.H;
            dv7Var5.x = j38.d4;
            dv7Var5.draw((Canvas) this.a0.d.b);
            ((Canvas) this.a0.d.b).restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.c.setBounds(0, 0, getWidth(), getHeight());
        this.d.setBounds(0, 0, getWidth(), getHeight());
        this.b.setBounds(0, 0, getWidth(), getHeight());
        this.a.setBounds(0, 0, getWidth(), getHeight());
        this.y.setBounds(0, 0, getWidth() / 4, getHeight() / 4);
        this.H.setBounds(0, 0, getWidth() / 4, getHeight() / 4);
        int width = getWidth();
        int height = getHeight();
        o6d o6dVar = this.a0;
        o6dVar.f = width;
        o6dVar.g = height;
        int i5 = width / 4;
        int i6 = height / 4;
        o6dVar.c = new fr(i5, i6);
        fr frVar = new fr(i5, i6);
        o6dVar.d = frVar;
        ((Paint) frVar.a).setAlpha(j38.J2);
    }
}
