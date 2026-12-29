// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.provider.Settings;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class pq4 {
    public static final yva X = new yva(new gn4((byte) 12), new gn4((byte) 13));
    public static final yva Y = new yva(new gn4((byte) 14), new gn4((byte) 15));
    public boolean A;
    public int B;
    public int C;
    public float F;
    public float G;
    public sza H;
    public sza I;
    public e9a K;
    public boolean L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public AnimatorSet R;
    public boolean S;
    public final iq4 V;
    public final po8 a;
    public final mo8 b;
    public final Activity c;
    public final boolean d;
    public final boolean e;
    public WindowManager f;
    public boolean h;
    public boolean i;
    public boolean j;
    public oq4 k;
    public hq4 l;
    public qo8 m;
    public View n;
    public ImageView o;
    public hq4 p;
    public ImageView q;
    public zc r;
    public nq4 s;
    public ScaleGestureDetector t;
    public zd3 u;
    public boolean v;
    public boolean w;
    public View x;
    public boolean y;
    public ValueAnimator z;
    public final WindowManager.LayoutParams g = new WindowManager.LayoutParams();
    public float D = 1.0f;
    public float E = 1.4f;
    public final fef J = new fef(false);
    public final float[] T = new float[2];
    public final fq4 U = new fq4(this, 2);
    public final iq4 W = new iq4(this, 1);

    public pq4(po8 po8Var, Activity activity) {
        boolean z = false;
        z = false;
        this.V = new iq4(this, z ? (byte) 1 : (byte) 0);
        this.a = po8Var;
        mo8 mo8Var = po8Var.a;
        this.b = mo8Var;
        this.c = activity;
        boolean z2 = mo8Var.J() == 1;
        this.d = z2;
        if (z2 && mo8Var.j0()) {
            z = true;
        }
        this.e = z;
    }

    public static float e(float f, float f2) {
        return mvh.a(f, n(), (nm.q.y - f2) - n());
    }

    public static int j(float f) {
        Point point = nm.q;
        return (int) (Math.min(point.x, point.y) * (f >= 1.0f ? 0.35f : 0.6f));
    }

    public static void k(RectF rectF, int i, int i2) {
        float f = (i <= 0 || i2 <= 0) ? 0.5625f : i2 / i;
        SharedPreferences sharedPreferences = mq4.c(false).a;
        float f2 = sharedPreferences.getFloat("scale_factor", 1.0f);
        float j = j(f) * f2;
        float j2 = ((int) (j(f) * f)) * f2;
        float f3 = sharedPreferences.getFloat("x", -1.0f);
        float f4 = sharedPreferences.getFloat("y", -1.0f);
        float p = f3 != -1.0f ? p(f3, j) : (nm.q.x - j) - n();
        float e = (f4 != -1.0f ? e(f4, j2) : n()) + nm.m;
        rectF.set(p, e, j + p, j2 + e);
    }

    public static float n() {
        return nm.M(16.0f);
    }

    public static float p(float f, float f2) {
        float f3 = (f2 / 2.0f) + f;
        int i = nm.q.x;
        return f3 >= ((float) i) / 2.0f ? (i - f2) - n() : n();
    }

    public final void a() {
        if (this.i) {
            return;
        }
        boolean z = !this.d && this.b.u() && Settings.canDrawOverlays(this.c);
        this.h = z;
        this.f = (WindowManager) (z ? a.b : this.c).getSystemService("window");
        WindowManager.LayoutParams layoutParams = this.g;
        layoutParams.token = null;
        layoutParams.gravity = 51;
        layoutParams.format = -3;
        if (this.h) {
            layoutParams.type = Build.VERSION.SDK_INT >= 26 ? 2038 : 2002;
        } else {
            layoutParams.type = 2;
        }
        boolean s = this.b.s();
        this.j = s;
        WindowManager.LayoutParams layoutParams2 = this.g;
        layoutParams2.flags = 520;
        if (s) {
            layoutParams2.flags = 8712;
        }
        layoutParams2.dimAmount = 0.0f;
        layoutParams2.width = this.B;
        layoutParams2.height = this.C;
        layoutParams2.x = (int) this.F;
        layoutParams2.y = (int) this.G;
        try {
            nm.x3(this.f, this.k, layoutParams2);
            this.f.addView(this.k, this.g);
            this.i = true;
            xe3.e("floating window added, overlay=" + this.h);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final boolean b() {
        return (this.O || this.L || this.v || this.t.isInProgress() || !this.S) ? false : true;
    }

    public final boolean c() {
        mo8 mo8Var = this.b;
        if (mo8Var.l0()) {
            return mo8Var.k() != -9223372036854775807L && mo8Var.getDuration() >= 15000;
        }
        return false;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.A) {
            nm.r(this.W);
            this.A = false;
        }
        nm.r(this.V);
        nm.r(this.U);
        nq4 nq4Var = this.s;
        if (nq4Var != null) {
            nq4Var.removeCallbacks(nq4Var.c);
        }
        this.S = false;
        this.v = false;
        this.x = null;
        this.b.K();
    }

    public final void f(zh8 zh8Var) {
        m();
        qo8 qo8Var = this.m;
        this.m = null;
        if (qo8Var != null) {
            nm.F2(qo8Var);
        }
        View view = this.n;
        if (view != null) {
            nm.F2(view);
            this.n = null;
        }
        zh8Var.run();
        if (qo8Var != null) {
            SurfaceTexture surfaceTexture = qo8Var.a;
            qo8Var.a = null;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public final void g(RectF rectF) {
        oq4 oq4Var = this.k;
        if (oq4Var == null || !oq4Var.isAttachedToWindow()) {
            float f = this.F;
            float f2 = this.G + nm.m;
            rectF.set(f, f2, this.B + f, this.C + f2);
        } else {
            int[] iArr = new int[2];
            this.k.getLocationOnScreen(iArr);
            rectF.set(iArr[0], iArr[1], r1 + this.B, r0 + this.C);
        }
    }

    public final float h() {
        return Math.max(Math.max(0.0f, -this.F), (this.F + this.B) - nm.q.x);
    }

    public final int i() {
        mo8 mo8Var = this.b;
        int L = mo8Var.L();
        int a0 = mo8Var.a0();
        return j((L <= 0 || a0 <= 0) ? 0.5625f : a0 / L);
    }

    public final void l() {
        if (this.b.g()) {
            this.L = false;
        }
        u();
        s();
        t();
        nq4 nq4Var = this.s;
        if (nq4Var != null) {
            nq4Var.invalidate();
        }
    }

    public final void m() {
        if (this.i) {
            this.i = false;
            try {
                this.f.removeViewImmediate(this.k);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    public final void o() {
        this.P = true;
        d();
        this.H.d();
        this.I.d();
        float f = this.F;
        int i = this.B;
        float f2 = (i / 2.0f) + f;
        float f3 = nm.q.x;
        if (f2 < f3 / 2.0f) {
            f3 = -i;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f3);
        ofFloat.addUpdateListener(new bo1(this, this.k.getAlpha(), (byte) 5));
        ofFloat.addListener(new jq4(this, (byte) 0));
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(i63.f);
        ofFloat.start();
    }

    public final void q(boolean z) {
        if (this.p == null) {
            return;
        }
        float f = 1.0f;
        float f2 = 0.0f;
        if (!z) {
            f2 = 1.0f;
            f = 0.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
        this.z = duration;
        duration.setInterpolator(i63.f);
        this.z.addUpdateListener(new od4((Object) this, (byte) 11));
        this.z.addListener(new jq4(this, (byte) 1));
        this.z.start();
    }

    public final void r() {
        mo8 mo8Var = this.b;
        if (mo8Var.g()) {
            mo8Var.b();
        } else {
            if (this.L) {
                mo8Var.d(0L);
                this.L = false;
            }
            mo8Var.i();
        }
        l();
        this.a.b.d();
    }

    public final void s() {
        if (this.q == null) {
            return;
        }
        iq4 iq4Var = this.V;
        nm.r(iq4Var);
        if (this.b.g()) {
            this.q.setImageResource(R.drawable.pip_pause_large);
            nm.i3(iq4Var, 500L);
            return;
        }
        boolean z = this.L;
        ImageView imageView = this.q;
        if (z) {
            imageView.setImageResource(R.drawable.pip_replay_large);
        } else {
            imageView.setImageResource(R.drawable.pip_play_large);
        }
    }

    public final void t() {
        if (this.r == null || this.L) {
            return;
        }
        mo8 mo8Var = this.b;
        long duration = mo8Var.getDuration();
        if (duration > 0) {
            this.M = mo8Var.k() / duration;
        }
        this.N = Math.max(this.N, mo8Var.d0());
        this.r.invalidate();
    }

    public final void u() {
        if (this.i) {
            boolean s = this.b.s();
            boolean z = this.j;
            if (s != z) {
                this.j = !z;
                WindowManager.LayoutParams layoutParams = this.g;
                if (z) {
                    layoutParams.flags &= -8193;
                } else {
                    layoutParams.flags |= TLObject.FLAG_13;
                }
                v();
            }
        }
    }

    public final void v() {
        if (this.i) {
            try {
                this.f.updateViewLayout(this.k, this.g);
            } catch (IllegalArgumentException unused) {
                sza szaVar = this.H;
                if (szaVar != null) {
                    szaVar.d();
                    this.I.d();
                }
            }
        }
    }
}
