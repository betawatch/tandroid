// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class un9 extends ImageView implements kvb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final nvb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public un9(int i, nvb nvbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = svb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = nvbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        b7f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Di));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.i6));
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
        wn9 wn9Var = new wn9(getContext(), this.b);
        wn9Var.d = this.f;
        wn9Var.a(this.d);
        setImageDrawable(wn9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (!this.c) {
            ul.N3(this, i);
            return;
        }
        wn9 wn9Var = new wn9(getContext(), i);
        wn9Var.d = this.f;
        wn9Var.a(this.d);
        ul.O3(this, wn9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        animate.alpha(z ? 1.0f : 0.5f).setDuration(320L).setInterpolator(n63.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof wn9) {
            ((wn9) getDrawable()).a(z);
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

    @Override // kvb
    public final void updateColors() {
        boolean z = this.r;
        nvb nvbVar = this.h;
        if (!z) {
            setBackground(svb.Z(svb.w0(this.f, nvbVar), svb.w0(svb.i6, nvbVar), ul.M(this.e), ul.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(svb.w0(svb.G6, nvbVar), PorterDuff.Mode.SRC_IN));
        } else {
            int x0 = svb.x0(null, this.s ? svb.Di : svb.G6, false);
            setBackground(svb.Z(svb.v(svb.w0(this.f, nvbVar), svb.r1(0.1f, x0)), svb.r1(0.1f, x0), ul.M(this.e), ul.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
        }
    }
}
