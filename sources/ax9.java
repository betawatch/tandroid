// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ax9 extends ImageView implements ypd {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final bqd h;
    public boolean n;
    public boolean r;
    public boolean s;

    public ax9(int i, bqd bqdVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = fqd.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = bqdVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        y4h.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.xi));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.c6));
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
        dx9 dx9Var = new dx9(getContext(), this.b);
        dx9Var.d = this.f;
        dx9Var.a(this.d);
        setImageDrawable(dx9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (!this.c) {
            an.Q3(this, i);
            return;
        }
        dx9 dx9Var = new dx9(getContext(), i);
        dx9Var.d = this.f;
        dx9Var.a(this.d);
        an.R3(this, dx9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        animate.alpha(z ? 1.0f : 0.5f).setDuration(320L).setInterpolator(c93.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof dx9) {
            ((dx9) getDrawable()).a(z);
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

    @Override // ypd
    public final void updateColors() {
        boolean z = this.r;
        bqd bqdVar = this.h;
        if (!z) {
            setBackground(fqd.X(fqd.u0(this.f, bqdVar), fqd.u0(fqd.c6, bqdVar), an.M(this.e), an.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.A6, bqdVar), PorterDuff.Mode.SRC_IN));
        } else {
            int v0 = fqd.v0(null, this.s ? fqd.xi : fqd.A6, false);
            setBackground(fqd.X(fqd.s(fqd.u0(this.f, bqdVar), fqd.q1(0.1f, v0)), fqd.q1(0.1f, v0), an.M(this.e), an.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
    }
}
