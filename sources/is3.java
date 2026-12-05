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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class is3 extends ImageView {
    public int a;
    public FrameLayout b;
    public boolean c;
    public boolean d;
    public boolean e;
    public sj2 f;
    public lhb h;
    public hs3 n;
    public lfb r;
    public fs3 s;
    public Uri w;
    public boolean x;
    public boolean y;

    public final void a() {
        lhb lhbVar = this.h;
        int i = Build.VERSION.SDK_INT;
        if ((i <= 28 || e21.b) && getContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Activity X = pl.X(getContext());
            if (X != null) {
                X.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, rt7.x1);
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
                    ef4.g(e, true);
                }
                this.w = null;
            }
        }
        this.c = true;
        hs3 hs3Var = this.n;
        if (hs3Var != null) {
            hs3Var.a();
            this.n = null;
        }
        fs3 fs3Var = this.s;
        if (fs3Var != null) {
            fs3Var.a(true);
            this.s = null;
        }
        if (lhbVar != null) {
            this.e = true;
            lhbVar.a(new cs3(this, (byte) 0));
        }
        d();
        if (lhbVar == null) {
            b();
        }
    }

    public final void b() {
        lfb lfbVar;
        if (!this.e || (lfbVar = this.r) == null) {
            return;
        }
        byte b = 0;
        this.e = false;
        byte b2 = 1;
        if (lfbVar.D()) {
            this.d = true;
            hs3 hs3Var = new hs3(getContext());
            this.n = hs3Var;
            hs3Var.setOnCancelListener(new cs3(this, (byte) 1));
            this.b.addView(this.n);
            File t0 = pl.t0(false);
            this.s = new fs3(this.a, this.r, t0, new ds3(this, t0, b), new es3(this, (byte) 0), new cs3(this, (byte) 2));
        } else {
            this.d = false;
            File r0 = pl.r0("png", false);
            if (r0 == null) {
                this.n.b(R.raw.error, 3500, ag6.N0("UnknownError"));
                this.c = false;
                d();
                return;
            }
            Utilities.i.b(new ds3(this, r0, b2));
        }
        d();
    }

    public final void c(String str) {
        hs3 hs3Var = this.n;
        if (hs3Var != null) {
            hs3Var.a();
            this.n = null;
        }
        hs3 hs3Var2 = new hs3(getContext());
        this.n = hs3Var2;
        hs3Var2.b(R.raw.error, 3500, str);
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
                pl.O3(this, this.f);
            } else {
                pl.N3(this, R.drawable.media_download);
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

    public void setEntry(lfb lfbVar) {
        this.w = null;
        this.r = lfbVar;
        fs3 fs3Var = this.s;
        if (fs3Var != null) {
            fs3Var.a(true);
            this.s = null;
        }
        hs3 hs3Var = this.n;
        if (hs3Var != null) {
            hs3Var.a();
            this.n = null;
        }
        if (lfbVar == null) {
            this.c = false;
            d();
        }
    }
}
