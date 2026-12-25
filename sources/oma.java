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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oma extends FrameLayout implements w6c {
    public final vj7 H;
    public final io I;
    public final io J;
    public final io K;
    public final jp L;
    public final k3a a;
    public final int b;
    public int c;
    public final int d;
    public final q4b e;
    public final q4b f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final z6c x;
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
    public oma(z6c z6cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = yuc.w0;
        vj7 vj7Var = new vj7(this, (byte) 27);
        this.H = vj7Var;
        k93 k93Var = k93.h;
        this.I = new io(350L, this, k93Var);
        this.J = new io(350L, this, k93Var);
        this.K = new io(350L, this, k93Var);
        jp jpVar = new jp(false, true, false);
        this.L = jpVar;
        jpVar.n(0.3f, 320L, k93Var);
        jpVar.w(cn.M(12.0f));
        jpVar.x(Typeface.DEFAULT_BOLD);
        jpVar.b = 17;
        jpVar.setCallback(this);
        this.x = z6cVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = uo6.a0;
        addView(imageView, eff.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        q4b q4bVar = new q4b(context);
        this.f = q4bVar;
        q4bVar.setTextSize(16);
        q4bVar.setGravity(uo6.a0 ? 5 : 3);
        q4bVar.setTypeface(cn.o());
        boolean z4 = uo6.a0;
        addView(q4bVar, eff.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        q4b q4bVar2 = new q4b(context);
        this.e = q4bVar2;
        q4bVar2.setTextSize(14);
        f8c.W(q4bVar2, d7c.u6, z6cVar);
        q4bVar2.setGravity(uo6.a0 ? 5 : 3);
        boolean z5 = uo6.a0;
        addView(q4bVar2, eff.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        q4bVar.setTag(Integer.valueOf(z ? z2 ? d7c.k7 : d7c.aj : d7c.Xi));
        f8c.W(q4bVar, z ? z2 ? d7c.k7 : d7c.aj : d7c.Xi, z6cVar);
        if (!z) {
            i = d7c.Vi;
            i2 = d7c.Wi;
        } else {
            if (z2) {
                i3 = d7c.fk;
                imageView.setTag(Integer.valueOf(i3));
                k3a g0 = d7c.g0(cn.M(46.0f), d7c.u0(!z ? z2 ? d7c.fk : d7c.Yi : d7c.Vi, z6cVar), d7c.u0(!z ? z2 ? d7c.fk : d7c.Yi : d7c.Vi, z6cVar));
                this.a = g0;
                this.c = 0;
                this.b = !z ? z2 ? d7c.fk : d7c.Yi : d7c.Vi;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    f8c.x(this, mutate, d7c.Wi, z6cVar, PorterDuff.Mode.MULTIPLY);
                    qr2 qr2Var = new qr2(g0, mutate);
                    int M = cn.M(46.0f);
                    int M2 = cn.M(46.0f);
                    qr2Var.h = M;
                    qr2Var.n = M2;
                    int M3 = cn.M(24.0f);
                    int M4 = cn.M(24.0f);
                    qr2Var.e = M3;
                    qr2Var.f = M4;
                    imageView.setBackgroundDrawable(qr2Var);
                } else {
                    this.r = new RectF();
                    nwa nwaVar = new nwa(getContext(), z2 ? 5 : 4);
                    f8c.x(this, nwaVar, d7c.Zi, z6cVar, PorterDuff.Mode.MULTIPLY);
                    qr2 qr2Var2 = new qr2(g0, nwaVar);
                    int M5 = cn.M(46.0f);
                    int M6 = cn.M(46.0f);
                    qr2Var2.h = M5;
                    qr2Var2.n = M6;
                    imageView.setBackgroundDrawable(qr2Var2);
                    if (!z2) {
                        cn.r(vj7Var);
                        cn.h3(vj7Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = d7c.Yi;
            i2 = d7c.Zi;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        k3a g02 = d7c.g0(cn.M(46.0f), d7c.u0(!z ? z2 ? d7c.fk : d7c.Yi : d7c.Vi, z6cVar), d7c.u0(!z ? z2 ? d7c.fk : d7c.Yi : d7c.Vi, z6cVar));
        this.a = g02;
        this.c = 0;
        this.b = !z ? z2 ? d7c.fk : d7c.Yi : d7c.Vi;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        oq6 h = pq6.f(this.d).h(this.n);
        if (h == null) {
            b(uo6.M0(2131745174, null), uo6.M0(2131745169, null));
            return;
        }
        if (!this.w) {
            b(uo6.M0(2131744950, null), uo6.M0(2131744949, null));
            return;
        }
        String M0 = uo6.M0(2131744291, null);
        int i = h.h.k.edit_date;
        b(M0, uo6.D(i != 0 ? i : r0.date));
    }

    @Override // w6c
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
            vj7 vj7Var = this.H;
            cn.r(vj7Var);
            cn.h3(vj7Var, 1000L);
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
        z6c z6cVar = this.x;
        if (!z || (V0 = d7c.V0(z6cVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(uo6.a0 ? 0.0f : cn.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(73.0f) : 0), getMeasuredHeight(), V0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        oq6 h = pq6.f(i2).h(this.n);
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
        boolean z2 = uo6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(cn.M(13.0f), (getMeasuredHeight() / 2.0f) - cn.M(15.0f), cn.M(43.0f), (getMeasuredHeight() / 2.0f) + cn.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - cn.M(43.0f), (getMeasuredHeight() / 2.0f) - cn.M(15.0f), getMeasuredWidth() - cn.M(13.0f), (getMeasuredHeight() / 2.0f) + cn.M(15.0f));
        }
        canvas2.save();
        float V1 = cn.V1(0.6f, 1.0f, f3);
        canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
        int u0 = d7c.u0(d7c.bj, z6cVar);
        d7c.f2.setColor(u0);
        int alpha = d7c.f2.getAlpha();
        float f5 = alpha;
        d7c.f2.setAlpha((int) (0.2f * f5 * f3));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, d7c.f2);
        d7c.f2.setAlpha((int) (f5 * f3));
        canvas.drawArc(this.r, -90.0f, ioVar.f(false, f4) * (-360.0f), false, d7c.f2);
        d7c.f2.setAlpha(alpha);
        jp jpVar = this.L;
        if (h != null) {
            jpVar.t(uo6.C(Math.abs(h.c - currentTime)), true, true);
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
        if (pq6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // w6c
    public final void updateColors() {
        int u0;
        k3a k3aVar = this.a;
        if (k3aVar != null) {
            try {
                int i = this.b;
                if (i < 0 || (u0 = d7c.u0(i, this.x)) == this.c) {
                    return;
                }
                this.c = u0;
                d7c.G1(k3aVar, u0, false);
                d7c.G1(k3aVar, u0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.L || super.verifyDrawable(drawable);
    }
}
