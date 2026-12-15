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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class et3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public nk2 f;
    public ekb h;
    public dt3 n;
    public dib r;
    public bt3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        ekb ekbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || o21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = bm.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, rv7.x1);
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
                    bg4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        dt3 dt3Var = this.n;
        if (dt3Var != null) {
            dt3Var.a();
            this.n = null;
        }
        bt3 bt3Var = this.s;
        if (bt3Var != null) {
            bt3Var.a(true);
            this.s = null;
        }
        if (ekbVar != null) {
            this.e = true;
            ekbVar.a(new ys3(this, (byte) 0));
        }
        d();
        if (ekbVar == null) {
            b();
        }
    }

    public final void b() {
        dib dibVar;
        if (!this.e || (dibVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (dibVar.D()) {
            this.d = true;
            dt3 dt3Var = new dt3(getContext());
            this.n = dt3Var;
            dt3Var.setOnCancelListener(new ys3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = bm.t0(false);
            this.s = new bt3(this.a, this.r, t0, new zs3(this, t0, b), new at3(this, (byte) 0), new ys3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = bm.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, hi6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new zs3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        dt3 dt3Var = this.n;
        if (dt3Var != null) {
            dt3Var.a();
            this.n = null;
        }
        dt3 dt3Var2 = new dt3(getContext());
        this.n = dt3Var2;
        dt3Var2.b(R.raw.error, 3500, str);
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
                bm.P3(this, this.f);
            } else {
                bm.O3(this, R.drawable.media_download);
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

    public void setEntry(dib dibVar) {
        this.w = null;
        this.r = dibVar;
        bt3 bt3Var = this.s;
        if (bt3Var != null) {
            bt3Var.a(true);
            this.s = null;
        }
        dt3 dt3Var = this.n;
        if (dt3Var != null) {
            dt3Var.a();
            this.n = null;
        }
        if (dibVar == null) {
            this.c = false;
            d();
        }
    }
}
