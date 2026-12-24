// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class gy9 extends ImageView implements e8c {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final h8c h;
    public boolean n;
    public boolean r;
    public boolean s;

    public gy9(int i, h8c h8cVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = l8c.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = h8cVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        anf.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.xi));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.c6));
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
        jy9 jy9Var = new jy9(getContext(), this.b);
        jy9Var.d = this.f;
        jy9Var.a(this.d);
        setImageDrawable(jy9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (!this.c) {
            cn.P3(this, i);
            return;
        }
        jy9 jy9Var = new jy9(getContext(), i);
        jy9Var.d = this.f;
        jy9Var.a(this.d);
        cn.Q3(this, jy9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        animate.alpha(z ? 1.0f : 0.5f).setDuration(320L).setInterpolator(m93.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof jy9) {
            ((jy9) getDrawable()).a(z);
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

    @Override // e8c
    public final void updateColors() {
        boolean z = this.r;
        h8c h8cVar = this.h;
        if (!z) {
            setBackground(l8c.X(l8c.u0(this.f, h8cVar), l8c.u0(l8c.c6, h8cVar), cn.M(this.e), cn.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.A6, h8cVar), PorterDuff.Mode.SRC_IN));
        } else {
            int v0 = l8c.v0(null, this.s ? l8c.xi : l8c.A6, false);
            setBackground(l8c.X(l8c.s(l8c.u0(this.f, h8cVar), l8c.q1(0.1f, v0)), l8c.q1(0.1f, v0), cn.M(this.e), cn.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
    }
}
