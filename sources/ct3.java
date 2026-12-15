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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ct3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public nk2 f;
    public xjb h;
    public bt3 n;
    public whb r;
    public zs3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        xjb xjbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || o21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = bm.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, ov7.x1);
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
        bt3 bt3Var = this.n;
        if (bt3Var != null) {
            bt3Var.a();
            this.n = null;
        }
        zs3 zs3Var = this.s;
        if (zs3Var != null) {
            zs3Var.a(true);
            this.s = null;
        }
        if (xjbVar != null) {
            this.e = true;
            xjbVar.a(new ws3(this, (byte) 0));
        }
        d();
        if (xjbVar == null) {
            b();
        }
    }

    public final void b() {
        whb whbVar;
        if (!this.e || (whbVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (whbVar.D()) {
            this.d = true;
            bt3 bt3Var = new bt3(getContext());
            this.n = bt3Var;
            bt3Var.setOnCancelListener(new ws3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = bm.t0(false);
            this.s = new zs3(this.a, this.r, t0, new xs3(this, t0, b), new ys3(this, (byte) 0), new ws3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = bm.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, fi6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new xs3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        bt3 bt3Var = this.n;
        if (bt3Var != null) {
            bt3Var.a();
            this.n = null;
        }
        bt3 bt3Var2 = new bt3(getContext());
        this.n = bt3Var2;
        bt3Var2.b(R.raw.error, 3500, str);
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

    public void setEntry(whb whbVar) {
        this.w = null;
        this.r = whbVar;
        zs3 zs3Var = this.s;
        if (zs3Var != null) {
            zs3Var.a(true);
            this.s = null;
        }
        bt3 bt3Var = this.n;
        if (bt3Var != null) {
            bt3Var.a();
            this.n = null;
        }
        if (whbVar == null) {
            this.c = false;
            d();
        }
    }
}
