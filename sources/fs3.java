// default package

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class fs3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public mi2 f;
    public ycb h;
    public es3 n;
    public bbb r;
    public cs3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        ycb ycbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || n21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = pm.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, ws7.x1);
                return;
            }
            return;
        }
        if (this.c || this.r == null) {
            return;
        }
        if (this.w != null) {
            if (i >= 30) {
                getContext().getContentResolver().delete(this.w, null);
                this.w = null;
            } else if (i < 29) {
                try {
                    new File(this.w.toString()).delete();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        es3 es3Var = this.n;
        if (es3Var != null) {
            es3Var.a();
            this.n = null;
        }
        cs3 cs3Var = this.s;
        if (cs3Var != null) {
            cs3Var.a(true);
            this.s = null;
        }
        if (ycbVar != null) {
            this.e = true;
            ycbVar.a(new zr3(this, (byte) 0));
        }
        d();
        if (ycbVar == null) {
            b();
        }
    }

    public final void b() {
        bbb bbbVar;
        if (!this.e || (bbbVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (bbbVar.D()) {
            this.d = true;
            es3 es3Var = new es3(getContext());
            this.n = es3Var;
            es3Var.setOnCancelListener(new zr3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = pm.t0(false);
            this.s = new cs3(this.a, this.r, t0, new as3(this, t0, b), new bs3(this, (byte) 0), new zr3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = pm.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, rf6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new as3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        es3 es3Var = this.n;
        if (es3Var != null) {
            es3Var.a();
            this.n = null;
        }
        es3 es3Var2 = new es3(getContext());
        this.n = es3Var2;
        es3Var2.b(R.raw.error, 3500, str);
        this.b.addView(this.n);
    }

    public final void d() {
        boolean z = this.x;
        boolean z2 = this.c;
        boolean z3 = false;
        if (z != (z2 && !this.d)) {
            boolean z4 = z2 && !this.d;
            this.x = z4;
            if (z4) {
                pm.R3(this, this.f);
            } else {
                pm.Q3(this, R.drawable.media_download);
            }
        }
        if (this.y != (this.c && this.d)) {
            clearAnimation();
            ViewPropertyAnimator animate = animate();
            if (this.c && this.d) {
                z3 = true;
            }
            this.y = z3;
            animate.alpha(z3 ? 0.4f : 1.0f).start();
        }
    }

    public void setEntry(bbb bbbVar) {
        this.w = null;
        this.r = bbbVar;
        cs3 cs3Var = this.s;
        if (cs3Var != null) {
            cs3Var.a(true);
            this.s = null;
        }
        es3 es3Var = this.n;
        if (es3Var != null) {
            es3Var.a();
            this.n = null;
        }
        if (bbbVar == null) {
            this.c = false;
            d();
        }
    }
}
