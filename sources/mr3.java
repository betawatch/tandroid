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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class mr3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public kj2 f;
    public ddb h;
    public lr3 n;
    public zab r;
    public jr3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        ddb ddbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || f21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity W = hm.W(getContext());
            if (W != null) {
                W.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, op7.x1);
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
                    fd4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        lr3 lr3Var = this.n;
        if (lr3Var != null) {
            lr3Var.a();
            this.n = null;
        }
        jr3 jr3Var = this.s;
        if (jr3Var != null) {
            jr3Var.a(true);
            this.s = null;
        }
        if (ddbVar != null) {
            this.e = true;
            ddbVar.a(new gr3(this, (byte) 0));
        }
        d();
        if (ddbVar == null) {
            b();
        }
    }

    public final void b() {
        zab zabVar;
        if (!this.e || (zabVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (zabVar.D()) {
            this.d = true;
            lr3 lr3Var = new lr3(getContext());
            this.n = lr3Var;
            lr3Var.setOnCancelListener(new gr3(this, (byte) 1));
            this.b.addView(this.n);
            File s0 = hm.s0(false);
            this.s = new jr3(this.a, this.r, s0, new hr3(this, s0, b), new ir3(this, (byte) 0), new gr3(this, (byte) 2));
        } else {
            this.d = false;
            File q0 = hm.q0("png", false);
            if (q0 == null) {
                this.n.b(R.raw.error, 3500, nd6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.c(new hr3(this, q0, b2));
        }
        d();
    }

    public final void c(String str) {
        lr3 lr3Var = this.n;
        if (lr3Var != null) {
            lr3Var.a();
            this.n = null;
        }
        lr3 lr3Var2 = new lr3(getContext());
        this.n = lr3Var2;
        lr3Var2.b(R.raw.error, 3500, str);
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
                hm.M3(this, this.f);
            } else {
                hm.L3(this, R.drawable.media_download);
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

    public void setEntry(zab zabVar) {
        this.w = null;
        this.r = zabVar;
        jr3 jr3Var = this.s;
        if (jr3Var != null) {
            jr3Var.a(true);
            this.s = null;
        }
        lr3 lr3Var = this.n;
        if (lr3Var != null) {
            lr3Var.a();
            this.n = null;
        }
        if (zabVar == null) {
            this.c = false;
            d();
        }
    }
}
