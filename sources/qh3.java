// default package

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qh3 implements mz6 {
    public static qh3 h;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public qh3() {
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new vzb(this);
    }

    public static qh3 c() {
        qh3 qh3Var = h;
        if (qh3Var != null) {
            return qh3Var;
        }
        qh3 qh3Var2 = new qh3();
        h = qh3Var2;
        return qh3Var2;
    }

    public static void e(String str) {
        Log.d("PIP_DEBUG", "[utils.pip] ".concat(str));
    }

    @Override // mz6
    public final void a(jv8 jv8Var) {
        mz6 mz6Var = (mz6) this.f;
        if (mz6Var != null) {
            mz6Var.a(jv8Var);
            jv8Var = ((mz6) this.f).k();
        }
        ((dj2) this.c).a(jv8Var);
    }

    public final hu8 b() {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            hu8 hu8Var = (hu8) arrayList.get(i);
            if (hu8Var.g()) {
                return hu8Var;
            }
        }
        return null;
    }

    public final void d() {
        ((vzb) this.e).j();
    }

    public final void f(nj0 nj0Var) {
        mz6 mz6Var;
        mz6 h2 = nj0Var.h();
        if (h2 == null || h2 == (mz6Var = (mz6) this.f)) {
            return;
        }
        if (mz6Var != null) {
            throw new bd4(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f = h2;
        this.e = nj0Var;
        h2.a((jv8) ((dj2) this.c).e);
    }

    public final void g(hu8 hu8Var, int i) {
        e("dismissed, prevState=" + i);
        ((ArrayList) this.c).remove(hu8Var);
        vzb vzbVar = (vzb) this.e;
        if (hu8Var == vzbVar.e) {
            vzbVar.e = null;
        }
        if (hu8Var == vzbVar.f) {
            iu8 iu8Var = vzbVar.g;
            View view = vzbVar.h;
            vzbVar.f = null;
            vzbVar.g = null;
            vzbVar.h = null;
            yzb yzbVar = vzbVar.c;
            if (yzbVar != null) {
                yzbVar.a(null, null);
            }
            if (iu8Var != null) {
                SurfaceTexture surfaceTexture = iu8Var.a;
                iu8Var.a = null;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            }
            if (view != null) {
                hu8Var.a.G(view);
            }
            LaunchActivity launchActivity = vzbVar.b;
            if (launchActivity != null && vzbVar.i && an.J1(launchActivity)) {
                vzbVar.b.moveTaskToBack(false);
            }
            vzbVar.i = false;
            ze6 ze6Var = vzbVar.d;
            if (ze6Var != null) {
                ze6Var.b(false);
            }
        }
        d();
    }

    public final hu8 h(eu8 eu8Var) {
        hu8 hu8Var = new hu8(this, eu8Var);
        ((ArrayList) this.c).add(hu8Var);
        e("register " + eu8Var);
        d();
        return hu8Var;
    }

    @Override // mz6
    public final jv8 k() {
        mz6 mz6Var = (mz6) this.f;
        return mz6Var != null ? mz6Var.k() : (jv8) ((dj2) this.c).e;
    }

    @Override // mz6
    public final long o() {
        if (this.a) {
            return ((dj2) this.c).o();
        }
        mz6 mz6Var = (mz6) this.f;
        mz6Var.getClass();
        return mz6Var.o();
    }

    @Override // mz6
    public final boolean q() {
        if (this.a) {
            return false;
        }
        mz6 mz6Var = (mz6) this.f;
        mz6Var.getClass();
        return mz6Var.q();
    }

    public qh3(ce4 ce4Var, rzb rzbVar) {
        this.d = ce4Var;
        dj2 dj2Var = new dj2();
        dj2Var.d = rzbVar;
        dj2Var.e = jv8.d;
        this.c = dj2Var;
        this.a = true;
    }
}
