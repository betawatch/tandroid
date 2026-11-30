// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class jk9 extends ImageView implements qrb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final trb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public jk9(int i, trb trbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = xrb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = trbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        c3f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Fi));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(this.f));
    }

    public final void b() {
        if (this.s) {
            this.s = false;
            updateColors();
        }
    }

    public final void c(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        updateColors();
    }

    public final void d() {
        this.c = true;
        lk9 lk9Var = new lk9(getContext(), this.b);
        lk9Var.d = this.f;
        lk9Var.a(this.d);
        setImageDrawable(lk9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (!this.c) {
            hl.M3(this, i);
            return;
        }
        lk9 lk9Var = new lk9(getContext(), i);
        lk9Var.d = this.f;
        lk9Var.a(this.d);
        hl.N3(this, lk9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        animate.alpha(z ? 1.0f : 0.5f).setDuration(320L).setInterpolator(v43.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof lk9) {
            ((lk9) getDrawable()).a(z);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setSelected(boolean z) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        updateColors();
    }

    @Override // qrb
    public final void updateColors() {
        boolean z = this.r;
        trb trbVar = this.h;
        if (!z) {
            setBackground(xrb.Z(xrb.v0(this.f, trbVar), xrb.v0(xrb.i6, trbVar), hl.M(this.e), hl.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.G6, trbVar), PorterDuff.Mode.SRC_IN));
        } else {
            int w0 = xrb.w0(null, this.s ? xrb.Fi : xrb.G6, false);
            setBackground(xrb.Z(xrb.v(xrb.v0(this.f, trbVar), xrb.p1(0.1f, w0)), xrb.p1(0.1f, w0), hl.M(this.e), hl.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        }
    }
}
