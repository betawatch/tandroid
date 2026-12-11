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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class os3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public bk2 f;
    public kib h;
    public ns3 n;
    public kgb r;
    public ls3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        kib kibVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || o21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = am.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, ru7.x1);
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
                    lf4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        ns3 ns3Var = this.n;
        if (ns3Var != null) {
            ns3Var.a();
            this.n = null;
        }
        ls3 ls3Var = this.s;
        if (ls3Var != null) {
            ls3Var.a(true);
            this.s = null;
        }
        if (kibVar != null) {
            this.e = true;
            kibVar.a(new is3(this, (byte) 0));
        }
        d();
        if (kibVar == null) {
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
            ns3 ns3Var = new ns3(getContext());
            this.n = ns3Var;
            ns3Var.setOnCancelListener(new is3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = am.t0(false);
            this.s = new ls3(this.a, this.r, t0, new js3(this, t0, b), new ks3(this, (byte) 0), new is3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = am.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, jh6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new js3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        ns3 ns3Var = this.n;
        if (ns3Var != null) {
            ns3Var.a();
            this.n = null;
        }
        ns3 ns3Var2 = new ns3(getContext());
        this.n = ns3Var2;
        ns3Var2.b(R.raw.error, 3500, str);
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
                am.P3(this, this.f);
            } else {
                am.O3(this, R.drawable.media_download);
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
        ls3 ls3Var = this.s;
        if (ls3Var != null) {
            ls3Var.a(true);
            this.s = null;
        }
        ns3 ns3Var = this.n;
        if (ns3Var != null) {
            ns3Var.a();
            this.n = null;
        }
        if (kgbVar == null) {
            this.c = false;
            d();
        }
    }
}
