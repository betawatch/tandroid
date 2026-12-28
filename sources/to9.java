// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class to9 extends ImageView implements tie {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final wie h;
    public boolean n;
    public boolean r;
    public boolean s;

    public to9(int i, wie wieVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = aje.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = wieVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        cxh.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.xi));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.c6));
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
        vo9 vo9Var = new vo9(getContext(), this.b);
        vo9Var.d = this.f;
        vo9Var.a(this.d);
        setImageDrawable(vo9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (!this.c) {
            nm.Q3(this, i);
            return;
        }
        vo9 vo9Var = new vo9(getContext(), i);
        vo9Var.d = this.f;
        vo9Var.a(this.d);
        nm.R3(this, vo9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        animate.alpha(z ? 1.0f : 0.5f).setDuration(320L).setInterpolator(h63.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof vo9) {
            ((vo9) getDrawable()).a(z);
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

    @Override // tie
    public final void updateColors() {
        boolean z = this.r;
        wie wieVar = this.h;
        if (!z) {
            setBackground(aje.X(aje.u0(this.f, wieVar), aje.u0(aje.c6, wieVar), nm.M(this.e), nm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(aje.u0(aje.A6, wieVar), PorterDuff.Mode.SRC_IN));
        } else {
            int v0 = aje.v0(null, this.s ? aje.xi : aje.A6, false);
            setBackground(aje.X(aje.s(aje.u0(this.f, wieVar), aje.q1(0.1f, v0)), aje.q1(0.1f, v0), nm.M(this.e), nm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
    }
}
