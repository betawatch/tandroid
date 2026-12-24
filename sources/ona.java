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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ona extends FrameLayout implements e8c {
    public final kk7 H;
    public final io I;
    public final io J;
    public final io K;
    public final jp L;
    public final l4a a;
    public final int b;
    public int c;
    public final int d;
    public final p5b e;
    public final p5b f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final h8c x;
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
    public ona(h8c h8cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = hwc.w0;
        kk7 kk7Var = new kk7(this, (byte) 27);
        this.H = kk7Var;
        m93 m93Var = m93.h;
        this.I = new io(350L, this, m93Var);
        this.J = new io(350L, this, m93Var);
        this.K = new io(350L, this, m93Var);
        jp jpVar = new jp(false, true, false);
        this.L = jpVar;
        jpVar.n(0.3f, 320L, m93Var);
        jpVar.w(cn.M(12.0f));
        jpVar.x(Typeface.DEFAULT_BOLD);
        jpVar.b = 17;
        jpVar.setCallback(this);
        this.x = h8cVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = xo6.a0;
        addView(imageView, mgf.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        p5b p5bVar = new p5b(context);
        this.f = p5bVar;
        p5bVar.setTextSize(16);
        p5bVar.setGravity(xo6.a0 ? 5 : 3);
        p5bVar.setTypeface(cn.o());
        boolean z4 = xo6.a0;
        addView(p5bVar, mgf.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        p5b p5bVar2 = new p5b(context);
        this.e = p5bVar2;
        p5bVar2.setTextSize(14);
        n9c.W(p5bVar2, l8c.u6, h8cVar);
        p5bVar2.setGravity(xo6.a0 ? 5 : 3);
        boolean z5 = xo6.a0;
        addView(p5bVar2, mgf.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        p5bVar.setTag(Integer.valueOf(z ? z2 ? l8c.k7 : l8c.aj : l8c.Xi));
        n9c.W(p5bVar, z ? z2 ? l8c.k7 : l8c.aj : l8c.Xi, h8cVar);
        if (!z) {
            i = l8c.Vi;
            i2 = l8c.Wi;
        } else {
            if (z2) {
                i3 = l8c.fk;
                imageView.setTag(Integer.valueOf(i3));
                l4a g0 = l8c.g0(cn.M(46.0f), l8c.u0(!z ? z2 ? l8c.fk : l8c.Yi : l8c.Vi, h8cVar), l8c.u0(!z ? z2 ? l8c.fk : l8c.Yi : l8c.Vi, h8cVar));
                this.a = g0;
                this.c = 0;
                this.b = !z ? z2 ? l8c.fk : l8c.Yi : l8c.Vi;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    n9c.x(this, mutate, l8c.Wi, h8cVar, PorterDuff.Mode.MULTIPLY);
                    sr2 sr2Var = new sr2(g0, mutate);
                    int M = cn.M(46.0f);
                    int M2 = cn.M(46.0f);
                    sr2Var.h = M;
                    sr2Var.n = M2;
                    int M3 = cn.M(24.0f);
                    int M4 = cn.M(24.0f);
                    sr2Var.e = M3;
                    sr2Var.f = M4;
                    imageView.setBackgroundDrawable(sr2Var);
                } else {
                    this.r = new RectF();
                    nxa nxaVar = new nxa(getContext(), z2 ? 5 : 4);
                    n9c.x(this, nxaVar, l8c.Zi, h8cVar, PorterDuff.Mode.MULTIPLY);
                    sr2 sr2Var2 = new sr2(g0, nxaVar);
                    int M5 = cn.M(46.0f);
                    int M6 = cn.M(46.0f);
                    sr2Var2.h = M5;
                    sr2Var2.n = M6;
                    imageView.setBackgroundDrawable(sr2Var2);
                    if (!z2) {
                        cn.r(kk7Var);
                        cn.h3(kk7Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = l8c.Yi;
            i2 = l8c.Zi;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        l4a g02 = l8c.g0(cn.M(46.0f), l8c.u0(!z ? z2 ? l8c.fk : l8c.Yi : l8c.Vi, h8cVar), l8c.u0(!z ? z2 ? l8c.fk : l8c.Yi : l8c.Vi, h8cVar));
        this.a = g02;
        this.c = 0;
        this.b = !z ? z2 ? l8c.fk : l8c.Yi : l8c.Vi;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        rq6 h = sq6.f(this.d).h(this.n);
        if (h == null) {
            b(xo6.M0(2131745171, null), xo6.M0(2131745166, null));
            return;
        }
        if (!this.w) {
            b(xo6.M0(2131744947, null), xo6.M0(2131744946, null));
            return;
        }
        String M0 = xo6.M0(2131744288, null);
        int i = h.h.k.edit_date;
        b(M0, xo6.D(i != 0 ? i : r0.date));
    }

    @Override // e8c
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
            kk7 kk7Var = this.H;
            cn.r(kk7Var);
            cn.h3(kk7Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn.r(this.H);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        int i;
        Paint V0;
        boolean z = this.y;
        h8c h8cVar = this.x;
        if (!z || (V0 = l8c.V0(h8cVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(xo6.a0 ? 0.0f : cn.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(73.0f) : 0), getMeasuredHeight(), V0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        rq6 h = sq6.f(i2).h(this.n);
        io ioVar = this.I;
        float f2 = ioVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        io ioVar2 = this.J;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            ioVar2.getClass();
            f = ioVar2.f(false, 0.0f);
        } else {
            f2 = Math.abs(i - currentTime) / h.d;
            f = ioVar2.e(true);
        }
        float f3 = f;
        float f4 = f2;
        if (f3 <= 0.0f) {
            return;
        }
        boolean z2 = xo6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(cn.M(13.0f), (getMeasuredHeight() / 2.0f) - cn.M(15.0f), cn.M(43.0f), (getMeasuredHeight() / 2.0f) + cn.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - cn.M(43.0f), (getMeasuredHeight() / 2.0f) - cn.M(15.0f), getMeasuredWidth() - cn.M(13.0f), (getMeasuredHeight() / 2.0f) + cn.M(15.0f));
        }
        canvas2.save();
        float V1 = cn.V1(0.6f, 1.0f, f3);
        canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
        int u0 = l8c.u0(l8c.bj, h8cVar);
        l8c.f2.setColor(u0);
        int alpha = l8c.f2.getAlpha();
        float f5 = alpha;
        l8c.f2.setAlpha((int) (0.2f * f5 * f3));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, l8c.f2);
        l8c.f2.setAlpha((int) (f5 * f3));
        canvas.drawArc(this.r, -90.0f, ioVar.f(false, f4) * (-360.0f), false, l8c.f2);
        l8c.f2.setAlpha(alpha);
        jp jpVar = this.L;
        if (h != null) {
            jpVar.t(xo6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = jpVar.i.length();
        float f6 = this.K.f(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(f6, f6, rectF.centerX(), rectF.centerY());
        jpVar.u(u0);
        jpVar.C = (int) (f3 * 255.0f);
        jpVar.setBounds((int) rectF.left, (int) (rectF.centerY() - cn.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + cn.M(12.0f)));
        jpVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (sq6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // e8c
    public final void updateColors() {
        int u0;
        l4a l4aVar = this.a;
        if (l4aVar != null) {
            try {
                int i = this.b;
                if (i < 0 || (u0 = l8c.u0(i, this.x)) == this.c) {
                    return;
                }
                this.c = u0;
                l8c.G1(l4aVar, u0, false);
                l8c.G1(l4aVar, u0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.L || super.verifyDrawable(drawable);
    }
}
