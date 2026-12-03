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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class hs3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public tj2 f;
    public yfb h;
    public gs3 n;
    public wdb r;
    public es3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        yfb yfbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || e21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = pl.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, es7.x1);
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
                    ve4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        gs3 gs3Var = this.n;
        if (gs3Var != null) {
            gs3Var.a();
            this.n = null;
        }
        es3 es3Var = this.s;
        if (es3Var != null) {
            es3Var.a(true);
            this.s = null;
        }
        if (yfbVar != null) {
            this.e = true;
            yfbVar.a(new bs3(this, (byte) 0));
        }
        d();
        if (yfbVar == null) {
            b();
        }
    }

    public final void b() {
        wdb wdbVar;
        if (!this.e || (wdbVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (wdbVar.D()) {
            this.d = true;
            gs3 gs3Var = new gs3(getContext());
            this.n = gs3Var;
            gs3Var.setOnCancelListener(new bs3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = pl.t0(false);
            this.s = new es3(this.a, this.r, t0, new cs3(this, t0, b), new ds3(this, (byte) 0), new bs3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = pl.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, qf6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new cs3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        gs3 gs3Var = this.n;
        if (gs3Var != null) {
            gs3Var.a();
            this.n = null;
        }
        gs3 gs3Var2 = new gs3(getContext());
        this.n = gs3Var2;
        gs3Var2.b(R.raw.error, 3500, str);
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
                pl.O3(this, this.f);
            } else {
                pl.N3(this, R.drawable.media_download);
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

    public void setEntry(wdb wdbVar) {
        this.w = null;
        this.r = wdbVar;
        es3 es3Var = this.s;
        if (es3Var != null) {
            es3Var.a(true);
            this.s = null;
        }
        gs3 gs3Var = this.n;
        if (gs3Var != null) {
            gs3Var.a();
            this.n = null;
        }
        if (wdbVar == null) {
            this.c = false;
            d();
        }
    }
}
