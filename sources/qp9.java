// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class qp9 extends ImageView implements xxb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final ayb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public qp9(int i, ayb aybVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = eyb.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = aybVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        t9f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.xi));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.c6));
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
        sp9 sp9Var = new sp9(getContext(), this.b);
        sp9Var.d = this.f;
        sp9Var.a(this.d);
        setImageDrawable(sp9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (!this.c) {
            bm.O3(this, i);
            return;
        }
        sp9 sp9Var = new sp9(getContext(), i);
        sp9Var.d = this.f;
        sp9Var.a(this.d);
        bm.P3(this, sp9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        animate.alpha(z ? 1.0f : 0.5f).setDuration(320L).setInterpolator(f73.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof sp9) {
            ((sp9) getDrawable()).a(z);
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

    @Override // xxb
    public final void updateColors() {
        boolean z = this.r;
        ayb aybVar = this.h;
        if (!z) {
            setBackground(eyb.W(eyb.u0(this.f, aybVar), eyb.u0(eyb.c6, aybVar), bm.M(this.e), bm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(eyb.u0(eyb.A6, aybVar), PorterDuff.Mode.SRC_IN));
        } else {
            int v0 = eyb.v0(null, this.s ? eyb.xi : eyb.A6, false);
            setBackground(eyb.W(eyb.s(eyb.u0(this.f, aybVar), eyb.p1(0.1f, v0)), eyb.p1(0.1f, v0), bm.M(this.e), bm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
    }
}
