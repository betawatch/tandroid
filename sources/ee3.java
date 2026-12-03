// default package

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ee3 implements fq6 {
    public static ee3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public ee3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new tmb(this);
    }

    public static ee3 b() {
        ee3 ee3Var = h;
        if (ee3Var != null) {
            return ee3Var;
        }
        ee3 ee3Var2 = new ee3();
        h = ee3Var2;
        return ee3Var2;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final rj8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            rj8 rj8Var = (rj8) arrayList.get(i);
            if (rj8Var.g()) {
                return rj8Var;
            }
        }
        return null;
    }

    @Override // fq6
    public final void c(tk8 tk8Var) {
        fq6 fq6Var = (fq6) this.f;
        if (fq6Var != null) {
            fq6Var.c(tk8Var);
            tk8Var = ((fq6) this.f).i();
        }
        ((pg2) this.c).c(tk8Var);
    }

    public final void d() {
        ((tmb) this.e).j();
    }

    public final void f(sh0 sh0Var) {
        fq6 fq6Var;
        fq6 h2 = sh0Var.h();
        if (h2 == null || h2 == (fq6Var = (fq6) this.f)) {
            return;
        }
        if (fq6Var != null) {
            throw new f84(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f = h2;
        this.e = sh0Var;
        h2.c((tk8) ((pg2) this.c).e);
    }

    public final void g(rj8 rj8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(rj8Var);
        tmb tmbVar = (tmb) this.e;
        if (rj8Var == tmbVar.e) {
            tmbVar.e = null;
        }
        if (rj8Var == tmbVar.f) {
            sj8 sj8Var = tmbVar.g;
            View view = tmbVar.h;
            tmbVar.f = null;
            tmbVar.g = null;
            tmbVar.h = null;
            wmb wmbVar = tmbVar.c;
            if (wmbVar != null) {
                wmbVar.a(null, null);
            }
            if (sj8Var != null) {
                SurfaceTexture surfaceTexture = sj8Var.a;
                sj8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                rj8Var.a.H(view);
            }
            LaunchActivity launchActivity = tmbVar.b;
            if (launchActivity != null && tmbVar.i && ol.G1(launchActivity)) {
                tmbVar.b.moveTaskToBack(false);
            }
            tmbVar.i = false;
            a66 a66Var = tmbVar.d;
            if (a66Var != null) {
                a66Var.b(false);
            }
        }
        d();
    }

    public final rj8 h(nj8 nj8Var) {
        rj8 rj8Var = new rj8(this, nj8Var);
        ((ArrayList) this.c).add(rj8Var);
        e("register " + nj8Var);
        d();
        return rj8Var;
    }

    @Override // fq6
    public final tk8 i() {
        fq6 fq6Var = (fq6) this.f;
        return fq6Var != null ? fq6Var.i() : (tk8) ((pg2) this.c).e;
    }

    @Override // fq6
    public final long j() {
        if (this.a) {
            return ((pg2) this.c).j();
        }
        fq6 fq6Var = (fq6) this.f;
        fq6Var.getClass();
        return fq6Var.j();
    }

    @Override // fq6
    public final boolean k() {
        if (this.a) {
            return false;
        }
        fq6 fq6Var = (fq6) this.f;
        fq6Var.getClass();
        return fq6Var.k();
    }

    public ee3(d94 d94Var, qmb qmbVar) {
        this.d = d94Var;
        pg2 pg2Var = new pg2();
        pg2Var.d = qmbVar;
        pg2Var.e = tk8.d;
        this.c = pg2Var;
        this.a = true;
    }
}
