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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class maa extends FrameLayout implements ptb {
    public final z87 E;
    public final tm F;
    public final tm G;
    public final tm H;
    public final tn I;
    public final eg0 a;
    public final int b;
    public int c;
    public final int d;
    public final ura e;
    public final ura f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final stb x;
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
    public maa(stb stbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = ygc.t0;
        z87 z87Var = new z87(this, (byte) 28);
        this.E = z87Var;
        j63 j63Var = j63.h;
        this.F = new tm(350L, this, j63Var);
        this.G = new tm(350L, this, j63Var);
        this.H = new tm(350L, this, j63Var);
        tn tnVar = new tn(false, true, false);
        this.I = tnVar;
        tnVar.n(0.3f, 320L, j63Var);
        tnVar.w(ol.M(12.0f));
        tnVar.x(Typeface.DEFAULT_BOLD);
        tnVar.b = 17;
        tnVar.setCallback(this);
        this.x = stbVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = pf6.a0;
        addView(imageView, tye.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        ura uraVar = new ura(context);
        this.f = uraVar;
        uraVar.setTextSize(16);
        uraVar.setGravity(pf6.a0 ? 5 : 3);
        uraVar.setTypeface(ol.o());
        boolean z4 = pf6.a0;
        addView(uraVar, tye.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        ura uraVar2 = new ura(context);
        this.e = uraVar2;
        uraVar2.setTextSize(14);
        vub.W(uraVar2, xtb.A6, stbVar);
        uraVar2.setGravity(pf6.a0 ? 5 : 3);
        boolean z5 = pf6.a0;
        addView(uraVar2, tye.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        uraVar.setTag(Integer.valueOf(z ? z2 ? xtb.q7 : xtb.ij : xtb.fj));
        vub.W(uraVar, z ? z2 ? xtb.q7 : xtb.ij : xtb.fj, stbVar);
        if (!z) {
            i = xtb.dj;
            i2 = xtb.ej;
        } else {
            if (z2) {
                i3 = xtb.nk;
                imageView.setTag(Integer.valueOf(i3));
                eg0 h0 = xtb.h0(ol.M(46.0f), xtb.v0(!z ? z2 ? xtb.nk : xtb.gj : xtb.dj, stbVar), xtb.v0(!z ? z2 ? xtb.nk : xtb.gj : xtb.dj, stbVar));
                this.a = h0;
                this.c = 0;
                this.b = !z ? z2 ? xtb.nk : xtb.gj : xtb.dj;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    vub.x(this, mutate, xtb.ej, stbVar, PorterDuff.Mode.MULTIPLY);
                    po2 po2Var = new po2(h0, mutate);
                    int M = ol.M(46.0f);
                    int M2 = ol.M(46.0f);
                    po2Var.h = M;
                    po2Var.n = M2;
                    int M3 = ol.M(24.0f);
                    int M4 = ol.M(24.0f);
                    po2Var.e = M3;
                    po2Var.f = M4;
                    imageView.setBackgroundDrawable(po2Var);
                } else {
                    this.r = new RectF();
                    dka dkaVar = new dka(getContext(), z2 ? 5 : 4);
                    vub.x(this, dkaVar, xtb.hj, stbVar, PorterDuff.Mode.MULTIPLY);
                    po2 po2Var2 = new po2(h0, dkaVar);
                    int M5 = ol.M(46.0f);
                    int M6 = ol.M(46.0f);
                    po2Var2.h = M5;
                    po2Var2.n = M6;
                    imageView.setBackgroundDrawable(po2Var2);
                    if (!z2) {
                        ol.r(z87Var);
                        ol.e3(z87Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = xtb.gj;
            i2 = xtb.hj;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        eg0 h02 = xtb.h0(ol.M(46.0f), xtb.v0(!z ? z2 ? xtb.nk : xtb.gj : xtb.dj, stbVar), xtb.v0(!z ? z2 ? xtb.nk : xtb.gj : xtb.dj, stbVar));
        this.a = h02;
        this.c = 0;
        this.b = !z ? z2 ? xtb.nk : xtb.gj : xtb.dj;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        ih6 h = jh6.f(this.d).h(this.n);
        if (h == null) {
            b(pf6.M0(2131745333, null), pf6.M0(2131745328, null));
            return;
        }
        if (!this.w) {
            b(pf6.M0(2131745109, null), pf6.M0(2131745108, null));
            return;
        }
        String M0 = pf6.M0(2131744481, null);
        int i = h.h.k.edit_date;
        b(M0, pf6.D(i != 0 ? i : r0.date));
    }

    @Override // ptb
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
            z87 z87Var = this.E;
            ol.r(z87Var);
            ol.e3(z87Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ol.r(this.E);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        int i;
        Paint U0;
        boolean z = this.y;
        stb stbVar = this.x;
        if (!z || (U0 = xtb.U0("paintDivider", stbVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(pf6.a0 ? 0.0f : ol.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (pf6.a0 ? ol.M(73.0f) : 0), getMeasuredHeight(), U0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        ih6 h = jh6.f(i2).h(this.n);
        tm tmVar = this.F;
        float f = tmVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        tm tmVar2 = this.G;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            tmVar2.getClass();
            e = tmVar2.e(false, 0.0f);
        } else {
            f = Math.abs(i - currentTime) / h.d;
            e = tmVar2.d(true);
        }
        float f2 = e;
        float f3 = f;
        if (f2 <= 0.0f) {
            return;
        }
        boolean z2 = pf6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(ol.M(13.0f), (getMeasuredHeight() / 2.0f) - ol.M(15.0f), ol.M(43.0f), (getMeasuredHeight() / 2.0f) + ol.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - ol.M(43.0f), (getMeasuredHeight() / 2.0f) - ol.M(15.0f), getMeasuredWidth() - ol.M(13.0f), (getMeasuredHeight() / 2.0f) + ol.M(15.0f));
        }
        canvas2.save();
        float S1 = ol.S1(0.6f, 1.0f, f2);
        canvas2.scale(S1, S1, rectF.centerX(), rectF.centerY());
        int v0 = xtb.v0(xtb.jj, stbVar);
        xtb.l2.setColor(v0);
        int alpha = xtb.l2.getAlpha();
        float f4 = alpha;
        xtb.l2.setAlpha((int) (0.2f * f4 * f2));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, xtb.l2);
        xtb.l2.setAlpha((int) (f4 * f2));
        canvas.drawArc(this.r, -90.0f, tmVar.e(false, f3) * (-360.0f), false, xtb.l2);
        xtb.l2.setAlpha(alpha);
        tn tnVar = this.I;
        if (h != null) {
            tnVar.t(pf6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = tnVar.i.length();
        float e2 = this.H.e(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
        tnVar.u(v0);
        tnVar.C = (int) (f2 * 255.0f);
        tnVar.setBounds((int) rectF.left, (int) (rectF.centerY() - ol.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + ol.M(12.0f)));
        tnVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (jh6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // ptb
    public final void updateColors() {
        int v0;
        eg0 eg0Var = this.a;
        if (eg0Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (v0 = xtb.v0(i, this.x)) == this.c) {
                    return;
                }
                this.c = v0;
                xtb.F1(eg0Var, v0, false);
                xtb.F1(eg0Var, v0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }
}
