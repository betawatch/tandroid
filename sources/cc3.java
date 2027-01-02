// default package

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cc3 implements go6 {
    public static cc3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public cc3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new seb(this);
    }

    public static cc3 b() {
        cc3 cc3Var = h;
        if (cc3Var != null) {
            return cc3Var;
        }
        cc3 cc3Var2 = new cc3();
        h = cc3Var2;
        return cc3Var2;
    }

    public static void d(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final bh8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            bh8 bh8Var = (bh8) arrayList.get(i);
            if (bh8Var.g()) {
                return bh8Var;
            }
        }
        return null;
    }

    public final void c() {
        ((seb) this.e).j();
    }

    @Override // go6
    public final void e(di8 di8Var) {
        go6 go6Var = (go6) this.f;
        if (go6Var != null) {
            go6Var.e(di8Var);
            di8Var = ((go6) this.f).g();
        }
        ((ke2) this.c).e(di8Var);
    }

    public final void f(ni0 ni0Var) {
        go6 go6Var;
        go6 i = ni0Var.i();
        if (i == null || i == (go6Var = (go6) this.f)) {
            return;
        }
        if (go6Var != null) {
            throw new v54(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f = i;
        this.e = ni0Var;
        i.e((di8) ((ke2) this.c).e);
    }

    @Override // go6
    public final di8 g() {
        go6 go6Var = (go6) this.f;
        return go6Var != null ? go6Var.g() : (di8) ((ke2) this.c).e;
    }

    public final void h(bh8 bh8Var, int i) {
        d("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(bh8Var);
        seb sebVar = (seb) this.e;
        if (bh8Var == sebVar.e) {
            sebVar.e = null;
        }
        if (bh8Var == sebVar.f) {
            ch8 ch8Var = sebVar.g;
            View view = sebVar.h;
            sebVar.f = null;
            sebVar.g = null;
            sebVar.h = null;
            veb vebVar = sebVar.c;
            if (vebVar != null) {
                vebVar.a(null, null);
            }
            if (ch8Var != null) {
                SurfaceTexture surfaceTexture = ch8Var.a;
                ch8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                bh8Var.a.E(view);
            }
            LaunchActivity launchActivity = sebVar.b;
            if (launchActivity != null && sebVar.i && pm.J1(launchActivity)) {
                sebVar.b.moveTaskToBack(false);
            }
            sebVar.i = false;
            n36 n36Var = sebVar.d;
            if (n36Var != null) {
                n36Var.b(false);
            }
        }
        c();
    }

    public final bh8 i(yg8 yg8Var) {
        bh8 bh8Var = new bh8(this, yg8Var);
        ((ArrayList) this.c).add(bh8Var);
        d("register " + yg8Var);
        c();
        return bh8Var;
    }

    @Override // go6
    public final long r() {
        if (this.a) {
            return ((ke2) this.c).r();
        }
        go6 go6Var = (go6) this.f;
        go6Var.getClass();
        return go6Var.r();
    }

    @Override // go6
    public final boolean t() {
        if (this.a) {
            return false;
        }
        go6 go6Var = (go6) this.f;
        go6Var.getClass();
        return go6Var.t();
    }

    public cc3(w64 w64Var, peb pebVar) {
        this.d = w64Var;
        ke2 ke2Var = new ke2();
        ke2Var.d = pebVar;
        ke2Var.e = di8.d;
        this.c = ke2Var;
        this.a = true;
    }
}
