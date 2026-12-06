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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ms3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public xj2 f;
    public vhb h;
    public ls3 n;
    public ufb r;
    public js3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        vhb vhbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || j21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = ul.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, yt7.x1);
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
                    if4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        ls3 ls3Var = this.n;
        if (ls3Var != null) {
            ls3Var.a();
            this.n = null;
        }
        js3 js3Var = this.s;
        if (js3Var != null) {
            js3Var.a(true);
            this.s = null;
        }
        if (vhbVar != null) {
            this.e = true;
            vhbVar.a(new gs3(this, (byte) 0));
        }
        d();
        if (vhbVar == null) {
            b();
        }
    }

    public final void b() {
        ufb ufbVar;
        if (!this.e || (ufbVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (ufbVar.D()) {
            this.d = true;
            ls3 ls3Var = new ls3(getContext());
            this.n = ls3Var;
            ls3Var.setOnCancelListener(new gs3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = ul.t0(false);
            this.s = new js3(this.a, this.r, t0, new hs3(this, t0, b), new is3(this, (byte) 0), new gs3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = ul.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, fg6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new hs3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        ls3 ls3Var = this.n;
        if (ls3Var != null) {
            ls3Var.a();
            this.n = null;
        }
        ls3 ls3Var2 = new ls3(getContext());
        this.n = ls3Var2;
        ls3Var2.b(R.raw.error, 3500, str);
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
                ul.O3(this, this.f);
            } else {
                ul.N3(this, R.drawable.media_download);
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

    public void setEntry(ufb ufbVar) {
        this.w = null;
        this.r = ufbVar;
        js3 js3Var = this.s;
        if (js3Var != null) {
            js3Var.a(true);
            this.s = null;
        }
        ls3 ls3Var = this.n;
        if (ls3Var != null) {
            ls3Var.a();
            this.n = null;
        }
        if (ufbVar == null) {
            this.c = false;
            d();
        }
    }
}
