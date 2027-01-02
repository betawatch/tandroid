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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i4a extends FrameLayout implements xue {
    public final wq9 H;
    public final un I;
    public final un J;
    public final un K;
    public final wo L;
    public final km9 a;
    public final int b;
    public int c;
    public final int d;
    public final nka e;
    public final nka f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final ave x;
    public boolean y;

    /* JADX WARN: Removed duplicated region for block: B:45:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i4a(ave aveVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = yhf.w0;
        wq9 wq9Var = new wq9(this, (byte) 4);
        this.H = wq9Var;
        q33 q33Var = q33.h;
        this.I = new un(350L, this, q33Var);
        this.J = new un(350L, this, q33Var);
        this.K = new un(350L, this, q33Var);
        wo woVar = new wo(false, true, false);
        this.L = woVar;
        woVar.n(0.3f, 320L, q33Var);
        woVar.w(pm.M(12.0f));
        woVar.x(Typeface.DEFAULT_BOLD);
        woVar.b = 17;
        woVar.setCallback(this);
        this.x = aveVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = md6.a0;
        addView(imageView, f2i.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        nka nkaVar = new nka(context);
        this.f = nkaVar;
        nkaVar.setTextSize(16);
        nkaVar.setGravity(md6.a0 ? 5 : 3);
        nkaVar.setTypeface(pm.o());
        boolean z4 = md6.a0;
        addView(nkaVar, f2i.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        nka nkaVar2 = new nka(context);
        this.e = nkaVar2;
        nkaVar2.setTextSize(14);
        fwe.W(nkaVar2, eve.u6, aveVar);
        nkaVar2.setGravity(md6.a0 ? 5 : 3);
        boolean z5 = md6.a0;
        addView(nkaVar2, f2i.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        nkaVar.setTag(Integer.valueOf(z ? z2 ? eve.k7 : eve.aj : eve.Xi));
        fwe.W(nkaVar, z ? z2 ? eve.k7 : eve.aj : eve.Xi, aveVar);
        if (!z) {
            i = eve.Vi;
            i2 = eve.Wi;
        } else {
            if (z2) {
                i3 = eve.fk;
                imageView.setTag(Integer.valueOf(i3));
                km9 g0 = eve.g0(pm.M(46.0f), eve.u0(!z ? z2 ? eve.fk : eve.Yi : eve.Vi, aveVar), eve.u0(!z ? z2 ? eve.fk : eve.Yi : eve.Vi, aveVar));
                this.a = g0;
                this.c = 0;
                this.b = !z ? z2 ? eve.fk : eve.Yi : eve.Vi;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    fwe.x(this, mutate, eve.Wi, aveVar, PorterDuff.Mode.MULTIPLY);
                    mm2 mm2Var = new mm2(g0, mutate);
                    int M = pm.M(46.0f);
                    int M2 = pm.M(46.0f);
                    mm2Var.h = M;
                    mm2Var.n = M2;
                    int M3 = pm.M(24.0f);
                    int M4 = pm.M(24.0f);
                    mm2Var.e = M3;
                    mm2Var.f = M4;
                    imageView.setBackgroundDrawable(mm2Var);
                } else {
                    this.r = new RectF();
                    pda pdaVar = new pda(getContext(), z2 ? (byte) 5 : (byte) 4);
                    fwe.x(this, pdaVar, eve.Zi, aveVar, PorterDuff.Mode.MULTIPLY);
                    mm2 mm2Var2 = new mm2(g0, pdaVar);
                    int M5 = pm.M(46.0f);
                    int M6 = pm.M(46.0f);
                    mm2Var2.h = M5;
                    mm2Var2.n = M6;
                    imageView.setBackgroundDrawable(mm2Var2);
                    if (!z2) {
                        pm.r(wq9Var);
                        pm.i3(wq9Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = eve.Yi;
            i2 = eve.Zi;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        km9 g02 = eve.g0(pm.M(46.0f), eve.u0(!z ? z2 ? eve.fk : eve.Yi : eve.Vi, aveVar), eve.u0(!z ? z2 ? eve.fk : eve.Yi : eve.Vi, aveVar));
        this.a = g02;
        this.c = 0;
        this.b = !z ? z2 ? eve.fk : eve.Yi : eve.Vi;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        cf6 h = df6.f(this.d).h(this.n);
        if (h == null) {
            b(md6.M0(2131745141, null), md6.M0(2131745136, null));
            return;
        }
        if (!this.w) {
            b(md6.M0(2131744917, null), md6.M0(2131744916, null));
            return;
        }
        String M0 = md6.M0(2131744221, null);
        int i = h.h.k.edit_date;
        b(M0, md6.D(i != 0 ? i : r0.date));
    }

    @Override // xue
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
            wq9 wq9Var = this.H;
            pm.r(wq9Var);
            pm.i3(wq9Var, 1000L);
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
        ave aveVar = this.x;
        if (!z || (V0 = eve.V0(aveVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(md6.a0 ? 0.0f : pm.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(73.0f) : 0), getMeasuredHeight(), V0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        cf6 h = df6.f(i2).h(this.n);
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
        boolean z2 = md6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(pm.M(13.0f), (getMeasuredHeight() / 2.0f) - pm.M(15.0f), pm.M(43.0f), (getMeasuredHeight() / 2.0f) + pm.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - pm.M(43.0f), (getMeasuredHeight() / 2.0f) - pm.M(15.0f), getMeasuredWidth() - pm.M(13.0f), (getMeasuredHeight() / 2.0f) + pm.M(15.0f));
        }
        canvas2.save();
        float V1 = pm.V1(0.6f, 1.0f, f3);
        canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
        int u0 = eve.u0(eve.bj, aveVar);
        eve.f2.setColor(u0);
        int alpha = eve.f2.getAlpha();
        float f5 = alpha;
        eve.f2.setAlpha((int) (0.2f * f5 * f3));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, eve.f2);
        eve.f2.setAlpha((int) (f5 * f3));
        canvas.drawArc(this.r, -90.0f, unVar.f(false, f4) * (-360.0f), false, eve.f2);
        eve.f2.setAlpha(alpha);
        wo woVar = this.L;
        if (h != null) {
            woVar.t(md6.C(Math.abs(h.c - currentTime)), true, true);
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
        if (df6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // xue
    public final void updateColors() {
        int u0;
        km9 km9Var = this.a;
        if (km9Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (u0 = eve.u0(i, this.x)) == this.c) {
                    return;
                }
                this.c = u0;
                eve.G1(km9Var, u0, false);
                eve.G1(km9Var, u0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.L || super.verifyDrawable(drawable);
    }
}
