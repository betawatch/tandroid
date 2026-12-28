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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eda extends FrameLayout implements tie {
    public final uaa H;
    public final sn I;
    public final sn J;
    public final sn K;
    public final uo L;
    public final wu9 a;
    public final int b;
    public int c;
    public final int d;
    public final hua e;
    public final hua f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final wie x;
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
    public eda(wie wieVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = b6f.w0;
        uaa uaaVar = new uaa(this, (byte) 1);
        this.H = uaaVar;
        h63 h63Var = h63.h;
        this.I = new sn(350L, this, h63Var);
        this.J = new sn(350L, this, h63Var);
        this.K = new sn(350L, this, h63Var);
        uo uoVar = new uo(false, true, false);
        this.L = uoVar;
        uoVar.n(0.3f, 320L, h63Var);
        uoVar.w(nm.M(12.0f));
        uoVar.x(Typeface.DEFAULT_BOLD);
        uoVar.b = 17;
        uoVar.setCallback(this);
        this.x = wieVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = ki6.a0;
        addView(imageView, nqh.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        hua huaVar = new hua(context);
        this.f = huaVar;
        huaVar.setTextSize(16);
        huaVar.setGravity(ki6.a0 ? 5 : 3);
        huaVar.setTypeface(nm.o());
        boolean z4 = ki6.a0;
        addView(huaVar, nqh.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        hua huaVar2 = new hua(context);
        this.e = huaVar2;
        huaVar2.setTextSize(14);
        cke.W(huaVar2, aje.u6, wieVar);
        huaVar2.setGravity(ki6.a0 ? 5 : 3);
        boolean z5 = ki6.a0;
        addView(huaVar2, nqh.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        huaVar.setTag(Integer.valueOf(z ? z2 ? aje.k7 : aje.aj : aje.Xi));
        cke.W(huaVar, z ? z2 ? aje.k7 : aje.aj : aje.Xi, wieVar);
        if (!z) {
            i = aje.Vi;
            i2 = aje.Wi;
        } else {
            if (z2) {
                i3 = aje.fk;
                imageView.setTag(Integer.valueOf(i3));
                wu9 g0 = aje.g0(nm.M(46.0f), aje.u0(!z ? z2 ? aje.fk : aje.Yi : aje.Vi, wieVar), aje.u0(!z ? z2 ? aje.fk : aje.Yi : aje.Vi, wieVar));
                this.a = g0;
                this.c = 0;
                this.b = !z ? z2 ? aje.fk : aje.Yi : aje.Vi;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    cke.x(this, mutate, aje.Wi, wieVar, PorterDuff.Mode.MULTIPLY);
                    vo2 vo2Var = new vo2(g0, mutate);
                    int M = nm.M(46.0f);
                    int M2 = nm.M(46.0f);
                    vo2Var.h = M;
                    vo2Var.n = M2;
                    int M3 = nm.M(24.0f);
                    int M4 = nm.M(24.0f);
                    vo2Var.e = M3;
                    vo2Var.f = M4;
                    imageView.setBackgroundDrawable(vo2Var);
                } else {
                    this.r = new RectF();
                    vma vmaVar = new vma(getContext(), z2 ? 5 : 4);
                    cke.x(this, vmaVar, aje.Zi, wieVar, PorterDuff.Mode.MULTIPLY);
                    vo2 vo2Var2 = new vo2(g0, vmaVar);
                    int M5 = nm.M(46.0f);
                    int M6 = nm.M(46.0f);
                    vo2Var2.h = M5;
                    vo2Var2.n = M6;
                    imageView.setBackgroundDrawable(vo2Var2);
                    if (!z2) {
                        nm.r(uaaVar);
                        nm.i3(uaaVar, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = aje.Yi;
            i2 = aje.Zi;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        wu9 g02 = aje.g0(nm.M(46.0f), aje.u0(!z ? z2 ? aje.fk : aje.Yi : aje.Vi, wieVar), aje.u0(!z ? z2 ? aje.fk : aje.Yi : aje.Vi, wieVar));
        this.a = g02;
        this.c = 0;
        this.b = !z ? z2 ? aje.fk : aje.Yi : aje.Vi;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        dk6 h = ek6.f(this.d).h(this.n);
        if (h == null) {
            b(ki6.M0(2131745174, null), ki6.M0(2131745169, null));
            return;
        }
        if (!this.w) {
            b(ki6.M0(2131744950, null), ki6.M0(2131744949, null));
            return;
        }
        String M0 = ki6.M0(2131744291, null);
        int i = h.h.k.edit_date;
        b(M0, ki6.D(i != 0 ? i : r0.date));
    }

    @Override // tie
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
            uaa uaaVar = this.H;
            nm.r(uaaVar);
            nm.i3(uaaVar, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nm.r(this.H);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        int i;
        Paint V0;
        boolean z = this.y;
        wie wieVar = this.x;
        if (!z || (V0 = aje.V0(wieVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(ki6.a0 ? 0.0f : nm.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(73.0f) : 0), getMeasuredHeight(), V0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        dk6 h = ek6.f(i2).h(this.n);
        sn snVar = this.I;
        float f2 = snVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        sn snVar2 = this.J;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            snVar2.getClass();
            f = snVar2.f(false, 0.0f);
        } else {
            f2 = Math.abs(i - currentTime) / h.d;
            f = snVar2.e(true);
        }
        float f3 = f;
        float f4 = f2;
        if (f3 <= 0.0f) {
            return;
        }
        boolean z2 = ki6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(nm.M(13.0f), (getMeasuredHeight() / 2.0f) - nm.M(15.0f), nm.M(43.0f), (getMeasuredHeight() / 2.0f) + nm.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - nm.M(43.0f), (getMeasuredHeight() / 2.0f) - nm.M(15.0f), getMeasuredWidth() - nm.M(13.0f), (getMeasuredHeight() / 2.0f) + nm.M(15.0f));
        }
        canvas2.save();
        float V1 = nm.V1(0.6f, 1.0f, f3);
        canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
        int u0 = aje.u0(aje.bj, wieVar);
        aje.f2.setColor(u0);
        int alpha = aje.f2.getAlpha();
        float f5 = alpha;
        aje.f2.setAlpha((int) (0.2f * f5 * f3));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, aje.f2);
        aje.f2.setAlpha((int) (f5 * f3));
        canvas.drawArc(this.r, -90.0f, snVar.f(false, f4) * (-360.0f), false, aje.f2);
        aje.f2.setAlpha(alpha);
        uo uoVar = this.L;
        if (h != null) {
            uoVar.t(ki6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = uoVar.i.length();
        float f6 = this.K.f(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(f6, f6, rectF.centerX(), rectF.centerY());
        uoVar.u(u0);
        uoVar.C = (int) (f3 * 255.0f);
        uoVar.setBounds((int) rectF.left, (int) (rectF.centerY() - nm.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + nm.M(12.0f)));
        uoVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (ek6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // tie
    public final void updateColors() {
        int u0;
        wu9 wu9Var = this.a;
        if (wu9Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (u0 = aje.u0(i, this.x)) == this.c) {
                    return;
                }
                this.c = u0;
                aje.G1(wu9Var, u0, false);
                aje.G1(wu9Var, u0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.L || super.verifyDrawable(drawable);
    }
}
