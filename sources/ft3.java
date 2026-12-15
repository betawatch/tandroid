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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ft3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public nk2 f;
    public hkb h;
    public et3 n;
    public gib r;
    public ct3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        hkb hkbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || o21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = bm.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, sv7.x1);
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
                    cg4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        et3 et3Var = this.n;
        if (et3Var != null) {
            et3Var.a();
            this.n = null;
        }
        ct3 ct3Var = this.s;
        if (ct3Var != null) {
            ct3Var.a(true);
            this.s = null;
        }
        if (hkbVar != null) {
            this.e = true;
            hkbVar.a(new zs3(this, (byte) 0));
        }
        d();
        if (hkbVar == null) {
            b();
        }
    }

    public final void b() {
        gib gibVar;
        if (!this.e || (gibVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (gibVar.D()) {
            this.d = true;
            et3 et3Var = new et3(getContext());
            this.n = et3Var;
            et3Var.setOnCancelListener(new zs3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = bm.t0(false);
            this.s = new ct3(this.a, this.r, t0, new at3(this, t0, b), new bt3(this, (byte) 0), new zs3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = bm.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, ii6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new at3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        et3 et3Var = this.n;
        if (et3Var != null) {
            et3Var.a();
            this.n = null;
        }
        et3 et3Var2 = new et3(getContext());
        this.n = et3Var2;
        et3Var2.b(R.raw.error, 3500, str);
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

    public void setEntry(gib gibVar) {
        this.w = null;
        this.r = gibVar;
        ct3 ct3Var = this.s;
        if (ct3Var != null) {
            ct3Var.a(true);
            this.s = null;
        }
        et3 et3Var = this.n;
        if (et3Var != null) {
            et3Var.a();
            this.n = null;
        }
        if (gibVar == null) {
            this.c = false;
            d();
        }
    }
}
