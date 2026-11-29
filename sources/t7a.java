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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class t7a extends FrameLayout implements tqb {
    public final pk7 E;
    public final mn F;
    public final mn G;
    public final mn H;
    public final io I;
    public final hg0 a;
    public final int b;
    public int c;
    public final int d;
    public final yoa e;
    public final yoa f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final wqb x;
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
    public t7a(wqb wqbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = aec.t0;
        pk7 pk7Var = new pk7(this, (byte) 26);
        this.E = pk7Var;
        r53 r53Var = r53.h;
        this.F = new mn(350L, this, r53Var);
        this.G = new mn(350L, this, r53Var);
        this.H = new mn(350L, this, r53Var);
        io ioVar = new io(false, true, false);
        this.I = ioVar;
        ioVar.n(0.3f, 320L, r53Var);
        ioVar.w(hm.L(12.0f));
        ioVar.x(Typeface.DEFAULT_BOLD);
        ioVar.b = 17;
        ioVar.setCallback(this);
        this.x = wqbVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = nd6.a0;
        addView(imageView, dve.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        yoa yoaVar = new yoa(context);
        this.f = yoaVar;
        yoaVar.setTextSize(16);
        yoaVar.setGravity(nd6.a0 ? 5 : 3);
        yoaVar.setTypeface(hm.o());
        boolean z4 = nd6.a0;
        addView(yoaVar, dve.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        yoa yoaVar2 = new yoa(context);
        this.e = yoaVar2;
        yoaVar2.setTextSize(14);
        asb.W(yoaVar2, brb.A6, wqbVar);
        yoaVar2.setGravity(nd6.a0 ? 5 : 3);
        boolean z5 = nd6.a0;
        addView(yoaVar2, dve.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        yoaVar.setTag(Integer.valueOf(z ? z2 ? brb.q7 : brb.ij : brb.fj));
        asb.W(yoaVar, z ? z2 ? brb.q7 : brb.ij : brb.fj, wqbVar);
        if (!z) {
            i = brb.dj;
            i2 = brb.ej;
        } else {
            if (z2) {
                i3 = brb.nk;
                imageView.setTag(Integer.valueOf(i3));
                hg0 h0 = brb.h0(hm.L(46.0f), brb.v0(!z ? z2 ? brb.nk : brb.gj : brb.dj, wqbVar), brb.v0(!z ? z2 ? brb.nk : brb.gj : brb.dj, wqbVar));
                this.a = h0;
                this.c = 0;
                this.b = !z ? z2 ? brb.nk : brb.gj : brb.dj;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    asb.x(this, mutate, brb.ej, wqbVar, PorterDuff.Mode.MULTIPLY);
                    go2 go2Var = new go2(h0, mutate);
                    int L = hm.L(46.0f);
                    int L2 = hm.L(46.0f);
                    go2Var.h = L;
                    go2Var.n = L2;
                    int L3 = hm.L(24.0f);
                    int L4 = hm.L(24.0f);
                    go2Var.e = L3;
                    go2Var.f = L4;
                    imageView.setBackgroundDrawable(go2Var);
                } else {
                    this.r = new RectF();
                    iha ihaVar = new iha(getContext(), z2 ? 5 : 4);
                    asb.x(this, ihaVar, brb.hj, wqbVar, PorterDuff.Mode.MULTIPLY);
                    go2 go2Var2 = new go2(h0, ihaVar);
                    int L5 = hm.L(46.0f);
                    int L6 = hm.L(46.0f);
                    go2Var2.h = L5;
                    go2Var2.n = L6;
                    imageView.setBackgroundDrawable(go2Var2);
                    if (!z2) {
                        hm.r(pk7Var);
                        hm.d3(pk7Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = brb.gj;
            i2 = brb.hj;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        hg0 h02 = brb.h0(hm.L(46.0f), brb.v0(!z ? z2 ? brb.nk : brb.gj : brb.dj, wqbVar), brb.v0(!z ? z2 ? brb.nk : brb.gj : brb.dj, wqbVar));
        this.a = h02;
        this.c = 0;
        this.b = !z ? z2 ? brb.nk : brb.gj : brb.dj;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        gf6 h = hf6.f(this.d).h(this.n);
        if (h == null) {
            b(nd6.M0(2131745314, null), nd6.M0(2131745309, null));
            return;
        }
        if (!this.w) {
            b(nd6.M0(2131745090, null), nd6.M0(2131745089, null));
            return;
        }
        String M0 = nd6.M0(2131744463, null);
        int i = h.h.k.edit_date;
        b(M0, nd6.D(i != 0 ? i : r0.date));
    }

    @Override // tqb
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
            pk7 pk7Var = this.E;
            hm.r(pk7Var);
            hm.d3(pk7Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hm.r(this.E);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        int i;
        Paint U0;
        boolean z = this.y;
        wqb wqbVar = this.x;
        if (!z || (U0 = brb.U0("paintDivider", wqbVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(nd6.a0 ? 0.0f : hm.L(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(73.0f) : 0), getMeasuredHeight(), U0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        gf6 h = hf6.f(i2).h(this.n);
        mn mnVar = this.F;
        float f = mnVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        mn mnVar2 = this.G;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            mnVar2.getClass();
            e = mnVar2.e(false, 0.0f);
        } else {
            f = Math.abs(i - currentTime) / h.d;
            e = mnVar2.d(true);
        }
        float f2 = e;
        float f3 = f;
        if (f2 <= 0.0f) {
            return;
        }
        boolean z2 = nd6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(hm.L(13.0f), (getMeasuredHeight() / 2.0f) - hm.L(15.0f), hm.L(43.0f), (getMeasuredHeight() / 2.0f) + hm.L(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - hm.L(43.0f), (getMeasuredHeight() / 2.0f) - hm.L(15.0f), getMeasuredWidth() - hm.L(13.0f), (getMeasuredHeight() / 2.0f) + hm.L(15.0f));
        }
        canvas2.save();
        float R1 = hm.R1(0.6f, 1.0f, f2);
        canvas2.scale(R1, R1, rectF.centerX(), rectF.centerY());
        int v0 = brb.v0(brb.jj, wqbVar);
        brb.l2.setColor(v0);
        int alpha = brb.l2.getAlpha();
        float f4 = alpha;
        brb.l2.setAlpha((int) (0.2f * f4 * f2));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, brb.l2);
        brb.l2.setAlpha((int) (f4 * f2));
        canvas.drawArc(this.r, -90.0f, mnVar.e(false, f3) * (-360.0f), false, brb.l2);
        brb.l2.setAlpha(alpha);
        io ioVar = this.I;
        if (h != null) {
            ioVar.t(nd6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = ioVar.i.length();
        float e2 = this.H.e(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
        ioVar.u(v0);
        ioVar.C = (int) (f2 * 255.0f);
        ioVar.setBounds((int) rectF.left, (int) (rectF.centerY() - hm.L(13.0f)), (int) rectF.right, (int) (rectF.centerY() + hm.L(12.0f)));
        ioVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (hf6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // tqb
    public final void updateColors() {
        int v0;
        hg0 hg0Var = this.a;
        if (hg0Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (v0 = brb.v0(i, this.x)) == this.c) {
                    return;
                }
                this.c = v0;
                brb.F1(hg0Var, v0, false);
                brb.F1(hg0Var, v0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }
}
