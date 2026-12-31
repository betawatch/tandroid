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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u8a extends FrameLayout implements tue {
    public final o6a H;
    public final un I;
    public final un J;
    public final un K;
    public final wo L;
    public final rq9 a;
    public final int b;
    public int c;
    public final int d;
    public final kpa e;
    public final kpa f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final wue x;
    public boolean y;

    /* JADX WARN: Removed duplicated region for block: B:45:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u8a(wue wueVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = zhf.w0;
        o6a o6aVar = new o6a(this, (byte) 1);
        this.H = o6aVar;
        t43 t43Var = t43.h;
        this.I = new un(350L, this, t43Var);
        this.J = new un(350L, this, t43Var);
        this.K = new un(350L, this, t43Var);
        wo woVar = new wo(false, true, false);
        this.L = woVar;
        woVar.n(0.3f, 320L, t43Var);
        woVar.w(pm.M(12.0f));
        woVar.x(Typeface.DEFAULT_BOLD);
        woVar.b = 17;
        woVar.setCallback(this);
        this.x = wueVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = rf6.a0;
        addView(imageView, g2i.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.f = kpaVar;
        kpaVar.setTextSize(16);
        kpaVar.setGravity(rf6.a0 ? 5 : 3);
        kpaVar.setTypeface(pm.o());
        boolean z4 = rf6.a0;
        addView(kpaVar, g2i.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        kpa kpaVar2 = new kpa(context);
        this.e = kpaVar2;
        kpaVar2.setTextSize(14);
        bwe.W(kpaVar2, ave.u6, wueVar);
        kpaVar2.setGravity(rf6.a0 ? 5 : 3);
        boolean z5 = rf6.a0;
        addView(kpaVar2, g2i.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        kpaVar.setTag(Integer.valueOf(z ? z2 ? ave.k7 : ave.aj : ave.Xi));
        bwe.W(kpaVar, z ? z2 ? ave.k7 : ave.aj : ave.Xi, wueVar);
        if (!z) {
            i = ave.Vi;
            i2 = ave.Wi;
        } else {
            if (z2) {
                i3 = ave.fk;
                imageView.setTag(Integer.valueOf(i3));
                rq9 g0 = ave.g0(pm.M(46.0f), ave.u0(!z ? z2 ? ave.fk : ave.Yi : ave.Vi, wueVar), ave.u0(!z ? z2 ? ave.fk : ave.Yi : ave.Vi, wueVar));
                this.a = g0;
                this.c = 0;
                this.b = !z ? z2 ? ave.fk : ave.Yi : ave.Vi;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    bwe.x(this, mutate, ave.Wi, wueVar, PorterDuff.Mode.MULTIPLY);
                    in2 in2Var = new in2(g0, mutate);
                    int M = pm.M(46.0f);
                    int M2 = pm.M(46.0f);
                    in2Var.h = M;
                    in2Var.n = M2;
                    int M3 = pm.M(24.0f);
                    int M4 = pm.M(24.0f);
                    in2Var.e = M3;
                    in2Var.f = M4;
                    imageView.setBackgroundDrawable(in2Var);
                } else {
                    this.r = new RectF();
                    fia fiaVar = new fia(getContext(), z2 ? 5 : 4);
                    bwe.x(this, fiaVar, ave.Zi, wueVar, PorterDuff.Mode.MULTIPLY);
                    in2 in2Var2 = new in2(g0, fiaVar);
                    int M5 = pm.M(46.0f);
                    int M6 = pm.M(46.0f);
                    in2Var2.h = M5;
                    in2Var2.n = M6;
                    imageView.setBackgroundDrawable(in2Var2);
                    if (!z2) {
                        pm.r(o6aVar);
                        pm.i3(o6aVar, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = ave.Yi;
            i2 = ave.Zi;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        rq9 g02 = ave.g0(pm.M(46.0f), ave.u0(!z ? z2 ? ave.fk : ave.Yi : ave.Vi, wueVar), ave.u0(!z ? z2 ? ave.fk : ave.Yi : ave.Vi, wueVar));
        this.a = g02;
        this.c = 0;
        this.b = !z ? z2 ? ave.fk : ave.Yi : ave.Vi;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        hh6 h = ih6.f(this.d).h(this.n);
        if (h == null) {
            b(rf6.M0(2131745141, null), rf6.M0(2131745136, null));
            return;
        }
        if (!this.w) {
            b(rf6.M0(2131744917, null), rf6.M0(2131744916, null));
            return;
        }
        String M0 = rf6.M0(2131744256, null);
        int i = h.h.k.edit_date;
        b(M0, rf6.D(i != 0 ? i : r0.date));
    }

    @Override // tue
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
            o6a o6aVar = this.H;
            pm.r(o6aVar);
            pm.i3(o6aVar, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm.r(this.H);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        int i;
        Paint V0;
        boolean z = this.y;
        wue wueVar = this.x;
        if (!z || (V0 = ave.V0(wueVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(rf6.a0 ? 0.0f : pm.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(73.0f) : 0), getMeasuredHeight(), V0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        hh6 h = ih6.f(i2).h(this.n);
        un unVar = this.I;
        float f2 = unVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        un unVar2 = this.J;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            unVar2.getClass();
            f = unVar2.f(false, 0.0f);
        } else {
            f2 = Math.abs(i - currentTime) / h.d;
            f = unVar2.e(true);
        }
        float f3 = f;
        float f4 = f2;
        if (f3 <= 0.0f) {
            return;
        }
        boolean z2 = rf6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(pm.M(13.0f), (getMeasuredHeight() / 2.0f) - pm.M(15.0f), pm.M(43.0f), (getMeasuredHeight() / 2.0f) + pm.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - pm.M(43.0f), (getMeasuredHeight() / 2.0f) - pm.M(15.0f), getMeasuredWidth() - pm.M(13.0f), (getMeasuredHeight() / 2.0f) + pm.M(15.0f));
        }
        canvas2.save();
        float V1 = pm.V1(0.6f, 1.0f, f3);
        canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
        int u0 = ave.u0(ave.bj, wueVar);
        ave.f2.setColor(u0);
        int alpha = ave.f2.getAlpha();
        float f5 = alpha;
        ave.f2.setAlpha((int) (0.2f * f5 * f3));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, ave.f2);
        ave.f2.setAlpha((int) (f5 * f3));
        canvas.drawArc(this.r, -90.0f, unVar.f(false, f4) * (-360.0f), false, ave.f2);
        ave.f2.setAlpha(alpha);
        wo woVar = this.L;
        if (h != null) {
            woVar.t(rf6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = woVar.i.length();
        float f6 = this.K.f(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(f6, f6, rectF.centerX(), rectF.centerY());
        woVar.u(u0);
        woVar.C = (int) (f3 * 255.0f);
        woVar.setBounds((int) rectF.left, (int) (rectF.centerY() - pm.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + pm.M(12.0f)));
        woVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (ih6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // tue
    public final void updateColors() {
        int u0;
        rq9 rq9Var = this.a;
        if (rq9Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (u0 = ave.u0(i, this.x)) == this.c) {
                    return;
                }
                this.c = u0;
                ave.G1(rq9Var, u0, false);
                ave.G1(rq9Var, u0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.L || super.verifyDrawable(drawable);
    }
}
