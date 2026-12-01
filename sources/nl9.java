// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class nl9 extends ImageView implements xsb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final atb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public nl9(int i, atb atbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = etb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = atbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        g4f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.Fi));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.i6));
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
        pl9 pl9Var = new pl9(getContext(), this.b);
        pl9Var.d = this.f;
        pl9Var.a(this.d);
        setImageDrawable(pl9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (!this.c) {
            gl.M3(this, i);
            return;
        }
        pl9 pl9Var = new pl9(getContext(), i);
        pl9Var.d = this.f;
        pl9Var.a(this.d);
        gl.N3(this, pl9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        animate.alpha(z ? 1.0f : 0.5f).setDuration(320L).setInterpolator(q53.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof pl9) {
            ((pl9) getDrawable()).a(z);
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

    @Override // xsb
    public final void updateColors() {
        boolean z = this.r;
        atb atbVar = this.h;
        if (!z) {
            setBackground(etb.Z(etb.v0(this.f, atbVar), etb.v0(etb.i6, atbVar), gl.M(this.e), gl.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(etb.v0(etb.G6, atbVar), PorterDuff.Mode.SRC_IN));
        } else {
            int w0 = etb.w0(null, this.s ? etb.Fi : etb.G6, false);
            setBackground(etb.Z(etb.v(etb.v0(this.f, atbVar), etb.p1(0.1f, w0)), etb.p1(0.1f, w0), gl.M(this.e), gl.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        }
    }
}
