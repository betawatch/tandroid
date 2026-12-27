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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gma extends FrameLayout implements ypd {
    public final mj7 H;
    public final go I;
    public final go J;
    public final go K;
    public final hp L;
    public final f3a a;
    public final int b;
    public int c;
    public final int d;
    public final j4b e;
    public final j4b f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final bqd x;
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
    public gma(bqd bqdVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = aee.w0;
        mj7 mj7Var = new mj7(this, (byte) 27);
        this.H = mj7Var;
        c93 c93Var = c93.h;
        this.I = new go(350L, this, c93Var);
        this.J = new go(350L, this, c93Var);
        this.K = new go(350L, this, c93Var);
        hp hpVar = new hp(false, true, false);
        this.L = hpVar;
        hpVar.n(0.3f, 320L, c93Var);
        hpVar.w(an.M(12.0f));
        hpVar.x(Typeface.DEFAULT_BOLD);
        hpVar.b = 17;
        hpVar.setCallback(this);
        this.x = bqdVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = oo6.a0;
        addView(imageView, hyg.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        j4b j4bVar = new j4b(context);
        this.f = j4bVar;
        j4bVar.setTextSize(16);
        j4bVar.setGravity(oo6.a0 ? 5 : 3);
        j4bVar.setTypeface(an.o());
        boolean z4 = oo6.a0;
        addView(j4bVar, hyg.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        j4b j4bVar2 = new j4b(context);
        this.e = j4bVar2;
        j4bVar2.setTextSize(14);
        hrd.W(j4bVar2, fqd.u6, bqdVar);
        j4bVar2.setGravity(oo6.a0 ? 5 : 3);
        boolean z5 = oo6.a0;
        addView(j4bVar2, hyg.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        j4bVar.setTag(Integer.valueOf(z ? z2 ? fqd.k7 : fqd.aj : fqd.Xi));
        hrd.W(j4bVar, z ? z2 ? fqd.k7 : fqd.aj : fqd.Xi, bqdVar);
        if (!z) {
            i = fqd.Vi;
            i2 = fqd.Wi;
        } else {
            if (z2) {
                i3 = fqd.fk;
                imageView.setTag(Integer.valueOf(i3));
                f3a g0 = fqd.g0(an.M(46.0f), fqd.u0(!z ? z2 ? fqd.fk : fqd.Yi : fqd.Vi, bqdVar), fqd.u0(!z ? z2 ? fqd.fk : fqd.Yi : fqd.Vi, bqdVar));
                this.a = g0;
                this.c = 0;
                this.b = !z ? z2 ? fqd.fk : fqd.Yi : fqd.Vi;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    hrd.x(this, mutate, fqd.Wi, bqdVar, PorterDuff.Mode.MULTIPLY);
                    jr2 jr2Var = new jr2(g0, mutate);
                    int M = an.M(46.0f);
                    int M2 = an.M(46.0f);
                    jr2Var.h = M;
                    jr2Var.n = M2;
                    int M3 = an.M(24.0f);
                    int M4 = an.M(24.0f);
                    jr2Var.e = M3;
                    jr2Var.f = M4;
                    imageView.setBackgroundDrawable(jr2Var);
                } else {
                    this.r = new RectF();
                    fwa fwaVar = new fwa(getContext(), z2 ? 5 : 4);
                    hrd.x(this, fwaVar, fqd.Zi, bqdVar, PorterDuff.Mode.MULTIPLY);
                    jr2 jr2Var2 = new jr2(g0, fwaVar);
                    int M5 = an.M(46.0f);
                    int M6 = an.M(46.0f);
                    jr2Var2.h = M5;
                    jr2Var2.n = M6;
                    imageView.setBackgroundDrawable(jr2Var2);
                    if (!z2) {
                        an.r(mj7Var);
                        an.i3(mj7Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = fqd.Yi;
            i2 = fqd.Zi;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        f3a g02 = fqd.g0(an.M(46.0f), fqd.u0(!z ? z2 ? fqd.fk : fqd.Yi : fqd.Vi, bqdVar), fqd.u0(!z ? z2 ? fqd.fk : fqd.Yi : fqd.Vi, bqdVar));
        this.a = g02;
        this.c = 0;
        this.b = !z ? z2 ? fqd.fk : fqd.Yi : fqd.Vi;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        iq6 h = jq6.f(this.d).h(this.n);
        if (h == null) {
            b(oo6.M0(2131745174, null), oo6.M0(2131745169, null));
            return;
        }
        if (!this.w) {
            b(oo6.M0(2131744950, null), oo6.M0(2131744949, null));
            return;
        }
        String M0 = oo6.M0(2131744291, null);
        int i = h.h.k.edit_date;
        b(M0, oo6.D(i != 0 ? i : r0.date));
    }

    @Override // ypd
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
            mj7 mj7Var = this.H;
            an.r(mj7Var);
            an.i3(mj7Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an.r(this.H);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        int i;
        Paint V0;
        boolean z = this.y;
        bqd bqdVar = this.x;
        if (!z || (V0 = fqd.V0(bqdVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(oo6.a0 ? 0.0f : an.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(73.0f) : 0), getMeasuredHeight(), V0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        iq6 h = jq6.f(i2).h(this.n);
        go goVar = this.I;
        float f2 = goVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        go goVar2 = this.J;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            goVar2.getClass();
            f = goVar2.f(false, 0.0f);
        } else {
            f2 = Math.abs(i - currentTime) / h.d;
            f = goVar2.e(true);
        }
        float f3 = f;
        float f4 = f2;
        if (f3 <= 0.0f) {
            return;
        }
        boolean z2 = oo6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(an.M(13.0f), (getMeasuredHeight() / 2.0f) - an.M(15.0f), an.M(43.0f), (getMeasuredHeight() / 2.0f) + an.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - an.M(43.0f), (getMeasuredHeight() / 2.0f) - an.M(15.0f), getMeasuredWidth() - an.M(13.0f), (getMeasuredHeight() / 2.0f) + an.M(15.0f));
        }
        canvas2.save();
        float V1 = an.V1(0.6f, 1.0f, f3);
        canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
        int u0 = fqd.u0(fqd.bj, bqdVar);
        fqd.f2.setColor(u0);
        int alpha = fqd.f2.getAlpha();
        float f5 = alpha;
        fqd.f2.setAlpha((int) (0.2f * f5 * f3));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, fqd.f2);
        fqd.f2.setAlpha((int) (f5 * f3));
        canvas.drawArc(this.r, -90.0f, goVar.f(false, f4) * (-360.0f), false, fqd.f2);
        fqd.f2.setAlpha(alpha);
        hp hpVar = this.L;
        if (h != null) {
            hpVar.t(oo6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = hpVar.i.length();
        float f6 = this.K.f(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(f6, f6, rectF.centerX(), rectF.centerY());
        hpVar.u(u0);
        hpVar.C = (int) (f3 * 255.0f);
        hpVar.setBounds((int) rectF.left, (int) (rectF.centerY() - an.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + an.M(12.0f)));
        hpVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (jq6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // ypd
    public final void updateColors() {
        int u0;
        f3a f3aVar = this.a;
        if (f3aVar != null) {
            try {
                int i = this.b;
                if (i < 0 || (u0 = fqd.u0(i, this.x)) == this.c) {
                    return;
                }
                this.c = u0;
                fqd.G1(f3aVar, u0, false);
                fqd.G1(f3aVar, u0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.L || super.verifyDrawable(drawable);
    }
}
