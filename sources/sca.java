// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sca extends FrameLayout implements bwb {
    public final ic7 E;
    public final fn F;
    public final fn G;
    public final fn H;
    public final ho I;
    public final pg0 a;
    public final int b;
    public int c;
    public final int d;
    public final kua e;
    public final kua f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final ewb x;
    public boolean y;

    /* JADX WARN: Removed duplicated region for block: B:45:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sca(ewb ewbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = djc.t0;
        ic7 ic7Var = new ic7(this, (byte) 27);
        this.E = ic7Var;
        r63 r63Var = r63.h;
        this.F = new fn(350L, this, r63Var);
        this.G = new fn(350L, this, r63Var);
        this.H = new fn(350L, this, r63Var);
        ho hoVar = new ho(false, true, false);
        this.I = hoVar;
        hoVar.n(0.3f, 320L, r63Var);
        hoVar.w(am.M(12.0f));
        hoVar.x(Typeface.DEFAULT_BOLD);
        hoVar.b = 17;
        hoVar.setCallback(this);
        this.x = ewbVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = jh6.a0;
        addView(imageView, b1f.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        kua kuaVar = new kua(context);
        this.f = kuaVar;
        kuaVar.setTextSize(16);
        kuaVar.setGravity(jh6.a0 ? 5 : 3);
        kuaVar.setTypeface(am.o());
        boolean z4 = jh6.a0;
        addView(kuaVar, b1f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        kua kuaVar2 = new kua(context);
        this.e = kuaVar2;
        kuaVar2.setTextSize(14);
        hxb.W(kuaVar2, jwb.A6, ewbVar);
        kuaVar2.setGravity(jh6.a0 ? 5 : 3);
        boolean z5 = jh6.a0;
        addView(kuaVar2, b1f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        kuaVar.setTag(Integer.valueOf(z ? z2 ? jwb.q7 : jwb.gj : jwb.dj));
        hxb.W(kuaVar, z ? z2 ? jwb.q7 : jwb.gj : jwb.dj, ewbVar);
        if (!z) {
            i = jwb.bj;
            i2 = jwb.cj;
        } else {
            if (z2) {
                i3 = jwb.lk;
                imageView.setTag(Integer.valueOf(i3));
                pg0 h0 = jwb.h0(am.M(46.0f), jwb.w0(!z ? z2 ? jwb.lk : jwb.ej : jwb.bj, ewbVar), jwb.w0(!z ? z2 ? jwb.lk : jwb.ej : jwb.bj, ewbVar));
                this.a = h0;
                this.c = 0;
                this.b = !z ? z2 ? jwb.lk : jwb.ej : jwb.bj;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    hxb.x(this, mutate, jwb.cj, ewbVar, PorterDuff.Mode.MULTIPLY);
                    zo2 zo2Var = new zo2(h0, mutate);
                    int M = am.M(46.0f);
                    int M2 = am.M(46.0f);
                    zo2Var.h = M;
                    zo2Var.n = M2;
                    int M3 = am.M(24.0f);
                    int M4 = am.M(24.0f);
                    zo2Var.e = M3;
                    zo2Var.f = M4;
                    imageView.setBackgroundDrawable(zo2Var);
                } else {
                    this.r = new RectF();
                    kma kmaVar = new kma(getContext(), z2 ? 5 : 4);
                    hxb.x(this, kmaVar, jwb.fj, ewbVar, PorterDuff.Mode.MULTIPLY);
                    zo2 zo2Var2 = new zo2(h0, kmaVar);
                    int M5 = am.M(46.0f);
                    int M6 = am.M(46.0f);
                    zo2Var2.h = M5;
                    zo2Var2.n = M6;
                    imageView.setBackgroundDrawable(zo2Var2);
                    if (!z2) {
                        am.r(ic7Var);
                        am.g3(ic7Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = jwb.ej;
            i2 = jwb.fj;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        pg0 h02 = jwb.h0(am.M(46.0f), jwb.w0(!z ? z2 ? jwb.lk : jwb.ej : jwb.bj, ewbVar), jwb.w0(!z ? z2 ? jwb.lk : jwb.ej : jwb.bj, ewbVar));
        this.a = h02;
        this.c = 0;
        this.b = !z ? z2 ? jwb.lk : jwb.ej : jwb.bj;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        cj6 h = dj6.f(this.d).h(this.n);
        if (h == null) {
            b(jh6.M0(2131745268, null), jh6.M0(2131745263, null));
            return;
        }
        if (!this.w) {
            b(jh6.M0(2131745044, null), jh6.M0(2131745043, null));
            return;
        }
        String M0 = jh6.M0(2131744414, null);
        int i = h.h.k.edit_date;
        b(M0, jh6.D(i != 0 ? i : r0.date));
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        int i = this.b;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
    }

    public final void b(String str, String str2) {
        this.f.l(str, false);
        this.e.l(str2, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.r != null) {
            ic7 ic7Var = this.E;
            am.r(ic7Var);
            am.g3(ic7Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        am.r(this.E);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        int i;
        Paint V0;
        boolean z = this.y;
        ewb ewbVar = this.x;
        if (!z || (V0 = jwb.V0("paintDivider", ewbVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(jh6.a0 ? 0.0f : am.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(73.0f) : 0), getMeasuredHeight(), V0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        cj6 h = dj6.f(i2).h(this.n);
        fn fnVar = this.F;
        float f = fnVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        fn fnVar2 = this.G;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            fnVar2.getClass();
            e = fnVar2.e(false, 0.0f);
        } else {
            f = Math.abs(i - currentTime) / h.d;
            e = fnVar2.d(true);
        }
        float f2 = e;
        float f3 = f;
        if (f2 <= 0.0f) {
            return;
        }
        boolean z2 = jh6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(am.M(13.0f), (getMeasuredHeight() / 2.0f) - am.M(15.0f), am.M(43.0f), (getMeasuredHeight() / 2.0f) + am.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - am.M(43.0f), (getMeasuredHeight() / 2.0f) - am.M(15.0f), getMeasuredWidth() - am.M(13.0f), (getMeasuredHeight() / 2.0f) + am.M(15.0f));
        }
        canvas2.save();
        float U1 = am.U1(0.6f, 1.0f, f2);
        canvas2.scale(U1, U1, rectF.centerX(), rectF.centerY());
        int w0 = jwb.w0(jwb.hj, ewbVar);
        jwb.l2.setColor(w0);
        int alpha = jwb.l2.getAlpha();
        float f4 = alpha;
        jwb.l2.setAlpha((int) (0.2f * f4 * f2));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, jwb.l2);
        jwb.l2.setAlpha((int) (f4 * f2));
        canvas.drawArc(this.r, -90.0f, fnVar.e(false, f3) * (-360.0f), false, jwb.l2);
        jwb.l2.setAlpha(alpha);
        ho hoVar = this.I;
        if (h != null) {
            hoVar.t(jh6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = hoVar.i.length();
        float e2 = this.H.e(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
        hoVar.u(w0);
        hoVar.C = (int) (f2 * 255.0f);
        hoVar.setBounds((int) rectF.left, (int) (rectF.centerY() - am.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + am.M(12.0f)));
        hoVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (dj6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // bwb
    public final void updateColors() {
        int w0;
        pg0 pg0Var = this.a;
        if (pg0Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (w0 = jwb.w0(i, this.x)) == this.c) {
                    return;
                }
                this.c = w0;
                jwb.H1(pg0Var, w0, false);
                jwb.H1(pg0Var, w0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }
}
