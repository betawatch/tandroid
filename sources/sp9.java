// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class sp9 extends ImageView implements zxb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final cyb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public sp9(int i, cyb cybVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = gyb.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = cybVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        v9f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.xi));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.c6));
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
        up9 up9Var = new up9(getContext(), this.b);
        up9Var.d = this.f;
        up9Var.a(this.d);
        setImageDrawable(up9Var);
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
        up9 up9Var = new up9(getContext(), i);
        up9Var.d = this.f;
        up9Var.a(this.d);
        bm.P3(this, up9Var);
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
        if (getDrawable() instanceof up9) {
            ((up9) getDrawable()).a(z);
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

    @Override // zxb
    public final void updateColors() {
        boolean z = this.r;
        cyb cybVar = this.h;
        if (!z) {
            setBackground(gyb.W(gyb.u0(this.f, cybVar), gyb.u0(gyb.c6, cybVar), bm.M(this.e), bm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(gyb.u0(gyb.A6, cybVar), PorterDuff.Mode.SRC_IN));
        } else {
            int v0 = gyb.v0(null, this.s ? gyb.xi : gyb.A6, false);
            setBackground(gyb.W(gyb.s(gyb.u0(this.f, cybVar), gyb.p1(0.1f, v0)), gyb.p1(0.1f, v0), bm.M(this.e), bm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        }
    }
}
