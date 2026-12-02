// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class dm9 extends ImageView implements ptb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final stb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public dm9(int i, stb stbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = xtb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = stbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        e5f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.Fi));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.i6));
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
        fm9 fm9Var = new fm9(getContext(), this.b);
        fm9Var.d = this.f;
        fm9Var.a(this.d);
        setImageDrawable(fm9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (!this.c) {
            ol.M3(this, i);
            return;
        }
        fm9 fm9Var = new fm9(getContext(), i);
        fm9Var.d = this.f;
        fm9Var.a(this.d);
        ol.N3(this, fm9Var);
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
        if (getDrawable() instanceof fm9) {
            ((fm9) getDrawable()).a(z);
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

    @Override // ptb
    public final void updateColors() {
        boolean z = this.r;
        stb stbVar = this.h;
        if (!z) {
            setBackground(xtb.Z(xtb.v0(this.f, stbVar), xtb.v0(xtb.i6, stbVar), ol.M(this.e), ol.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(xtb.v0(xtb.G6, stbVar), PorterDuff.Mode.SRC_IN));
        } else {
            int w0 = xtb.w0(null, this.s ? xtb.Fi : xtb.G6, false);
            setBackground(xtb.Z(xtb.v(xtb.v0(this.f, stbVar), xtb.p1(0.1f, w0)), xtb.p1(0.1f, w0), ol.M(this.e), ol.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        }
    }
}
