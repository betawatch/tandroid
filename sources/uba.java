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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uba extends FrameLayout implements evb {
    public final k97 E;
    public final um F;
    public final um G;
    public final um H;
    public final un I;
    public final fg0 a;
    public final int b;
    public int c;
    public final int d;
    public final gta e;
    public final gta f;
    public final ImageView h;
    public long n;
    public final RectF r;
    public final boolean s;
    public final boolean w;
    public final hvb x;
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
    public uba(hvb hvbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i;
        int i2;
        int i3;
        this.b = -1;
        this.d = nic.t0;
        k97 k97Var = new k97(this, (byte) 28);
        this.E = k97Var;
        j63 j63Var = j63.h;
        this.F = new um(350L, this, j63Var);
        this.G = new um(350L, this, j63Var);
        this.H = new um(350L, this, j63Var);
        un unVar = new un(false, true, false);
        this.I = unVar;
        unVar.n(0.3f, 320L, j63Var);
        unVar.w(pl.M(12.0f));
        unVar.x(Typeface.DEFAULT_BOLD);
        unVar.b = 17;
        unVar.setCallback(this);
        this.x = hvbVar;
        this.s = z;
        this.w = z2;
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        boolean z3 = ag6.a0;
        addView(imageView, j0f.d(46, 46.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 13.0f, 0.0f, z3 ? 13.0f : 0.0f, 0.0f));
        gta gtaVar = new gta(context);
        this.f = gtaVar;
        gtaVar.setTextSize(16);
        gtaVar.setGravity(ag6.a0 ? 5 : 3);
        gtaVar.setTypeface(pl.o());
        boolean z4 = ag6.a0;
        addView(gtaVar, j0f.d(-1, 20.0f, (z4 ? 5 : 3) | 48, z4 ? 16.0f : 73.0f, 9.33f, z4 ? 73.0f : 16.0f, 0.0f));
        gta gtaVar2 = new gta(context);
        this.e = gtaVar2;
        gtaVar2.setTextSize(14);
        jwb.W(gtaVar2, lvb.A6, hvbVar);
        gtaVar2.setGravity(ag6.a0 ? 5 : 3);
        boolean z5 = ag6.a0;
        addView(gtaVar2, j0f.d(-1, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 16.0f : 73.0f, 33.0f, z5 ? 73.0f : 16.0f, 0.0f));
        gtaVar.setTag(Integer.valueOf(z ? z2 ? lvb.q7 : lvb.ij : lvb.fj));
        jwb.W(gtaVar, z ? z2 ? lvb.q7 : lvb.ij : lvb.fj, hvbVar);
        if (!z) {
            i = lvb.dj;
            i2 = lvb.ej;
        } else {
            if (z2) {
                i3 = lvb.nk;
                imageView.setTag(Integer.valueOf(i3));
                fg0 h0 = lvb.h0(pl.M(46.0f), lvb.v0(!z ? z2 ? lvb.nk : lvb.gj : lvb.dj, hvbVar), lvb.v0(!z ? z2 ? lvb.nk : lvb.gj : lvb.dj, hvbVar));
                this.a = h0;
                this.c = 0;
                this.b = !z ? z2 ? lvb.nk : lvb.gj : lvb.dj;
                if (z) {
                    Drawable mutate = getResources().getDrawable(R.drawable.pin).mutate();
                    jwb.x(this, mutate, lvb.ej, hvbVar, PorterDuff.Mode.MULTIPLY);
                    qo2 qo2Var = new qo2(h0, mutate);
                    int M = pl.M(46.0f);
                    int M2 = pl.M(46.0f);
                    qo2Var.h = M;
                    qo2Var.n = M2;
                    int M3 = pl.M(24.0f);
                    int M4 = pl.M(24.0f);
                    qo2Var.e = M3;
                    qo2Var.f = M4;
                    imageView.setBackgroundDrawable(qo2Var);
                } else {
                    this.r = new RectF();
                    jla jlaVar = new jla(getContext(), z2 ? 5 : 4);
                    jwb.x(this, jlaVar, lvb.hj, hvbVar, PorterDuff.Mode.MULTIPLY);
                    qo2 qo2Var2 = new qo2(h0, jlaVar);
                    int M5 = pl.M(46.0f);
                    int M6 = pl.M(46.0f);
                    qo2Var2.h = M5;
                    qo2Var2.n = M6;
                    imageView.setBackgroundDrawable(qo2Var2);
                    if (!z2) {
                        pl.r(k97Var);
                        pl.f3(k97Var, 1000L);
                    }
                }
                setWillNotDraw(false);
            }
            i = lvb.gj;
            i2 = lvb.hj;
        }
        i3 = i + i2;
        imageView.setTag(Integer.valueOf(i3));
        fg0 h02 = lvb.h0(pl.M(46.0f), lvb.v0(!z ? z2 ? lvb.nk : lvb.gj : lvb.dj, hvbVar), lvb.v0(!z ? z2 ? lvb.nk : lvb.gj : lvb.dj, hvbVar));
        this.a = h02;
        this.c = 0;
        this.b = !z ? z2 ? lvb.nk : lvb.gj : lvb.dj;
        if (z) {
        }
        setWillNotDraw(false);
    }

    private ImageView getImageView() {
        return this.h;
    }

    public final void a() {
        th6 h = uh6.f(this.d).h(this.n);
        if (h == null) {
            b(ag6.M0(2131745290, null), ag6.M0(2131745285, null));
            return;
        }
        if (!this.w) {
            b(ag6.M0(2131745066, null), ag6.M0(2131745065, null));
            return;
        }
        String M0 = ag6.M0(2131744436, null);
        int i = h.h.k.edit_date;
        b(M0, ag6.D(i != 0 ? i : r0.date));
    }

    @Override // evb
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
            k97 k97Var = this.E;
            pl.r(k97Var);
            pl.f3(k97Var, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pl.r(this.E);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e;
        int i;
        Paint U0;
        boolean z = this.y;
        hvb hvbVar = this.x;
        if (!z || (U0 = lvb.U0("paintDivider", hvbVar)) == null) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(ag6.a0 ? 0.0f : pl.M(73.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(73.0f) : 0), getMeasuredHeight(), U0);
        }
        if (this.w) {
            return;
        }
        int i2 = this.d;
        th6 h = uh6.f(i2).h(this.n);
        um umVar = this.F;
        float f = umVar.c;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        um umVar2 = this.G;
        if (h == null || (i = h.c) < currentTime || h.d == Integer.MAX_VALUE) {
            umVar2.getClass();
            e = umVar2.e(false, 0.0f);
        } else {
            f = Math.abs(i - currentTime) / h.d;
            e = umVar2.d(true);
        }
        float f2 = e;
        float f3 = f;
        if (f2 <= 0.0f) {
            return;
        }
        boolean z2 = ag6.a0;
        RectF rectF = this.r;
        if (z2) {
            rectF.set(pl.M(13.0f), (getMeasuredHeight() / 2.0f) - pl.M(15.0f), pl.M(43.0f), (getMeasuredHeight() / 2.0f) + pl.M(15.0f));
        } else {
            rectF.set(getMeasuredWidth() - pl.M(43.0f), (getMeasuredHeight() / 2.0f) - pl.M(15.0f), getMeasuredWidth() - pl.M(13.0f), (getMeasuredHeight() / 2.0f) + pl.M(15.0f));
        }
        canvas2.save();
        float T1 = pl.T1(0.6f, 1.0f, f2);
        canvas2.scale(T1, T1, rectF.centerX(), rectF.centerY());
        int v0 = lvb.v0(lvb.jj, hvbVar);
        lvb.l2.setColor(v0);
        int alpha = lvb.l2.getAlpha();
        float f4 = alpha;
        lvb.l2.setAlpha((int) (0.2f * f4 * f2));
        canvas2.drawArc(this.r, -90.0f, 360.0f, false, lvb.l2);
        lvb.l2.setAlpha((int) (f4 * f2));
        canvas.drawArc(this.r, -90.0f, umVar.e(false, f3) * (-360.0f), false, lvb.l2);
        lvb.l2.setAlpha(alpha);
        un unVar = this.I;
        if (h != null) {
            unVar.t(ag6.C(Math.abs(h.c - currentTime)), true, true);
        }
        int length = unVar.i.length();
        float e2 = this.H.e(false, length > 4 ? 0.75f : length > 3 ? 0.85f : 1.0f);
        canvas.scale(e2, e2, rectF.centerX(), rectF.centerY());
        unVar.u(v0);
        unVar.C = (int) (f2 * 255.0f);
        unVar.setBounds((int) rectF.left, (int) (rectF.centerY() - pl.M(13.0f)), (int) rectF.right, (int) (rectF.centerY() + pl.M(12.0f)));
        unVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(60.0f), TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        this.n = j;
        if (this.s) {
            a();
        }
    }

    public void setHasLocation(boolean z) {
        if (uh6.f(this.d).h(this.n) == null) {
            this.f.setAlpha(z ? 1.0f : 0.5f);
            this.e.setAlpha(z ? 1.0f : 0.5f);
            this.h.setAlpha(z ? 1.0f : 0.5f);
        }
        if (this.s) {
            a();
        }
    }

    @Override // evb
    public final void updateColors() {
        int v0;
        fg0 fg0Var = this.a;
        if (fg0Var != null) {
            try {
                int i = this.b;
                if (i < 0 || (v0 = lvb.v0(i, this.x)) == this.c) {
                    return;
                }
                this.c = v0;
                lvb.F1(fg0Var, v0, false);
                lvb.F1(fg0Var, v0, true);
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.invalidate();
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.I || super.verifyDrawable(drawable);
    }
}
