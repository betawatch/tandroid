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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ut3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public xj2 f;
    public iib h;
    public tt3 n;
    public kgb r;
    public rt3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        iib iibVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || y21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = nm.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, yv7.x1);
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
                    tg4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        tt3 tt3Var = this.n;
        if (tt3Var != null) {
            tt3Var.a();
            this.n = null;
        }
        rt3 rt3Var = this.s;
        if (rt3Var != null) {
            rt3Var.a(true);
            this.s = null;
        }
        if (iibVar != null) {
            this.e = true;
            iibVar.a(new ot3(this, (byte) 0));
        }
        d();
        if (iibVar == null) {
            b();
        }
    }

    public final void b() {
        kgb kgbVar;
        if (!this.e || (kgbVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (kgbVar.D()) {
            this.d = true;
            tt3 tt3Var = new tt3(getContext());
            this.n = tt3Var;
            tt3Var.setOnCancelListener(new ot3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = nm.t0(false);
            this.s = new rt3(this.a, this.r, t0, new pt3(this, t0, b), new qt3(this, (byte) 0), new ot3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = nm.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, ki6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new pt3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        tt3 tt3Var = this.n;
        if (tt3Var != null) {
            tt3Var.a();
            this.n = null;
        }
        tt3 tt3Var2 = new tt3(getContext());
        this.n = tt3Var2;
        tt3Var2.b(R.raw.error, 3500, str);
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
                nm.R3(this, this.f);
            } else {
                nm.Q3(this, R.drawable.media_download);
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

    public void setEntry(kgb kgbVar) {
        this.w = null;
        this.r = kgbVar;
        rt3 rt3Var = this.s;
        if (rt3Var != null) {
            rt3Var.a(true);
            this.s = null;
        }
        tt3 tt3Var = this.n;
        if (tt3Var != null) {
            tt3Var.a();
            this.n = null;
        }
        if (kgbVar == null) {
            this.c = false;
            d();
        }
    }
}
