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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class it3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public nk2 f;
    public hmb h;
    public ht3 n;
    public hkb r;
    public ft3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        hmb hmbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || l21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = bm.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, xw7.x1);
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
                    zf4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        ht3 ht3Var = this.n;
        if (ht3Var != null) {
            ht3Var.a();
            this.n = null;
        }
        ft3 ft3Var = this.s;
        if (ft3Var != null) {
            ft3Var.a(true);
            this.s = null;
        }
        if (hmbVar != null) {
            this.e = true;
            hmbVar.a(new ct3(this, (byte) 0));
        }
        d();
        if (hmbVar == null) {
            b();
        }
    }

    public final void b() {
        hkb hkbVar;
        if (!this.e || (hkbVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (hkbVar.D()) {
            this.d = true;
            ht3 ht3Var = new ht3(getContext());
            this.n = ht3Var;
            ht3Var.setOnCancelListener(new ct3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = bm.t0(false);
            this.s = new ft3(this.a, this.r, t0, new dt3(this, t0, b), new et3(this, (byte) 0), new ct3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = bm.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, wi6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new dt3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        ht3 ht3Var = this.n;
        if (ht3Var != null) {
            ht3Var.a();
            this.n = null;
        }
        ht3 ht3Var2 = new ht3(getContext());
        this.n = ht3Var2;
        ht3Var2.b(R.raw.error, 3500, str);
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
                bm.Q3(this, this.f);
            } else {
                bm.P3(this, R.drawable.media_download);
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

    public void setEntry(hkb hkbVar) {
        this.w = null;
        this.r = hkbVar;
        ft3 ft3Var = this.s;
        if (ft3Var != null) {
            ft3Var.a(true);
            this.s = null;
        }
        ht3 ht3Var = this.n;
        if (ht3Var != null) {
            ht3Var.a();
            this.n = null;
        }
        if (hkbVar == null) {
            this.c = false;
            d();
        }
    }
}
