// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class jn9 extends ImageView implements evb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final hvb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public jn9(int i, hvb hvbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = lvb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = hvbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        x6f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Fi));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.i6));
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
        ln9 ln9Var = new ln9(getContext(), this.b);
        ln9Var.d = this.f;
        ln9Var.a(this.d);
        setImageDrawable(ln9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (!this.c) {
            pl.N3(this, i);
            return;
        }
        ln9 ln9Var = new ln9(getContext(), i);
        ln9Var.d = this.f;
        ln9Var.a(this.d);
        pl.O3(this, ln9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        animate.alpha(z ? 1.0f : 0.5f).setDuration(320L).setInterpolator(j63.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof ln9) {
            ((ln9) getDrawable()).a(z);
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

    @Override // evb
    public final void updateColors() {
        boolean z = this.r;
        hvb hvbVar = this.h;
        if (!z) {
            setBackground(lvb.Z(lvb.v0(this.f, hvbVar), lvb.v0(lvb.i6, hvbVar), pl.M(this.e), pl.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.G6, hvbVar), PorterDuff.Mode.SRC_IN));
        } else {
            int w0 = lvb.w0(null, this.s ? lvb.Fi : lvb.G6, false);
            setBackground(lvb.Z(lvb.v(lvb.v0(this.f, hvbVar), lvb.p1(0.1f, w0)), lvb.p1(0.1f, w0), pl.M(this.e), pl.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        }
    }
}
