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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m7a extends FrameLayout implements hqb {
    public final uj7 E;
    public final lm F;
    public final lm G;
    public final lm H;
    public final gn I;
    public final hf0 a;
    public final int b;
    public int c;
    public final int d;
    public final qoa e;
    public final qoa f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final kqb x;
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
    public m7a(kqb kqbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = pdc.t0;
        uj7 uj7Var = new uj7(this, (byte) 26);
        this.E = uj7Var;
        t43 t43Var = t43.h;
        this.F = new lm(350L, this, t43Var);
        this.G = new lm(350L, this, t43Var);
        this.H = new lm(350L, this, t43Var);
        gn gnVar = new gn(false, true, false);
        this.I = gnVar;
        gnVar.n(0.3f, 320L, t43Var);
        gnVar.w(gl.M(12.0f));
        gnVar.x(Typeface.DEFAULT_BOLD);
        gnVar.b = 17;
        gnVar.setCallback(this);
        this.x = kqbVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = sc6.a0;
        addView(imageView, que.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        qoa qoaVar = new qoa(context);
        this.f = qoaVar;
        qoaVar.setTextSize(16);
        qoaVar.setGravity(sc6.a0 ? 5 : 3);
        qoaVar.setTypeface(gl.o());
        boolean z4 = sc6.a0;
        addView(qoaVar, que.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        qoa qoaVar2 = new qoa(context);
        this.e = qoaVar2;
        qoaVar2.setTextSize(14);
        nrb.W(qoaVar2, pqb.A6, kqbVar);
        qoaVar2.setGravity(sc6.a0 ? 5 : 3);
        boolean z5 = sc6.a0;
        addView(qoaVar2, que.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        qoaVar.setTag(Integer.valueOf(z ? z2 ? pqb.q7 : pqb.ij : pqb.fj));
        nrb.W(qoaVar, z ? z2 ? pqb.q7 : pqb.ij : pqb.fj, kqbVar);
        if (!z) {
            i = pqb.dj;
            i2 = pqb.ej;
        } else {
            if (z2) {
                i3 = pqb.nk;
                imageView.setTag(Integer.valueOf(i3));
                hf0 h0 = pqb.h0(gl.M(46.0f), pqb.v0(!z ? z2 ? pqb.nk : pqb.gj : pqb.dj, kqbVar), pqb.v0(!z ? z2 ? pqb.nk : pqb.gj : pqb.dj, kqbVar));
                this.a = h0;
                this.c = 0;
                this.b = !z ? z2 ? pqb.nk : pqb.gj : pqb.dj;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    nrb.x(this, mutate, pqb.ej, kqbVar, PorterDuff.Mode.MULTIPLY);
                    in2 in2Var = new in2(h0, mutate);
                    int M = gl.M(46.0f);
                    int M2 = gl.M(46.0f);
                    in2Var.h = M;
                    in2Var.n = M2;
                    int M3 = gl.M(24.0f);
                    int M4 = gl.M(24.0f);
                    in2Var.e = M3;
                    in2Var.f = M4;
                    imageView.setBackgroundDrawable(in2Var);
                } else {
                    this.r = new RectF();
                    bha bhaVar = new bha(getContext(), z2 ? 5 : 4);
                    nrb.x(this, bhaVar, pqb.hj, kqbVar, PorterDuff.Mode.MULTIPLY);
                    in2 in2Var2 = new in2(h0, bhaVar);
                    int M5 = gl.M(46.0f);
                    int M6 = gl.M(46.0f);
                    in2Var2.h = M5;
                    in2Var2.n = M6;
                    imageView.setBackgroundDrawable(in2Var2);
                    if (!z2) {
                        gl.r(uj7Var);
                        gl.e3(uj7Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = pqb.gj;
            i2 = pqb.hj;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        hf0 h02 = pqb.h0(gl.M(46.0f), pqb.v0(!z ? z2 ? pqb.nk : pqb.gj : pqb.dj, kqbVar), pqb.v0(!z ? z2 ? pqb.nk : pqb.gj : pqb.dj, kqbVar));
        this.a = h02;
        this.c = 0;
        this.b = !z ? z2 ? pqb.nk : pqb.gj : pqb.dj;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        le6 h = me6.f(this.d).h(this.n);
        if (h == null) {
            b(sc6.M0(2131745338, null), sc6.M0(2131745333, null));
            return;
        }
        if (!this.w) {
            b(sc6.M0(2131745114, null), sc6.M0(2131745113, null));
            return;
        }
        String M0 = sc6.M0(2131744487, null);
        int i = h.h.k.edit_date;
        b(M0, sc6.D(i != 0 ? i : r0.date));
    }

    @Override // hqb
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
            uj7 uj7Var = this.E;
            gl.r(uj7Var);
            gl.e3(uj7Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gl.r(this.E);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        int i;
        Paint U0;
        boolean z = this.y;
        kqb kqbVar = this.x;
        if (!z || (U0 = pqb.U0("paintDivider", kqbVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(sc6.a0 ? 0.0f : gl.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(73.0f) : 0), getMeasuredHeight(), U0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        le6 h = me6.f(i2).h(this.n);
        lm lmVar = this.F;
        float f = lmVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        lm lmVar2 = this.G;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            lmVar2.getClass();
            e = lmVar2.e(false, 0.0f);
        } else {
            f = Math.abs(i - currentTime) / h.d;
            e = lmVar2.d(true);
        }
        float f2 = e;
        float f3 = f;
        if (f2 <= 0.0f) {
            return;
        }
        boolean z2 = sc6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(gl.M(13.0f), (getMeasuredHeight() / 2.0f) - gl.M(15.0f), gl.M(43.0f), (getMeasuredHeight() / 2.0f) + gl.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - gl.M(43.0f), (getMeasuredHeight() / 2.0f) - gl.M(15.0f), getMeasuredWidth() - gl.M(13.0f), (getMeasuredHeight() / 2.0f) + gl.M(15.0f));
        }
        canvas2.save();
        float S1 = gl.S1(0.6f, 1.0f, f2);
        canvas2.scale(S1, S1, rectF.centerX(), rectF.centerY());
        int v0 = pqb.v0(pqb.jj, kqbVar);
        pqb.l2.setColor(v0);
        int alpha = pqb.l2.getAlpha();
        float f4 = alpha;
        pqb.l2.setAlpha((int) (0.2f * f4 * f2));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, pqb.l2);
        pqb.l2.setAlpha((int) (f4 * f2));
        canvas.drawArc(this.r, -90.0f, lmVar.e(false, f3) * (-360.0f), false, pqb.l2);
        pqb.l2.setAlpha(alpha);
        gn gnVar = this.I;
        if (h != null) {
            gnVar.t(sc6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = gnVar.i.length();
        float e2 = this.H.e(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
        gnVar.u(v0);
        gnVar.C = (int) (f2 * 255.0f);
        gnVar.setBounds((int) rectF.left, (int) (rectF.centerY() - gl.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + gl.M(12.0f)));
        gnVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (me6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // hqb
    public final void updateColors() {
        int v0;
        hf0 hf0Var = this.a;
        if (hf0Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (v0 = pqb.v0(i, this.x)) == this.c) {
                    return;
                }
                this.c = v0;
                pqb.F1(hf0Var, v0, false);
                pqb.F1(hf0Var, v0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }
}
