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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fca extends FrameLayout implements kvb {
    public final q97 E;
    public final zm F;
    public final zm G;
    public final zm H;
    public final zn I;
    public final kg0 a;
    public final int b;
    public int c;
    public final int d;
    public final tta e;
    public final tta f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final nvb x;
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
    public fca(nvb nvbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = uic.t0;
        q97 q97Var = new q97(this, (byte) 28);
        this.E = q97Var;
        n63 n63Var = n63.h;
        this.F = new zm(350L, this, n63Var);
        this.G = new zm(350L, this, n63Var);
        this.H = new zm(350L, this, n63Var);
        zn znVar = new zn(false, true, false);
        this.I = znVar;
        znVar.n(0.3f, 320L, n63Var);
        znVar.w(ul.M(12.0f));
        znVar.x(Typeface.DEFAULT_BOLD);
        znVar.b = 17;
        znVar.setCallback(this);
        this.x = nvbVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = fg6.a0;
        addView(imageView, n0f.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.f = ttaVar;
        ttaVar.setTextSize(16);
        ttaVar.setGravity(fg6.a0 ? 5 : 3);
        ttaVar.setTypeface(ul.o());
        boolean z4 = fg6.a0;
        addView(ttaVar, n0f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        tta ttaVar2 = new tta(context);
        this.e = ttaVar2;
        ttaVar2.setTextSize(14);
        qwb.W(ttaVar2, svb.A6, nvbVar);
        ttaVar2.setGravity(fg6.a0 ? 5 : 3);
        boolean z5 = fg6.a0;
        addView(ttaVar2, n0f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        ttaVar.setTag(Integer.valueOf(z ? z2 ? svb.q7 : svb.gj : svb.dj));
        qwb.W(ttaVar, z ? z2 ? svb.q7 : svb.gj : svb.dj, nvbVar);
        if (!z) {
            i = svb.bj;
            i2 = svb.cj;
        } else {
            if (z2) {
                i3 = svb.lk;
                imageView.setTag(Integer.valueOf(i3));
                kg0 h0 = svb.h0(ul.M(46.0f), svb.w0(!z ? z2 ? svb.lk : svb.ej : svb.bj, nvbVar), svb.w0(!z ? z2 ? svb.lk : svb.ej : svb.bj, nvbVar));
                this.a = h0;
                this.c = 0;
                this.b = !z ? z2 ? svb.lk : svb.ej : svb.bj;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    qwb.x(this, mutate, svb.cj, nvbVar, PorterDuff.Mode.MULTIPLY);
                    uo2 uo2Var = new uo2(h0, mutate);
                    int M = ul.M(46.0f);
                    int M2 = ul.M(46.0f);
                    uo2Var.h = M;
                    uo2Var.n = M2;
                    int M3 = ul.M(24.0f);
                    int M4 = ul.M(24.0f);
                    uo2Var.e = M3;
                    uo2Var.f = M4;
                    imageView.setBackgroundDrawable(uo2Var);
                } else {
                    this.r = new RectF();
                    ula ulaVar = new ula(getContext(), z2 ? 5 : 4);
                    qwb.x(this, ulaVar, svb.fj, nvbVar, PorterDuff.Mode.MULTIPLY);
                    uo2 uo2Var2 = new uo2(h0, ulaVar);
                    int M5 = ul.M(46.0f);
                    int M6 = ul.M(46.0f);
                    uo2Var2.h = M5;
                    uo2Var2.n = M6;
                    imageView.setBackgroundDrawable(uo2Var2);
                    if (!z2) {
                        ul.r(q97Var);
                        ul.f3(q97Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = svb.ej;
            i2 = svb.fj;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        kg0 h02 = svb.h0(ul.M(46.0f), svb.w0(!z ? z2 ? svb.lk : svb.ej : svb.bj, nvbVar), svb.w0(!z ? z2 ? svb.lk : svb.ej : svb.bj, nvbVar));
        this.a = h02;
        this.c = 0;
        this.b = !z ? z2 ? svb.lk : svb.ej : svb.bj;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        yh6 h = zh6.f(this.d).h(this.n);
        if (h == null) {
            b(fg6.M0(2131745291, null), fg6.M0(2131745286, null));
            return;
        }
        if (!this.w) {
            b(fg6.M0(2131745067, null), fg6.M0(2131745066, null));
            return;
        }
        String M0 = fg6.M0(2131744437, null);
        int i = h.h.k.edit_date;
        b(M0, fg6.D(i != 0 ? i : r0.date));
    }

    @Override // kvb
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
            q97 q97Var = this.E;
            ul.r(q97Var);
            ul.f3(q97Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ul.r(this.E);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        int i;
        Paint V0;
        boolean z = this.y;
        nvb nvbVar = this.x;
        if (!z || (V0 = svb.V0("paintDivider", nvbVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(fg6.a0 ? 0.0f : ul.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(73.0f) : 0), getMeasuredHeight(), V0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        yh6 h = zh6.f(i2).h(this.n);
        zm zmVar = this.F;
        float f = zmVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        zm zmVar2 = this.G;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            zmVar2.getClass();
            e = zmVar2.e(false, 0.0f);
        } else {
            f = Math.abs(i - currentTime) / h.d;
            e = zmVar2.d(true);
        }
        float f2 = e;
        float f3 = f;
        if (f2 <= 0.0f) {
            return;
        }
        boolean z2 = fg6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(ul.M(13.0f), (getMeasuredHeight() / 2.0f) - ul.M(15.0f), ul.M(43.0f), (getMeasuredHeight() / 2.0f) + ul.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - ul.M(43.0f), (getMeasuredHeight() / 2.0f) - ul.M(15.0f), getMeasuredWidth() - ul.M(13.0f), (getMeasuredHeight() / 2.0f) + ul.M(15.0f));
        }
        canvas2.save();
        float T1 = ul.T1(0.6f, 1.0f, f2);
        canvas2.scale(T1, T1, rectF.centerX(), rectF.centerY());
        int w0 = svb.w0(svb.hj, nvbVar);
        svb.l2.setColor(w0);
        int alpha = svb.l2.getAlpha();
        float f4 = alpha;
        svb.l2.setAlpha((int) (0.2f * f4 * f2));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, svb.l2);
        svb.l2.setAlpha((int) (f4 * f2));
        canvas.drawArc(this.r, -90.0f, zmVar.e(false, f3) * (-360.0f), false, svb.l2);
        svb.l2.setAlpha(alpha);
        zn znVar = this.I;
        if (h != null) {
            znVar.t(fg6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = znVar.i.length();
        float e2 = this.H.e(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
        znVar.u(w0);
        znVar.C = (int) (f2 * 255.0f);
        znVar.setBounds((int) rectF.left, (int) (rectF.centerY() - ul.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + ul.M(12.0f)));
        znVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (zh6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // kvb
    public final void updateColors() {
        int w0;
        kg0 kg0Var = this.a;
        if (kg0Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (w0 = svb.w0(i, this.x)) == this.c) {
                    return;
                }
                this.c = w0;
                svb.H1(kg0Var, w0, false);
                svb.H1(kg0Var, w0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }
}
