// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
        this.f = wtb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = stbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        d5f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Fi));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.i6));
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
            pl.N3(this, i);
            return;
        }
        fm9 fm9Var = new fm9(getContext(), i);
        fm9Var.d = this.f;
        fm9Var.a(this.d);
        pl.O3(this, fm9Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        animate.alpha(z ? 1.0f : 0.5f).setDuration(320L).setInterpolator(k63.h).start();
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
            setBackground(wtb.Z(wtb.v0(this.f, stbVar), wtb.v0(wtb.i6, stbVar), pl.M(this.e), pl.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.G6, stbVar), PorterDuff.Mode.SRC_IN));
        } else {
            int w0 = wtb.w0(null, this.s ? wtb.Fi : wtb.G6, false);
            setBackground(wtb.Z(wtb.v(wtb.v0(this.f, stbVar), wtb.p1(0.1f, w0)), wtb.p1(0.1f, w0), pl.M(this.e), pl.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        }
    }
}
