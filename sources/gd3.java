// default package

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gd3 implements mq6 {
    public static gd3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public gd3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new akb(this);
    }

    public static gd3 c() {
        gd3 gd3Var = h;
        if (gd3Var != null) {
            return gd3Var;
        }
        gd3 gd3Var2 = new gd3();
        h = gd3Var2;
        return gd3Var2;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    public final vj8 a() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            vj8 vj8Var = (vj8) arrayList.get(i);
            if (vj8Var.g()) {
                return vj8Var;
            }
        }
        return null;
    }

    @Override // mq6
    public final void b(xk8 xk8Var) {
        mq6 mq6Var = (mq6) this.f;
        if (mq6Var != null) {
            mq6Var.b(xk8Var);
            xk8Var = ((mq6) this.f).j();
        }
        ((ff2) this.c).b(xk8Var);
    }

    public final void d() {
        ((akb) this.e).j();
    }

    public final void f(oi0 oi0Var) {
        mq6 mq6Var;
        mq6 h2 = oi0Var.h();
        if (h2 == null || h2 == (mq6Var = (mq6) this.f)) {
            return;
        }
        if (mq6Var != null) {
            throw new n74(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f = h2;
        this.e = oi0Var;
        h2.b((xk8) ((ff2) this.c).e);
    }

    public final void g(vj8 vj8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(vj8Var);
        akb akbVar = (akb) this.e;
        if (vj8Var == akbVar.e) {
            akbVar.e = null;
        }
        if (vj8Var == akbVar.f) {
            wj8 wj8Var = akbVar.g;
            View view = akbVar.h;
            akbVar.f = null;
            akbVar.g = null;
            akbVar.h = null;
            dkb dkbVar = akbVar.c;
            if (dkbVar != null) {
                dkbVar.a(null, null);
            }
            if (wj8Var != null) {
                SurfaceTexture surfaceTexture = wj8Var.a;
                wj8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                vj8Var.a.K(view);
            }
            LaunchActivity launchActivity = akbVar.b;
            if (launchActivity != null && akbVar.i && pm.J1(launchActivity)) {
                akbVar.b.moveTaskToBack(false);
            }
            akbVar.i = false;
            s56 s56Var = akbVar.d;
            if (s56Var != null) {
                s56Var.b(false);
            }
        }
        d();
    }

    public final vj8 h(sj8 sj8Var) {
        vj8 vj8Var = new vj8(this, sj8Var);
        ((ArrayList) this.c).add(vj8Var);
        e("register " + sj8Var);
        d();
        return vj8Var;
    }

    @Override // mq6
    public final xk8 j() {
        mq6 mq6Var = (mq6) this.f;
        return mq6Var != null ? mq6Var.j() : (xk8) ((ff2) this.c).e;
    }

    @Override // mq6
    public final long q() {
        if (this.a) {
            return ((ff2) this.c).q();
        }
        mq6 mq6Var = (mq6) this.f;
        mq6Var.getClass();
        return mq6Var.q();
    }

    @Override // mq6
    public final boolean s() {
        if (this.a) {
            return false;
        }
        mq6 mq6Var = (mq6) this.f;
        mq6Var.getClass();
        return mq6Var.s();
    }

    public gd3(o84 o84Var, xjb xjbVar) {
        this.d = o84Var;
        ff2 ff2Var = new ff2();
        ff2Var.d = xjbVar;
        ff2Var.e = xk8.d;
        this.c = ff2Var;
        this.a = true;
    }
}
