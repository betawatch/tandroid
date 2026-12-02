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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class gs3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public sj2 f;
    public zfb h;
    public fs3 n;
    public wdb r;
    public ds3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        zfb zfbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || d21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = ol.X(getContext());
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
        fs3 fs3Var = this.n;
        if (fs3Var != null) {
            fs3Var.a();
            this.n = null;
        }
        ds3 ds3Var = this.s;
        if (ds3Var != null) {
            ds3Var.a(true);
            this.s = null;
        }
        if (zfbVar != null) {
            this.e = true;
            zfbVar.a(new as3(this, (byte) 0));
        }
        d();
        if (zfbVar == null) {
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
            fs3 fs3Var = new fs3(getContext());
            this.n = fs3Var;
            fs3Var.setOnCancelListener(new as3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = ol.t0(false);
            this.s = new ds3(this.a, this.r, t0, new bs3(this, t0, b), new cs3(this, (byte) 0), new as3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = ol.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, pf6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.c(new bs3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        fs3 fs3Var = this.n;
        if (fs3Var != null) {
            fs3Var.a();
            this.n = null;
        }
        fs3 fs3Var2 = new fs3(getContext());
        this.n = fs3Var2;
        fs3Var2.b(R.raw.error, 3500, str);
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
                ol.N3(this, this.f);
            } else {
                ol.M3(this, R.drawable.media_download);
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
        ds3 ds3Var = this.s;
        if (ds3Var != null) {
            ds3Var.a(true);
            this.s = null;
        }
        fs3 fs3Var = this.n;
        if (fs3Var != null) {
            fs3Var.a();
            this.n = null;
        }
        if (wdbVar == null) {
            this.c = false;
            d();
        }
    }
}
