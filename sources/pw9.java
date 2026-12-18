// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class pw9 extends ImageView implements c6c {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final f6c h;
    public boolean n;
    public boolean r;
    public boolean s;

    public pw9(int i, f6c f6cVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = j6c.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = f6cVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        nkf.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.xi));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.c6));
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
        rw9 rw9Var = new rw9(getContext(), this.b);
        rw9Var.d = this.f;
        rw9Var.a(this.d);
        setImageDrawable(rw9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (!this.c) {
            cm.O3(this, i);
            return;
        }
        rw9 rw9Var = new rw9(getContext(), i);
        rw9Var.d = this.f;
        rw9Var.a(this.d);
        cm.P3(this, rw9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        animate.alpha(z ? 1.0f : 0.5f).setDuration(320L).setInterpolator(i83.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof rw9) {
            ((rw9) getDrawable()).a(z);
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

    @Override // c6c
    public final void updateColors() {
        boolean z = this.r;
        f6c f6cVar = this.h;
        if (!z) {
            setBackground(j6c.W(j6c.u0(this.f, f6cVar), j6c.u0(j6c.c6, f6cVar), cm.M(this.e), cm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.A6, f6cVar), PorterDuff.Mode.SRC_IN));
        } else {
            int v0 = j6c.v0(null, this.s ? j6c.xi : j6c.A6, false);
            setBackground(j6c.W(j6c.s(j6c.u0(this.f, f6cVar), j6c.p1(0.1f, v0)), j6c.p1(0.1f, v0), cm.M(this.e), cm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
    }
}
