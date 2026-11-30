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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class pq3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public li2 f;
    public vcb h;
    public oq3 n;
    public rab r;
    public mq3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        vcb vcbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || g11.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = gl.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, ep7.x1);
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
                    yc4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        oq3 oq3Var = this.n;
        if (oq3Var != null) {
            oq3Var.a();
            this.n = null;
        }
        mq3 mq3Var = this.s;
        if (mq3Var != null) {
            mq3Var.a(true);
            this.s = null;
        }
        if (vcbVar != null) {
            this.e = true;
            vcbVar.a(new jq3(this, (byte) 0));
        }
        d();
        if (vcbVar == null) {
            b();
        }
    }

    public final void b() {
        rab rabVar;
        if (!this.e || (rabVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (rabVar.D()) {
            this.d = true;
            oq3 oq3Var = new oq3(getContext());
            this.n = oq3Var;
            oq3Var.setOnCancelListener(new jq3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = gl.t0(false);
            this.s = new mq3(this.a, this.r, t0, new kq3(this, t0, b), new lq3(this, (byte) 0), new jq3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = gl.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, sc6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.c(new kq3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        oq3 oq3Var = this.n;
        if (oq3Var != null) {
            oq3Var.a();
            this.n = null;
        }
        oq3 oq3Var2 = new oq3(getContext());
        this.n = oq3Var2;
        oq3Var2.b(R.raw.error, 3500, str);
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

    public void setEntry(rab rabVar) {
        this.w = null;
        this.r = rabVar;
        mq3 mq3Var = this.s;
        if (mq3Var != null) {
            mq3Var.a(true);
            this.s = null;
        }
        oq3 oq3Var = this.n;
        if (oq3Var != null) {
            oq3Var.a();
            this.n = null;
        }
        if (rabVar == null) {
            this.c = false;
            d();
        }
    }
}
