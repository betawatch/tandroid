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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class mr3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public fj2 f;
    public gfb h;
    public lr3 n;
    public ddb r;
    public jr3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        gfb gfbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || r11.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = gl.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, or7.x1);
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
                    zd4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        lr3 lr3Var = this.n;
        if (lr3Var != null) {
            lr3Var.a();
            this.n = null;
        }
        jr3 jr3Var = this.s;
        if (jr3Var != null) {
            jr3Var.a(true);
            this.s = null;
        }
        if (gfbVar != null) {
            this.e = true;
            gfbVar.a(new gr3(this, (byte) 0));
        }
        d();
        if (gfbVar == null) {
            b();
        }
    }

    public final void b() {
        ddb ddbVar;
        if (!this.e || (ddbVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (ddbVar.D()) {
            this.d = true;
            lr3 lr3Var = new lr3(getContext());
            this.n = lr3Var;
            lr3Var.setOnCancelListener(new gr3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = gl.t0(false);
            this.s = new jr3(this.a, this.r, t0, new hr3(this, t0, b), new ir3(this, (byte) 0), new gr3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = gl.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, ue6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.c(new hr3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        lr3 lr3Var = this.n;
        if (lr3Var != null) {
            lr3Var.a();
            this.n = null;
        }
        lr3 lr3Var2 = new lr3(getContext());
        this.n = lr3Var2;
        lr3Var2.b(R.raw.error, 3500, str);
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
                gl.N3(this, this.f);
            } else {
                gl.M3(this, R.drawable.media_download);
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

    public void setEntry(ddb ddbVar) {
        this.w = null;
        this.r = ddbVar;
        jr3 jr3Var = this.s;
        if (jr3Var != null) {
            jr3Var.a(true);
            this.s = null;
        }
        lr3 lr3Var = this.n;
        if (lr3Var != null) {
            lr3Var.a();
            this.n = null;
        }
        if (ddbVar == null) {
            this.c = false;
            d();
        }
    }
}
