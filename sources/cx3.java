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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class cx3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public tm2 f;
    public dub h;
    public bx3 n;
    public bsb r;
    public zw3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        dub dubVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || g41.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = cn.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, j38.x1);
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
                    tk4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        bx3 bx3Var = this.n;
        if (bx3Var != null) {
            bx3Var.a();
            this.n = null;
        }
        zw3 zw3Var = this.s;
        if (zw3Var != null) {
            zw3Var.a(true);
            this.s = null;
        }
        if (dubVar != null) {
            this.e = true;
            dubVar.a(new ww3(this, (byte) 0));
        }
        d();
        if (dubVar == null) {
            b();
        }
    }

    public final void b() {
        bsb bsbVar;
        if (!this.e || (bsbVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (bsbVar.D()) {
            this.d = true;
            bx3 bx3Var = new bx3(getContext());
            this.n = bx3Var;
            bx3Var.setOnCancelListener(new ww3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = cn.t0(false);
            this.s = new zw3(this.a, this.r, t0, new xw3(this, t0, b), new yw3(this, (byte) 0), new ww3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = cn.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, xo6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new xw3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        bx3 bx3Var = this.n;
        if (bx3Var != null) {
            bx3Var.a();
            this.n = null;
        }
        bx3 bx3Var2 = new bx3(getContext());
        this.n = bx3Var2;
        bx3Var2.b(R.raw.error, 3500, str);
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
                cn.Q3(this, this.f);
            } else {
                cn.P3(this, R.drawable.media_download);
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

    public void setEntry(bsb bsbVar) {
        this.w = null;
        this.r = bsbVar;
        zw3 zw3Var = this.s;
        if (zw3Var != null) {
            zw3Var.a(true);
            this.s = null;
        }
        bx3 bx3Var = this.n;
        if (bx3Var != null) {
            bx3Var.a();
            this.n = null;
        }
        if (bsbVar == null) {
            this.c = false;
            d();
        }
    }
}
