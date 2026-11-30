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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class sq3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public mi2 f;
    public aeb h;
    public rq3 n;
    public zbb r;
    public pq3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        aeb aebVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || g11.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = hl.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, lq7.x1);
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
                    ed4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        rq3 rq3Var = this.n;
        if (rq3Var != null) {
            rq3Var.a();
            this.n = null;
        }
        pq3 pq3Var = this.s;
        if (pq3Var != null) {
            pq3Var.a(true);
            this.s = null;
        }
        if (aebVar != null) {
            this.e = true;
            aebVar.a(new mq3(this, (byte) 0));
        }
        d();
        if (aebVar == null) {
            b();
        }
    }

    public final void b() {
        zbb zbbVar;
        if (!this.e || (zbbVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (zbbVar.D()) {
            this.d = true;
            rq3 rq3Var = new rq3(getContext());
            this.n = rq3Var;
            rq3Var.setOnCancelListener(new mq3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = hl.t0(false);
            this.s = new pq3(this.a, this.r, t0, new nq3(this, t0, b), new oq3(this, (byte) 0), new mq3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = hl.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, xd6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.c(new nq3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        rq3 rq3Var = this.n;
        if (rq3Var != null) {
            rq3Var.a();
            this.n = null;
        }
        rq3 rq3Var2 = new rq3(getContext());
        this.n = rq3Var2;
        rq3Var2.b(R.raw.error, 3500, str);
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
                hl.N3(this, this.f);
            } else {
                hl.M3(this, R.drawable.media_download);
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

    public void setEntry(zbb zbbVar) {
        this.w = null;
        this.r = zbbVar;
        pq3 pq3Var = this.s;
        if (pq3Var != null) {
            pq3Var.a(true);
            this.s = null;
        }
        rq3 rq3Var = this.n;
        if (rq3Var != null) {
            rq3Var.a();
            this.n = null;
        }
        if (zbbVar == null) {
            this.c = false;
            d();
        }
    }
}
