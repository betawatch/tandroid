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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t8a extends FrameLayout implements qrb {
    public final wk7 E;
    public final mm F;
    public final mm G;
    public final mm H;
    public final hn I;
    public final hf0 a;
    public final int b;
    public int c;
    public final int d;
    public final xpa e;
    public final xpa f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final trb x;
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
    public t8a(trb trbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = wec.t0;
        wk7 wk7Var = new wk7(this, (byte) 26);
        this.E = wk7Var;
        v43 v43Var = v43.h;
        this.F = new mm(350L, this, v43Var);
        this.G = new mm(350L, this, v43Var);
        this.H = new mm(350L, this, v43Var);
        hn hnVar = new hn(false, true, false);
        this.I = hnVar;
        hnVar.n(0.3f, 320L, v43Var);
        hnVar.w(hl.M(12.0f));
        hnVar.x(Typeface.DEFAULT_BOLD);
        hnVar.b = 17;
        hnVar.setCallback(this);
        this.x = trbVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = xd6.a0;
        addView(imageView, rwe.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        xpa xpaVar = new xpa(context);
        this.f = xpaVar;
        xpaVar.setTextSize(16);
        xpaVar.setGravity(xd6.a0 ? 5 : 3);
        xpaVar.setTypeface(hl.o());
        boolean z4 = xd6.a0;
        addView(xpaVar, rwe.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        xpa xpaVar2 = new xpa(context);
        this.e = xpaVar2;
        xpaVar2.setTextSize(14);
        vsb.W(xpaVar2, xrb.A6, trbVar);
        xpaVar2.setGravity(xd6.a0 ? 5 : 3);
        boolean z5 = xd6.a0;
        addView(xpaVar2, rwe.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        xpaVar.setTag(Integer.valueOf(z ? z2 ? xrb.q7 : xrb.ij : xrb.fj));
        vsb.W(xpaVar, z ? z2 ? xrb.q7 : xrb.ij : xrb.fj, trbVar);
        if (!z) {
            i = xrb.dj;
            i2 = xrb.ej;
        } else {
            if (z2) {
                i3 = xrb.nk;
                imageView.setTag(Integer.valueOf(i3));
                hf0 h0 = xrb.h0(hl.M(46.0f), xrb.v0(!z ? z2 ? xrb.nk : xrb.gj : xrb.dj, trbVar), xrb.v0(!z ? z2 ? xrb.nk : xrb.gj : xrb.dj, trbVar));
                this.a = h0;
                this.c = 0;
                this.b = !z ? z2 ? xrb.nk : xrb.gj : xrb.dj;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    vsb.x(this, mutate, xrb.ej, trbVar, PorterDuff.Mode.MULTIPLY);
                    jn2 jn2Var = new jn2(h0, mutate);
                    int M = hl.M(46.0f);
                    int M2 = hl.M(46.0f);
                    jn2Var.h = M;
                    jn2Var.n = M2;
                    int M3 = hl.M(24.0f);
                    int M4 = hl.M(24.0f);
                    jn2Var.e = M3;
                    jn2Var.f = M4;
                    imageView.setBackgroundDrawable(jn2Var);
                } else {
                    this.r = new RectF();
                    hia hiaVar = new hia(getContext(), z2 ? 5 : 4);
                    vsb.x(this, hiaVar, xrb.hj, trbVar, PorterDuff.Mode.MULTIPLY);
                    jn2 jn2Var2 = new jn2(h0, hiaVar);
                    int M5 = hl.M(46.0f);
                    int M6 = hl.M(46.0f);
                    jn2Var2.h = M5;
                    jn2Var2.n = M6;
                    imageView.setBackgroundDrawable(jn2Var2);
                    if (!z2) {
                        hl.r(wk7Var);
                        hl.e3(wk7Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = xrb.gj;
            i2 = xrb.hj;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        hf0 h02 = xrb.h0(hl.M(46.0f), xrb.v0(!z ? z2 ? xrb.nk : xrb.gj : xrb.dj, trbVar), xrb.v0(!z ? z2 ? xrb.nk : xrb.gj : xrb.dj, trbVar));
        this.a = h02;
        this.c = 0;
        this.b = !z ? z2 ? xrb.nk : xrb.gj : xrb.dj;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        qf6 h = rf6.f(this.d).h(this.n);
        if (h == null) {
            b(xd6.M0(2131745338, null), xd6.M0(2131745333, null));
            return;
        }
        if (!this.w) {
            b(xd6.M0(2131745114, null), xd6.M0(2131745113, null));
            return;
        }
        String M0 = xd6.M0(2131744487, null);
        int i = h.h.k.edit_date;
        b(M0, xd6.D(i != 0 ? i : r0.date));
    }

    @Override // qrb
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
            wk7 wk7Var = this.E;
            hl.r(wk7Var);
            hl.e3(wk7Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hl.r(this.E);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        int i;
        Paint U0;
        boolean z = this.y;
        trb trbVar = this.x;
        if (!z || (U0 = xrb.U0("paintDivider", trbVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(xd6.a0 ? 0.0f : hl.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(73.0f) : 0), getMeasuredHeight(), U0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        qf6 h = rf6.f(i2).h(this.n);
        mm mmVar = this.F;
        float f = mmVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        mm mmVar2 = this.G;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            mmVar2.getClass();
            e = mmVar2.e(false, 0.0f);
        } else {
            f = Math.abs(i - currentTime) / h.d;
            e = mmVar2.d(true);
        }
        float f2 = e;
        float f3 = f;
        if (f2 <= 0.0f) {
            return;
        }
        boolean z2 = xd6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(hl.M(13.0f), (getMeasuredHeight() / 2.0f) - hl.M(15.0f), hl.M(43.0f), (getMeasuredHeight() / 2.0f) + hl.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - hl.M(43.0f), (getMeasuredHeight() / 2.0f) - hl.M(15.0f), getMeasuredWidth() - hl.M(13.0f), (getMeasuredHeight() / 2.0f) + hl.M(15.0f));
        }
        canvas2.save();
        float S1 = hl.S1(0.6f, 1.0f, f2);
        canvas2.scale(S1, S1, rectF.centerX(), rectF.centerY());
        int v0 = xrb.v0(xrb.jj, trbVar);
        xrb.l2.setColor(v0);
        int alpha = xrb.l2.getAlpha();
        float f4 = alpha;
        xrb.l2.setAlpha((int) (0.2f * f4 * f2));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, xrb.l2);
        xrb.l2.setAlpha((int) (f4 * f2));
        canvas.drawArc(this.r, -90.0f, mmVar.e(false, f3) * (-360.0f), false, xrb.l2);
        xrb.l2.setAlpha(alpha);
        hn hnVar = this.I;
        if (h != null) {
            hnVar.t(xd6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = hnVar.i.length();
        float e2 = this.H.e(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
        hnVar.u(v0);
        hnVar.C = (int) (f2 * 255.0f);
        hnVar.setBounds((int) rectF.left, (int) (rectF.centerY() - hl.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + hl.M(12.0f)));
        hnVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (rf6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // qrb
    public final void updateColors() {
        int v0;
        hf0 hf0Var = this.a;
        if (hf0Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (v0 = xrb.v0(i, this.x)) == this.c) {
                    return;
                }
                this.c = v0;
                xrb.F1(hf0Var, v0, false);
                xrb.F1(hf0Var, v0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }
}
